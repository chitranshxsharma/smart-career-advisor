package com.careeradvisor.service;

import com.careeradvisor.dto.AnalysisRequest;
import com.careeradvisor.model.CareerAnalysis;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CareerAdvisorService {

    private final ChatClient chatClient;

    /**
     * Main method: Analyzes resume vs job description using Groq AI
     */
    public CareerAnalysis analyzeResume(AnalysisRequest request) {
        log.info("Starting resume analysis for role: {}", request.getTargetRole());

        String prompt = buildAnalysisPrompt(request);
        String aiResponse = callGroqAI(prompt);

        log.debug("AI Response received, parsing...");
        return parseAIResponse(aiResponse);
    }

    /**
     * Generates a tailored cover letter using AI
     */
    public String generateCoverLetter(AnalysisRequest request) {
        log.info("Generating cover letter for role: {}", request.getTargetRole());

        String prompt = """
                You are an expert career coach. Write a compelling, personalized cover letter 
                based on this resume and job description.
                
                Target Role: %s
                
                RESUME:
                %s
                
                JOB DESCRIPTION:
                %s
                
                Write a professional cover letter (3 paragraphs):
                1. Opening - Why this role excites you + your top relevant achievement
                2. Body - Match 3 specific skills from JD with your experience
                3. Closing - Call to action
                
                Keep it under 300 words. Be specific, not generic.
                """.formatted(
                request.getTargetRole(),
                request.getResumeText(),
                request.getJobDescription()
        );

        return callGroqAI(prompt);
    }

    /**
     * Generates mock interview questions based on JD
     */
    public List<String> generateInterviewQuestions(AnalysisRequest request) {
        log.info("Generating interview questions for: {}", request.getTargetRole());

        String prompt = """
                You are an experienced technical interviewer. 
                Based on this job description, generate 8 likely interview questions.
                Mix behavioral (2), technical (4), and situational (2) questions.
                
                JOB DESCRIPTION:
                %s
                
                CANDIDATE'S RESUME:
                %s
                
                Format: Return ONLY the questions, one per line, numbered 1-8.
                Make them specific to the JD, not generic.
                """.formatted(request.getJobDescription(), request.getResumeText());

        String response = callGroqAI(prompt);
        return Arrays.stream(response.split("\n"))
                .filter(line -> !line.isBlank())
                .map(String::trim)
                .collect(Collectors.toList());
    }

    // ─────────────────────────────────────────────────────────
    // PRIVATE HELPERS
    // ─────────────────────────────────────────────────────────

    private String buildAnalysisPrompt(AnalysisRequest request) {
        return """
                You are an expert ATS (Applicant Tracking System) and career coach AI.
                Analyze the resume against the job description with precision.
                
                TARGET ROLE: %s
                
                ═══ RESUME ═══
                %s
                
                ═══ JOB DESCRIPTION ═══
                %s
                
                Provide analysis in EXACTLY this format (keep section headers):
                
                MATCH_SCORE: [number 0-100]
                
                MATCHED_SKILLS:
                - [skill 1]
                - [skill 2]
                - [skill 3]
                
                MISSING_SKILLS:
                - [skill 1]
                - [skill 2]
                - [skill 3]
                
                STRENGTHS:
                - [strength 1]
                - [strength 2]
                - [strength 3]
                
                IMPROVEMENTS:
                - [specific improvement 1]
                - [specific improvement 2]
                - [specific improvement 3]
                
                INTERVIEW_TIPS:
                - [tip 1]
                - [tip 2]
                - [tip 3]
                
                SUMMARY:
                [2-3 sentence overall assessment]
                
                NEXT_STEP:
                [One specific actionable step to take TODAY]
                """.formatted(
                request.getTargetRole() != null ? request.getTargetRole() : "Not specified",
                request.getResumeText(),
                request.getJobDescription()
        );
    }

    private String callGroqAI(String prompt) {
        try {
            return chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();
        } catch (Exception e) {
            log.error("Error calling Groq AI: {}", e.getMessage());
            throw new RuntimeException("AI service unavailable. Please check your API key. Error: " + e.getMessage());
        }
    }

    private CareerAnalysis parseAIResponse(String response) {
        return CareerAnalysis.builder()
                .matchScore(extractScore(response))
                .scoreLabel(getScoreLabel(extractScore(response)))
                .matchedSkills(extractBulletList(response, "MATCHED_SKILLS"))
                .missingSkills(extractBulletList(response, "MISSING_SKILLS"))
                .strengths(extractBulletList(response, "STRENGTHS"))
                .improvements(extractBulletList(response, "IMPROVEMENTS"))
                .interviewTips(extractBulletList(response, "INTERVIEW_TIPS"))
                .summary(extractSection(response, "SUMMARY"))
                .nextStep(extractSection(response, "NEXT_STEP"))
                .build();
    }

    private int extractScore(String response) {
        Pattern pattern = Pattern.compile("MATCH_SCORE:\\s*(\\d+)");
        Matcher matcher = pattern.matcher(response);
        if (matcher.find()) {
            int score = Integer.parseInt(matcher.group(1));
            return Math.min(100, Math.max(0, score));
        }
        return 50; // default
    }

    private String getScoreLabel(int score) {
        if (score >= 80) return "Excellent Match";
        if (score >= 60) return "Good Match";
        if (score >= 40) return "Fair Match";
        return "Needs Improvement";
    }

    private List<String> extractBulletList(String response, String section) {
        String sectionContent = extractSection(response, section);
        return Arrays.stream(sectionContent.split("\n"))
                .map(String::trim)
                .filter(line -> line.startsWith("-") || line.startsWith("•") || line.startsWith("*"))
                .map(line -> line.replaceFirst("^[-•*]\\s*", ""))
                .filter(line -> !line.isBlank())
                .collect(Collectors.toList());
    }

    private String extractSection(String response, String sectionName) {
        Pattern pattern = Pattern.compile(
                sectionName + ":\\s*\n?(.*?)(?=\n[A-Z_]+:|$)",
                Pattern.DOTALL
        );
        Matcher matcher = pattern.matcher(response);
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        return "";
    }
}
