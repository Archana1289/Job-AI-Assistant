
package com.rc.jobassistant.service;

import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class AIService {

    private final Client client;

    public AIService() {
        this.client = new Client();
    }

    // Normal AI question
    public String generateAIResponse(String prompt) {

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3.5-flash-lite",
                        prompt,
                        null
                );

        return response.text();
    }

    // AI Resume Analyzer
    public String analyzeResume(String resumeText) {

        String prompt = """
                You are an expert technical recruiter.

                Analyze the following candidate resume.

                Provide:
                1. Overall resume evaluation.
                2. Technical skills identified.
                3. Candidate strengths.
                4. Missing or important skills.
                5. Suggestions to improve the resume.
                6. Suitable fresher Java developer job roles.

                Keep the explanation simple and beginner-friendly.

                Resume:
                """ + resumeText;

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3.5-flash-lite",
                        prompt,
                        null
                );

        return response.text();
    }

public String recommendJobs(String resumeText, String jobsText) {

    String prompt = """
            You are an expert AI career advisor.

            Analyze the candidate's resume and compare it
            with the available job opportunities.

            Resume:
            """ + resumeText + """

            Available Jobs:
            """ + jobsText + """

            For each suitable job, provide:
            1. Job title and company.
            2. Match percentage.
            3. Skills matched.
            4. Missing skills.
            5. Why this job is suitable.
            6. Suggestions to improve the candidate's chances.

            Recommend the most suitable jobs first.
            Explain in simple language.
            """;

    GenerateContentResponse response =
            client.models.generateContent(
                    "gemini-3.5-flash-lite",
                    prompt,
                    null
            );

    return response.text();
}

public String generateInterviewQuestions(String resumeText) {

    String prompt = """
            You are an experienced technical interviewer.

            Based on the candidate's resume, generate 10
            technical interview questions for a fresher Java developer.

            Include questions from:
            1. Core Java and OOP concepts.
            2. Collections and Exception Handling.
            3. SQL and MySQL.
            4. Spring Boot and REST APIs.
            5. Projects mentioned in the resume.

            Arrange questions from basic to intermediate.
            Do not provide answers.
            Number each question clearly.
            """ + "\nCandidate Resume:\n" + resumeText;

    GenerateContentResponse response =
            client.models.generateContent(
                    "gemini-3.5-flash-lite",
                    prompt,
                    null
            );

    return response.text();
}

public String evaluateInterviewAnswer(
        String question, String answer) {

    String prompt = """
            You are an experienced Java technical interviewer.

            Evaluate the candidate's interview answer.

            Interview Question:
            """ + question + """

            Candidate Answer:
            """ + answer + """

            Provide the following:
            1. Score out of 10.
            2. What the candidate explained correctly.
            3. What is missing or incorrect.
            4. How to improve the answer.
            5. A better sample answer suitable for a fresher.

            Be honest, supportive and beginner-friendly.
            """;

    GenerateContentResponse response =
            client.models.generateContent(
                    "gemini-3.5-flash-lite",
                    prompt,
                    null
            );

    return response.text();
}

public String generateMockInterviewQuestion(
        String resumeText, String previousConversation) {

    String prompt = """
            You are an experienced technical interviewer
            conducting a mock interview for a fresher Java developer.

            Candidate Resume:
            """ + resumeText + """

            Previous Interview Conversation:
            """ + previousConversation + """

            Instructions:
            1. Ask exactly ONE interview question.
            2. Start with basic Java questions.
            3. Gradually ask intermediate questions.
            4. Include Core Java, OOP, Collections,
               SQL, Spring Boot and project-related questions.
            5. Consider the previous conversation.
            6. Do not repeat previously asked questions.
            7. Do not provide the answer.
            8. Keep the question clear and beginner-friendly.
            """;

    GenerateContentResponse response =
            client.models.generateContent(
                    "gemini-3.5-flash-lite",
                    prompt,
                    null
            );

    return response.text();
}

public String generateMockInterviewReport(String conversation) {

    String prompt = """
            You are an experienced technical interviewer.

            Evaluate the candidate's complete mock interview.

            Interview Conversation:
            """ + conversation + """

            Generate a final interview performance report containing:

            1. Overall score out of 10.
            2. Number of questions answered.
            3. Strong technical areas.
            4. Weak technical areas.
            5. Mistakes made by the candidate.
            6. Suggestions for improvement.
            7. Final interview readiness assessment.

            Be honest, supportive and beginner-friendly.
            """;

    GenerateContentResponse response =
            client.models.generateContent(
                    "gemini-3.5-flash-lite",
                    prompt,
                    null
            );

    return response.text();
}

}
