package com.careeradvisor;

import com.careeradvisor.dto.AnalysisRequest;
import com.careeradvisor.model.CareerAnalysis;
import com.careeradvisor.service.CareerAdvisorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.ai.chat.client.ChatClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;

@SpringBootTest
class SmartCareerAdvisorApplicationTests {

    @Autowired
    private CareerAdvisorService careerAdvisorService;

    @MockBean
    private ChatClient chatClient;

    @Test
    void contextLoads() {
        assertThat(careerAdvisorService).isNotNull();
    }

    @Test
    void analysisRequestBuildsCorrectly() {
        AnalysisRequest request = new AnalysisRequest();
        request.setResumeText("Java Developer with 3 years experience in Spring Boot, REST APIs");
        request.setJobDescription("Looking for Java Developer with Spring Boot and microservices experience");
        request.setTargetRole("Senior Java Developer");

        assertThat(request.getResumeText()).contains("Spring Boot");
        assertThat(request.getJobDescription()).contains("microservices");
        assertThat(request.getTargetRole()).isEqualTo("Senior Java Developer");
    }

    @Test
    void careerAnalysisModelBuildsCorrectly() {
        CareerAnalysis analysis = CareerAnalysis.builder()
                .matchScore(75)
                .scoreLabel("Good Match")
                .summary("Strong candidate with minor skill gaps")
                .nextStep("Add Kubernetes to your resume")
                .build();

        assertThat(analysis.getMatchScore()).isEqualTo(75);
        assertThat(analysis.getScoreLabel()).isEqualTo("Good Match");
        assertThat(analysis.getSummary()).isNotBlank();
    }
}
