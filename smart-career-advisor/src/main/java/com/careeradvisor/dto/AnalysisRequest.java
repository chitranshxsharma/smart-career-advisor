package com.careeradvisor.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AnalysisRequest {

    @NotBlank(message = "Resume text cannot be empty")
    @Size(max = 5000, message = "Resume text too long (max 5000 characters)")
    private String resumeText;

    @NotBlank(message = "Job description cannot be empty")
    @Size(max = 8000, message = "Job description too long (max 8000 characters)")
    private String jobDescription;

    private String targetRole;
}
