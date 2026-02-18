package com.krishna.chatbot.service;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmbeddingService {

    private static final List<String> VOCAB = List.of(
            "admission","admissions","apply","open","close",
            "fee","fees","cost","price","structure",
            "bca","mca","btech","mba","deadline","last","date"
    );


    public List<Double> generateEmbedding(String text) {
        text = text.toLowerCase();
        List<Double> vector = new ArrayList<>();

        for (String word : VOCAB) {
            vector.add(text.contains(word) ? 1.0 : 0.0);
        }
        return vector;
    }
}
