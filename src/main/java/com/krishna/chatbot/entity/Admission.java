package com.krishna.chatbot.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "admission")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String course;

    @Column(nullable = false)
    private String status;

    @Column(name = "last_date")
    private LocalDate lastDate;

    public Admission() {}

    public Admission(String course, String status, LocalDate lastDate) {
        this.course = course;
        this.status = status;
        this.lastDate = lastDate;
    }

    public Long getId() {
        return id;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getLastDate() {
        return lastDate;
    }

    public void setLastDate(LocalDate lastDate) {
        this.lastDate = lastDate;
    }
}
