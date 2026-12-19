package com.goutham.openAI.controller;

import com.goutham.openAI.model.CountryCities;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class StructuredOutputController {

    private final ChatClient chatClient;

    public StructuredOutputController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }

    @GetMapping("/chat-bean")
    public ResponseEntity<CountryCities> structuredChatResponse(@RequestParam("message") String message) {
        CountryCities countryCities= chatClient.prompt()
                .user(message)
                .call().entity(CountryCities.class);
return org.springframework.http.ResponseEntity.ok(countryCities);

    }

    @GetMapping("/chat-list")
    public ResponseEntity<List<String>> structuredListChatResponse(@RequestParam("message") String message) {
        List<String> countryCities= chatClient.prompt()
                .user(message)
                .call().entity(new ListOutputConverter());
        return org.springframework.http.ResponseEntity.ok(countryCities);

    }

    @GetMapping("/chat-map")
    public ResponseEntity<Map<String,Object>> structuredMapChatResponse(@RequestParam("message") String message) {
        Map<String,Object> countryCities= chatClient.prompt()
                .user(message)
                .call().entity(new MapOutputConverter());
        return org.springframework.http.ResponseEntity.ok(countryCities);

    }

//    @GetMapping("/chat-bean")
//    public ResponseEntity<CountryCities> structuredBeanChatResponse(@RequestParam("message") String message) {
//        CountryCities countryCities= chatClient.prompt()
//                .user(message)
//                .call().entity(new BeanOutputConverter<>(CountryCities.class));
//        return org.springframework.http.ResponseEntity.ok(countryCities);
//
//    }

    @GetMapping("/chat-bean-list")
    public ResponseEntity<List<CountryCities>> structuredBeanListChatResponse(@RequestParam("message") String message) {
        List<CountryCities> countryCities= chatClient.prompt()
                .user(message)
                .call().entity(new ParameterizedTypeReference<List<CountryCities>>() {});
        return org.springframework.http.ResponseEntity.ok(countryCities);

    }
}
