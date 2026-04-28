package com.careeradvisor.model;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class CareerAnalysis {

    // ATS Match Score (0-100)
    private int matchScore;

    // Score interpretation
    private String scoreLabel;  // Excellent / Good / Fair / Poor

    // Key skills found in both resume and JD
    private List<String> matchedSkills;

    // Skills in JD missing from resume
    private List<String> missingSkills;

    // Resume strengths
    private List<String> strengths;

    // Specific improvement suggestions
    private List<String> improvements;

    // Tailored cover letter paragraph
    private String coverLetterSnippet;

    // Interview preparation tips for this specific JD
    private List<String> interviewTips;

    // Overall summary
    private String summary;

    // One-line actionable next step
    private String nextStep;
}
