package com.careeradvisor.controller;

import com.careeradvisor.dto.AnalysisRequest;
import com.careeradvisor.model.CareerAnalysis;
import com.careeradvisor.service.CareerAdvisorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Web Controller for the Thymeleaf-based UI
 * Renders HTML pages for browser access
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class WebController {

    private final CareerAdvisorService careerAdvisorService;

    /**
     * Home page - shows the input form
     */
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("request", new AnalysisRequest());
        return "index";
    }

    /**
     * Handles form submission - shows analysis results
     */
    @PostMapping("/analyze")
    public String analyze(@Valid @ModelAttribute("request") AnalysisRequest request,
                          BindingResult result,
                          Model model) {
        if (result.hasErrors()) {
            return "index";
        }

        try {
            CareerAnalysis analysis = careerAdvisorService.analyzeResume(request);
            model.addAttribute("analysis", analysis);
            model.addAttribute("request", request);
            model.addAttribute("scoreColor", getScoreColor(analysis.getMatchScore()));
            return "result";
        } catch (Exception e) {
            log.error("Analysis failed: {}", e.getMessage());
            model.addAttribute("error", e.getMessage());
            model.addAttribute("request", request);
            return "index";
        }
    }

    /**
     * Cover letter page
     */
    @PostMapping("/cover-letter")
    public String coverLetter(@Valid @ModelAttribute("request") AnalysisRequest request,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            return "index";
        }
        try {
            String coverLetter = careerAdvisorService.generateCoverLetter(request);
            model.addAttribute("coverLetter", coverLetter);
            model.addAttribute("request", request);
            return "cover-letter";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("request", request);
            return "index";
        }
    }

    private String getScoreColor(int score) {
        if (score >= 80) return "#22c55e"; // green
        if (score >= 60) return "#f59e0b"; // amber
        if (score >= 40) return "#f97316"; // orange
        return "#ef4444"; // red
    }
}
