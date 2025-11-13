package com.tracker.financetracker.chat.controller;

import com.tracker.financetracker.chat.dto.ChatMessage;
import com.tracker.financetracker.chat.dto.MessageType;
import lombok.extern.log4j.Log4j2;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@Log4j2
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat/sendMessage")
    public void sendMessage(ChatMessage message) {
        log.info("Sending message: {}", message);

        if (message.getRecipient() != null) {
            messagingTemplate.convertAndSendToUser(message.getRecipient(), "/queue/messages", message);
        } else {
            messagingTemplate.convertAndSend("/topic/public", message);
        }
    }

    @MessageMapping("/chat/newUser")
    @SendTo("/topic/public")
    public ChatMessage newUser(ChatMessage message) {
        log.info("Sending message: {}", message);

        message.setType(MessageType.JOIN);
        return message;
    }

    @MessageMapping("/chat/adminBroadcast")
    public void adminBroadcast(ChatMessage message) {
        log.info("Sending message: {}", message);

        messagingTemplate.convertAndSend("/topic/public", message);
    }


    @MessageMapping("/chat/sendToAdmin")
    public void sendToAdmin(ChatMessage message) {
        log.info("Sending message: {}", message);

        String adminUsername = "admin";
        messagingTemplate.convertAndSendToUser(adminUsername, "/queue/messages", message);
    }

}