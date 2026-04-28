package com.careeradvisor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartCareerAdvisorApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartCareerAdvisorApplication.class, args);
        System.out.println("""
                ╔══════════════════════════════════════════════╗
                ║       Smart Career Advisor - STARTED!        ║
                ║    Visit: http://localhost:9090              ║
                ║    Powered by Groq AI + Spring AI            ║
                ╚══════════════════════════════════════════════╝
                """);
    }
}
