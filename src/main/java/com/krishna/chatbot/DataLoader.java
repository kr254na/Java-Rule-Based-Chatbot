package com.krishna.chatbot;

import com.krishna.chatbot.entity.Admission;
import com.krishna.chatbot.entity.ChatbotIntent;
import com.krishna.chatbot.entity.Fee;
import com.krishna.chatbot.repo.AdmissionRepository;
import com.krishna.chatbot.repo.FeeRepository;
import com.krishna.chatbot.repo.IntentRepository;
import com.krishna.chatbot.service.EmbeddingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataLoader {


    @Bean
    CommandLineRunner loadCollegeData(AdmissionRepository admissionRepo,
                                      FeeRepository feeRepo) {

        return args -> {

            admissionRepo.saveAll(List.of(
                    new Admission("BCA", "OPEN", LocalDate.of(2025, 6, 30)),
                    new Admission("MCA", "CLOSED", LocalDate.of(2025, 5, 31)),
                    new Admission("BSC IT", "OPEN", LocalDate.of(2025, 6, 20)),
                    new Admission("BTECH CSE", "OPEN", LocalDate.of(2025, 7, 15)),
                    new Admission("BTECH AI", "OPEN", LocalDate.of(2025, 7, 10)),
                    new Admission("BCOM", "OPEN", LocalDate.of(2025, 6, 25)),
                    new Admission("BBA", "OPEN", LocalDate.of(2025, 6, 28)),
                    new Admission("BA", "OPEN", LocalDate.of(2025, 6, 18)),
                    new Admission("BSC MATH", "OPEN", LocalDate.of(2025, 6, 22)),
                    new Admission("BSC PHYSICS", "CLOSED", LocalDate.of(2025, 6, 10)),
                    new Admission("MBA", "OPEN", LocalDate.of(2025, 7, 5)),
                    new Admission("MTECH", "OPEN", LocalDate.of(2025, 7, 8)),
                    new Admission("DIPLOMA CS", "OPEN", LocalDate.of(2025, 6, 12)),
                    new Admission("DIPLOMA IT", "OPEN", LocalDate.of(2025, 6, 14)),
                    new Admission("PHD CS", "OPEN", LocalDate.of(2025, 8, 31))
            ));

            feeRepo.saveAll(List.of(
                    new Fee("BCA", 75000.0),
                    new Fee("MCA", 95000.0),
                    new Fee("BSC IT", 68000.0),
                    new Fee("BTECH CSE", 145000.0),
                    new Fee("BTECH AI", 155000.0),
                    new Fee("BCOM", 42000.0),
                    new Fee("BBA", 65000.0),
                    new Fee("BA", 38000.0),
                    new Fee("BSC MATH", 46000.0),
                    new Fee("BSC PHYSICS", 47000.0),
                    new Fee("MBA", 180000.0),
                    new Fee("MTECH", 160000.0),
                    new Fee("DIPLOMA CS", 35000.0),
                    new Fee("DIPLOMA IT", 36000.0),
                    new Fee("PHD CS", 90000.0)
            ));

            System.out.println(" 15 courses admission & fee data inserted");
        };
    }

    @Bean
    CommandLineRunner loadChatbotIntents(IntentRepository repo,
                                         EmbeddingService embeddingService) {

        return args -> {

            List<String> admissionSamples = List.of(
                    "Is admission open for course?",
                    "Are admissions open?",
                    "Admission status",
                    "Can I apply now?",
                    "Is admission closed?",
                    "Last date for admission?"
            );

            List<String> feeSamples = List.of(
                    "What is the course fee?",
                    "How much is the fee?",
                    "Fee details",
                    "Total fee structure",
                    "Course cost"
            );

            // Admission Intent
            for (String text : admissionSamples) {
                ChatbotIntent intent = new ChatbotIntent();
                intent.setIntent("ADMISSION_STATUS");
                intent.setSampleText(text);
                intent.setEmbedding(embeddingService.generateEmbedding(text));
                repo.save(intent);
            }

            // Fee Intent
            for (String text : feeSamples) {
                ChatbotIntent intent = new ChatbotIntent();
                intent.setIntent("FEE_DETAILS");
                intent.setSampleText(text);
                intent.setEmbedding(embeddingService.generateEmbedding(text));
                repo.save(intent);
            }

            System.out.println(" Chatbot intents inserted (course-independent)");
        };
    }
}
