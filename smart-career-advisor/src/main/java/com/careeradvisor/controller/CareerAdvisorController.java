package com.careeradvisor.controller;

import com.careeradvisor.dto.AnalysisRequest;
import com.careeradvisor.model.CareerAnalysis;
import com.careeradvisor.service.CareerAdvisorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API Controller for Smart Career Advisor
 * All endpoints return JSON — can be consumed by any frontend or mobile app
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/career")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Allow frontend apps to call this API
public class CareerAdvisorController {

    private final CareerAdvisorService careerAdvisorService;

    /**
     * POST /api/v1/career/analyze
     * Main endpoint: Analyzes resume vs job description
     * Returns ATS score, skills match, improvements, interview tips
     */
    @PostMapping("/analyze")
    public ResponseEntity<CareerAnalysis> analyzeResume(@Valid @RequestBody AnalysisRequest request) {
        log.info("Received analysis request for role: {}", request.getTargetRole());
        CareerAnalysis analysis = careerAdvisorService.analyzeResume(request);
        return ResponseEntity.ok(analysis);
    }

    /**
     * POST /api/v1/career/cover-letter
     * Generates a tailored cover letter for the specific JD
     */
    @PostMapping("/cover-letter")
    public ResponseEntity<Map<String, String>> generateCoverLetter(@Valid @RequestBody AnalysisRequest request) {
        log.info("Generating cover letter for role: {}", request.getTargetRole());
        String coverLetter = careerAdvisorService.generateCoverLetter(request);
        return ResponseEntity.ok(Map.of(
                "coverLetter", coverLetter,
                "role", request.getTargetRole() != null ? request.getTargetRole() : "Not specified"
        ));
    }

    /**
     * POST /api/v1/career/interview-questions
     * Generates role-specific mock interview questions
     */
    @PostMapping("/interview-questions")
    public ResponseEntity<Map<String, Object>> generateInterviewQuestions(@Valid @RequestBody AnalysisRequest request) {
        log.info("Generating interview questions for: {}", request.getTargetRole());
        List<String> questions = careerAdvisorService.generateInterviewQuestions(request);
        return ResponseEntity.ok(Map.of(
                "role", request.getTargetRole() != null ? request.getTargetRole() : "Not specified",
                "questions", questions,
                "totalQuestions", questions.size()
        ));
    }

    /**
     * GET /api/v1/career/health
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "Smart Career Advisor",
                "aiProvider", "Groq (Free)",
                "model", "LLaMA 3 70B"
        ));
    }
}
