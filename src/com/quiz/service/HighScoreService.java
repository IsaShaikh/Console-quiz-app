package com.quiz.service;

import com.quiz.model.QuizResult;
import com.quiz.model.QuizTopic;

import java.io.*;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

//===============================================================================================
// com/quiz/service/HighScoreService.java — Saves and retrieves high scores from a CSV file.
//===============================================================================================

public class HighScoreService {
    private static final String FILE = "highscores.csv";
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public void save(QuizResult r) {
        String line = String.join(",",
                esc(r.playerName),
                r.topic.name(),
                Integer.toString(r.correct),
                Integer.toString(r.total),
                Integer.toString(r.scorePercent()),
                Long.toString(r.totalTimeSeconds),
                F.format(r.finishedAt));
        try {
            Files.writeString(Path.of(FILE), line + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Could not save high score: " + e.getMessage());
        }
    }

    public List<String> top(QuizTopic topic, int n) {
        try {
            if (!Files.exists(Path.of(FILE))) return List.of();
            return Files.readAllLines(Path.of(FILE)).stream()
                    .map(l -> l.split(",", -1))
                    .filter(a -> a.length >= 7 && a[1].equals(topic.name()))
                    .sorted((a, b) -> Integer.compare(Integer.parseInt(b[4]), Integer.parseInt(a[4])))
                    .limit(n)
                    .map(a -> String.format("%s — %s%% (%s/%s) in %ss on %s",
                            unesc(a[0]), a[4], a[2], a[3], a[5], a[6]))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            return List.of();
        }
    }

    private String esc(String s) { return s.replace(",", "\\,"); }
    private String unesc(String s) { return s.replace("\\,", ","); }
}
