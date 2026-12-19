
package com.rc.jobassistant.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rc.jobassistant.service.AIService;
import com.rc.jobassistant.model.Resume;
import com.rc.jobassistant.service.ResumeService;
import com.rc.jobassistant.service.ResumeTextExtractor;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final AIService aiService;
    private final ResumeService resumeService;
    private final ResumeTextExtractor resumeTextExtractor;

    public AIController(AIService aiService,
            ResumeService resumeService,
            ResumeTextExtractor resumeTextExtractor) {

        this.aiService = aiService;
        this.resumeService = resumeService;
        this.resumeTextExtractor = resumeTextExtractor;
    }
    @PostMapping("/ask")
    public ResponseEntity<String> askAI(
            @RequestBody Map<String, String> request) {

        String prompt = request.get("prompt");

        String response = aiService.generateAIResponse(prompt);

        return ResponseEntity.ok(response);
    }

@PostMapping("/evaluate-answer")
public ResponseEntity<?> evaluateAnswer(
        @RequestBody Map<String, String> request) {

    try {
        String question = request.get("question");
        String answer = request.get("answer");

        if (question == null || question.isBlank()
                || answer == null || answer.isBlank()) {

            return ResponseEntity.badRequest()
                    .body("Question and answer are required!");
        }

        String evaluation =
                aiService.evaluateInterviewAnswer(question, answer);

        return ResponseEntity.ok(evaluation);

    } catch (Exception e) {
        return ResponseEntity.internalServerError()
                .body("Error evaluating answer: " + e.getMessage());
    }
}

@PostMapping("/mock-interview/{resumeId}")
public ResponseEntity<?> startMockInterview(
        @PathVariable int resumeId,
        @RequestBody Map<String, String> request) {

    try {
        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null) {
            return ResponseEntity.notFound().build();
        }

        String resumeText =
                resumeTextExtractor.extractText(resume.getFilePath());

        if (resumeText == null || resumeText.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("No text found in resume!");
        }

        String previousConversation =
                request.getOrDefault("previousConversation", "");

        String question =
                aiService.generateMockInterviewQuestion(
                        resumeText,
                        previousConversation
                );

        return ResponseEntity.ok(question);

    } catch (Exception e) {
        return ResponseEntity.internalServerError()
                .body("Error starting mock interview: " + e.getMessage());
    }
    
}

@PostMapping("/mock-interview/evaluate")
public ResponseEntity<?> evaluateMockInterviewAnswer(
        @RequestBody Map<String, String> request) {

    try {
        String question = request.get("question");
        String answer = request.get("answer");

        if (question == null || question.isBlank()
                || answer == null || answer.isBlank()) {

            return ResponseEntity.badRequest()
                    .body("Question and answer are required!");
        }

        String evaluation =
                aiService.evaluateInterviewAnswer(question, answer);

        return ResponseEntity.ok(evaluation);

    } catch (Exception e) {
        return ResponseEntity.internalServerError()
                .body("Error evaluating mock interview answer: "
                        + e.getMessage());
    }
}

@PostMapping("/mock-interview/report")
public ResponseEntity<?> generateMockInterviewReport(
        @RequestBody Map<String, String> request) {

    try {
        String conversation = request.get("conversation");

        if (conversation == null || conversation.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Interview conversation is required!");
        }

        String report =
                aiService.generateMockInterviewReport(conversation);

        return ResponseEntity.ok(report);

    } catch (Exception e) {
        return ResponseEntity.internalServerError()
                .body("Error generating interview report: "
                        + e.getMessage());
    }
}


}
