package com.krishna.chatbot.repo;

import com.krishna.chatbot.entity.Admission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRepository
        extends JpaRepository<Admission, Long> {

    Admission findByCourse(String course);
}
