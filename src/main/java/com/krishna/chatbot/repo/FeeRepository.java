package com.krishna.chatbot.repo;

import com.krishna.chatbot.entity.Fee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeRepository
        extends JpaRepository<Fee, Long> {

    Fee findByCourse(String course);
}
