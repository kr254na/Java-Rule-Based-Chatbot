package com.krishna.chatbot.repo;

import com.krishna.chatbot.entity.ChatbotIntent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IntentRepository
        extends JpaRepository<ChatbotIntent, Long> {
}
