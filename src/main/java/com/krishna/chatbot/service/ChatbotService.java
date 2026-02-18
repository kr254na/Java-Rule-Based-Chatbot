package com.krishna.chatbot.service;

import com.krishna.chatbot.entity.Admission;
import com.krishna.chatbot.entity.ChatbotIntent;
import com.krishna.chatbot.entity.Fee;
import com.krishna.chatbot.repo.AdmissionRepository;
import com.krishna.chatbot.repo.FeeRepository;
import com.krishna.chatbot.repo.IntentRepository;
import com.krishna.chatbot.util.CosineSimilarityUtil;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ChatbotService {

    private final IntentRepository intentRepo;
    private final AdmissionRepository admissionRepo;
    private final FeeRepository feeRepo;
    private final EmbeddingService embeddingService;

    public ChatbotService(IntentRepository intentRepo,
                          AdmissionRepository admissionRepo,
                          FeeRepository feeRepo,
                          EmbeddingService embeddingService) {
        this.intentRepo = intentRepo;
        this.admissionRepo = admissionRepo;
        this.feeRepo = feeRepo;
        this.embeddingService = embeddingService;
    }

    public String reply(String userMessage) {

        List<Double> userVector =
                embeddingService.generateEmbedding(userMessage);

        ChatbotIntent bestIntent = null;
        double bestScore = 0;

        for (ChatbotIntent intent : intentRepo.findAll()) {
            double score = CosineSimilarityUtil.cosineSimilarity(
                    userVector, intent.getEmbedding());
            System.out.println("User vector - "+userVector);
            System.out.println(intent.getIntent()+" - "+intent.getSampleText()+" - "+intent.getEmbedding());
            System.out.println("Score - "+score);
            if (score > bestScore) {
                bestScore = score;
                bestIntent = intent;
            }
        }
        if (bestIntent == null || bestScore < 0.5)
            return "Sorry, I couldn't understand your query.";

        return takeDecision(bestIntent.getIntent(), userMessage);
    }

    private String extractCourse(String msg) {
        msg = msg.toUpperCase();
        List<Fee> courses = feeRepo.findAll();
        for(Fee course:courses)
        {
            if(msg.contains(course.getCourse()))
            {
                return course.getCourse();
            }
        }
        return "NOT FOUND"; // default
    }

    private String takeDecision(String intent, String msg) {

        String course = extractCourse(msg);

        try {
            if (intent.equals("ADMISSION_STATUS")) {
                Admission ad = admissionRepo.findByCourse(course);
                return "Admissions for " + course + " are " +
                        ad.getStatus() + " till " + ad.getLastDate();
            }

            if (intent.equals("FEE_DETAILS")) {
                Fee fee = feeRepo.findByCourse(course);
                return "The total fee for " + course +
                        " is ₹" + fee.getAmount();
            }
        }
        catch (Exception e)
        {
            return "Please select the course whose fees you want to know";
        }

        return "No data available.";
    }
}
