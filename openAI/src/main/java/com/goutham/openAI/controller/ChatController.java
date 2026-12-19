package com.goutham.openAI.controller;

import com.goutham.openAI.advisors.TokenAuditUsageAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    @GetMapping("/chat")
    public String chatMessage(@RequestParam("message") String  message){
        return chatClient.prompt()
                //.advisors(new TokenAuditUsageAdvisor())
                .system("""
                        you are an internal IT team assistant""")
                .user(message)
                .call().content();

    }

}
