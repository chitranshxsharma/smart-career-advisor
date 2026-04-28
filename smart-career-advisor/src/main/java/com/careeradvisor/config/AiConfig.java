package com.careeradvisor.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    /**
     * Creates the ChatClient bean using the OpenAI-compatible Groq endpoint.
     * Groq provides FREE access to LLaMA 3, Mixtral, Gemma models.
     *
     * FREE MODELS available on Groq:
     * - llama3-70b-8192   ← Best quality (configured in application.properties)
     * - llama3-8b-8192    ← Faster, lighter
     * - mixtral-8x7b-32768 ← Great for long context
     * - gemma-7b-it       ← Google's model
     */
    @Bean
    public ChatClient chatClient(OpenAiChatModel openAiChatModel) {
        return ChatClient.builder(openAiChatModel)
                .defaultSystem("""
                        You are Smart Career Advisor, an expert AI assistant 
                        specialized in resume optimization, ATS analysis, career coaching,
                        and interview preparation. You give specific, actionable advice.
                        Always be encouraging but honest about gaps.
                        """)
                .build();
    }
}
