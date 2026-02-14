package com.example.ai_helper.controller;
import org.springframework.web.bind.annotation.RestController;
import com.example.ai_helper.DTO.ChatDTO;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
@RestController
@RequestMapping("/chat")
public class ChatController {
    private ChatClient chatClient;
    public ChatController(ChatClient.Builder ChatClientBuilder){
        this.chatClient=ChatClientBuilder.build();
    }
    @PostMapping
    public String simple_chat(@RequestBody ChatDTO chatDTO){
        //非流式输出一段字符串
        String content = chatClient.prompt()
        .user(chatDTO.getMessage())
        .call()
        .content();
        //TODO 查询对话是否存在，创建一个会话，或者在原有的会话上继续存储对话内容
        return content;
    }
    
}
