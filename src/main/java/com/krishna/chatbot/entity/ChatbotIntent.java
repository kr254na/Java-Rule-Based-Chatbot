package com.krishna.chatbot.entity;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.List;

@Entity
public class ChatbotIntent {

    @Id
    @GeneratedValue
    private Long id;

    private String intent;

    public String getIntent() {
        return intent;
    }

    public String getSampleText() {
        return sampleText;
    }

    private String sampleText;

    public List<Double> getEmbedding() {
        return embedding;
    }

    public void setIntent(String intent) {
        this.intent = intent;
    }

    public void setSampleText(String sampleText) {
        this.sampleText = sampleText;
    }

    public void setEmbedding(List<Double> embedding) {
        this.embedding = embedding;
    }

    @ElementCollection
    private List<Double> embedding;

}
