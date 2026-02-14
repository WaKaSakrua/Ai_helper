package com.example.ai_helper.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatDTO {
    //信息
    private String message;
    //对话ID
    private String chatid;
}
