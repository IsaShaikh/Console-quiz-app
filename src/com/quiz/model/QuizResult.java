package com.quiz.model;

import java.time.LocalDateTime;

public class QuizResult {
    public final String playerName;
    public final QuizTopic topic;
    public final int correct;
    public final int total;
    public final LocalDateTime finishedAt;
    public final long totalTimeSeconds;

    public QuizResult(String playerName, QuizTopic topic, int correct, int total, long totalTimeSeconds) {
        this.playerName = playerName;
        this.topic = topic;
        this.correct = correct;
        this.total = total;
        this.totalTimeSeconds = totalTimeSeconds;
        this.finishedAt = LocalDateTime.now();
    }

    public int scorePercent() {
        return (int) Math.round((correct * 100.0) / Math.max(total, 1));
    }
}
