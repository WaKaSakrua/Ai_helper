package com.example.ai_helper.controller;

import org.springframework.web.bind.annotation.RestController;
import com.example.ai_helper.DTO.ChatDTO;
import com.example.ai_helper.annotation.RateLimit;

import reactor.core.publisher.Flux;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/chat")
public class ChatController {
    private ChatClient chatClient;

    public ChatController(ChatClient.Builder ChatClientBuilder) {
        this.chatClient = ChatClientBuilder.build();
    }

    @PostMapping
    @RateLimit(permitsPerSecond = 1.0, timeout = 5, message = "对话过于频繁，请5秒后再试")
    public String simple_chat(@RequestBody ChatDTO chatDTO) {
        // 非流式输出一段字符串
        String content = chatClient.prompt()
                .user(chatDTO.getMessage())
                .call()
                .content();
        // TODO 查询对话是否存在，创建一个会话，或者在原有的会话上继续存储对话内容
        return content;
    }

    @PostMapping("/stream")
    @RateLimit(permitsPerSecond = 1.0, timeout = 3, message = "流式对话过于频繁，请3秒后再试")
    public Flux<String> Stream_chat(@RequestBody String entity) {
        // 流式输出字符串
        Flux<String> content = chatClient.prompt()
                .user(entity)
                .stream()
                .content();
        // TODO 查询对话是否存在，创建一个会话，或者在原有的会话上继续存储对话内容
        return content;
    }
}