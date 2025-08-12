package com.example.KafkaProject.DTo;


import java.time.LocalDateTime;

public class GameDto {

    private double score;

    private Long user_id;


    private LocalDateTime createdAt;

    public GameDto() {
    }

    public GameDto(double score, Long user_id, LocalDateTime createdAt) {
        this.score = score;
        this.user_id = user_id;
        this.createdAt = createdAt;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public Long getUser_id() {
        return user_id;
    }

    public void setUser_id(Long user_id) {
        this.user_id = user_id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
