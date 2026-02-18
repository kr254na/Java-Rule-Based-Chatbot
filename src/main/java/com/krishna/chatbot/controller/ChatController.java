package com.krishna.chatbot.controller;
import com.krishna.chatbot.service.ChatbotService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatbotService service;

    public ChatController(ChatbotService service) {
        this.service = service;
    }

    @PostMapping
    public String chat(@RequestBody String message) {
        return service.reply(message);
    }
}
