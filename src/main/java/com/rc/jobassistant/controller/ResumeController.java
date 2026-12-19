
package com.rc.jobassistant.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.rc.jobassistant.model.Resume;
import com.rc.jobassistant.service.ResumeService;
import com.rc.jobassistant.service.ResumeTextExtractor;
import com.rc.jobassistant.service.ResumeSkillExtractor;
import com.rc.jobassistant.service.UserService;
import com.rc.jobassistant.service.AIService;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    private final ResumeService resumeService;
    private final ResumeTextExtractor resumeTextExtractor;
    private final ResumeSkillExtractor resumeSkillExtractor;
    private final UserService userService;
    private final AIService aiService;

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    public ResumeController(
            ResumeService resumeService,
            ResumeTextExtractor resumeTextExtractor,
            ResumeSkillExtractor resumeSkillExtractor,
            UserService userService,
            AIService aiService) {

        this.resumeService = resumeService;
        this.resumeTextExtractor = resumeTextExtractor;
        this.resumeSkillExtractor = resumeSkillExtractor;
        this.userService = userService;
        this.aiService = aiService;
    }

    // Upload Resume
    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(
            @RequestParam int userId,
            @RequestParam("file") MultipartFile file) {

        Path filePath = null;

        try {

            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body("Please select a resume!");
            }

            if (file.getSize() > MAX_FILE_SIZE) {
                return ResponseEntity.badRequest()
                        .body("File size must not exceed 5 MB!");
            }

            String originalName = file.getOriginalFilename();

            if (originalName == null ||
                    !originalName.toLowerCase().endsWith(".pdf")) {
                return ResponseEntity.badRequest()
                        .body("Only PDF resumes are allowed!");
            }

            if (!"application/pdf".equalsIgnoreCase(file.getContentType())) {
                return ResponseEntity.badRequest()
                        .body("Invalid PDF content type!");
            }

            // Check PDF file signature
            byte[] fileBytes = file.getBytes();

            if (fileBytes.length < 5 ||
                    fileBytes[0] != '%' ||
                    fileBytes[1] != 'P' ||
                    fileBytes[2] != 'D' ||
                    fileBytes[3] != 'F' ||
                    fileBytes[4] != '-') {

                return ResponseEntity.badRequest()
                        .body("Uploaded file is not a valid PDF!");
            }

            Path uploadDirectory = Path.of("uploads").toAbsolutePath();

            Files.createDirectories(uploadDirectory);

            String savedName = UUID.randomUUID() + ".pdf";

            filePath = uploadDirectory.resolve(savedName);

            file.transferTo(filePath.toFile());

            Resume resume = new Resume(
                    userId,
                    originalName,
                    filePath.toString()
            );

            // Save resume and get generated database ID
            int resumeId = resumeService.saveResume(resume);

            if (resumeId > 0) {

                return ResponseEntity.ok(
                        Map.of(
                                "message", "Resume uploaded successfully!",
                                "resumeId", resumeId
                        )
                );
            }

            Files.deleteIfExists(filePath);

            return ResponseEntity.internalServerError()
                    .body("Resume upload failed!");

        } catch (IOException e) {

            // Delete uploaded file if saving fails
            try {
                if (filePath != null) {
                    Files.deleteIfExists(filePath);
                }
            } catch (IOException ignored) {
                // Cleanup failure
            }

            return ResponseEntity.internalServerError()
                    .body("Error uploading resume!");
        }
    }

    // Extract PDF Text
    @GetMapping("/extract/{resumeId}")
    public ResponseEntity<?> extractResumeText(
            @PathVariable int resumeId) {

        try {
            Resume resume = resumeService.getResumeById(resumeId);

            if (resume == null) {
                return ResponseEntity.notFound().build();
            }

            String extractedText =
                    resumeTextExtractor.extractText(resume.getFilePath());

            return ResponseEntity.ok(extractedText);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error extracting resume text!");
        }
    }

    // Extract Resume Skills
    @GetMapping("/skills/{resumeId}")
    public ResponseEntity<?> extractResumeSkills(
            @PathVariable int resumeId) {

        try {
            Resume resume = resumeService.getResumeById(resumeId);

            if (resume == null) {
                return ResponseEntity.notFound().build();
            }

            String resumeText =
                    resumeTextExtractor.extractText(resume.getFilePath());

            List<String> skills =
                    resumeSkillExtractor.extractSkills(resumeText);

            return ResponseEntity.ok(skills);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error extracting skills!");
        }
    }

    // Update User Skills
    @PutMapping("/update-skills/{resumeId}")
    public ResponseEntity<?> updateSkillsFromResume(
            @PathVariable int resumeId) {

        try {
            Resume resume = resumeService.getResumeById(resumeId);

            if (resume == null) {
                return ResponseEntity.notFound().build();
            }

            String resumeText =
                    resumeTextExtractor.extractText(resume.getFilePath());

            List<String> skills =
                    resumeSkillExtractor.extractSkills(resumeText);

            if (skills.isEmpty()) {
                return ResponseEntity.ok("No skills found in resume!");
            }

            String skillsText = String.join(", ", skills);

            int result = userService.updateUserSkills(
                    resume.getUserId(), skillsText);

            if (result > 0) {
                return ResponseEntity.ok(
                        "User skills updated successfully: " + skillsText);
            }

            return ResponseEntity.badRequest().body("User not found!");

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error updating skills!");
        }
    }

    // AI Resume Analysis
    @PostMapping("/analyze/{resumeId}")
    public ResponseEntity<?> analyzeResume(
            @PathVariable int resumeId) {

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

            String analysis = aiService.analyzeResume(resumeText);

            return ResponseEntity.ok(analysis);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error analyzing resume!");
        }
    }

    // AI Interview Question Generator
    @GetMapping("/interview-questions/{resumeId}")
    public ResponseEntity<?> generateInterviewQuestions(
            @PathVariable int resumeId) {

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

            String questions =
                    aiService.generateInterviewQuestions(resumeText);

            return ResponseEntity.ok(questions);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error generating interview questions!");
        }
    }
}
