package com.tracker.financetracker.chat.dto;

import lombok.Data;

@Data
public class ChatMessage {
    private String sender;
    private String content;
    private MessageType type;
    private String recipient;
}