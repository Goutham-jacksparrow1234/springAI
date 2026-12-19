package com.goutham.openAI.config;

import com.goutham.openAI.advisors.TokenAuditUsageAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder  chatClientBuilder){
        return  chatClientBuilder
                .defaultAdvisors(List.of(new SimpleLoggerAdvisor(),new TokenAuditUsageAdvisor()))
                .defaultSystem("""
                        your an internal HR assistant
                        """)
                .defaultUser("hi, how can you help me? ")
                .build();
    }
}
