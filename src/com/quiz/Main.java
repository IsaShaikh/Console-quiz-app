package com.quiz;

import com.quiz.model.QuizTopic;
import com.quiz.model.QuizResult;
import com.quiz.service.HighScoreService;
import com.quiz.service.QuizEngine;
import com.quiz.ui.ConsoleUI;

import java.util.*;

//===============================================================================================
// Main.java — Entry point to my quiz app; it handles menu, topic selection, and runs the quiz.
//===============================================================================================

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ConsoleUI.title("Online Quiz App (Console)");
        ConsoleUI.info("ANSI colors are enabled. If colors don't show, use IntelliJ Terminal or a modern console :)");
        ConsoleUI.hr();

        System.out.print(ConsoleColors.WHITE_BOLD + "Enter your name: " + ConsoleColors.RESET);
        String name = sc.nextLine().trim();
        if (name.isEmpty()) name = "Player";

        QuizTopic topic = askTopic();
        QuizEngine.Mode mode = askMode();
        int count = askCount();

        QuizEngine engine = new QuizEngine();
        QuizResult result = engine.run(name, topic, count, mode);

        // highscores
        HighScoreService hs = new HighScoreService();
        hs.save(result);

        ConsoleUI.title("Top Scores — " + topic);
        var top = hs.top(topic, 5);
        if (top.isEmpty()) ConsoleUI.warn("No scores yet.");
        else {
            int i = 1;
            for (String line : top) {
                System.out.println(ConsoleColors.YELLOW_BRIGHT + (i++) + ". " + ConsoleColors.RESET + line);
            }
        }
        ConsoleUI.hr();
        ConsoleUI.success("Thanks for playing!");
    }

    private static QuizEngine.Mode askMode() {
        ConsoleUI.info("Select Mode: 1) MCQ  2) Short Answer  3) Mixed");
        System.out.print(ConsoleColors.WHITE_BRIGHT + "Enter 1/2/3: " + ConsoleColors.RESET);
        String s = sc.nextLine();
        return switch (s.trim()) {
            case "1" -> QuizEngine.Mode.MCQ;
            case "2" -> QuizEngine.Mode.TEXT;
            default -> QuizEngine.Mode.MIXED;
        };
    }

    private static QuizTopic askTopic() {
        ConsoleUI.info("Topics: 1) Java  2) Python  3) C");
        System.out.print(ConsoleColors.WHITE_BRIGHT + "Enter 1/2/3: " + ConsoleColors.RESET);
        String s = sc.nextLine();
        return switch (s.trim()) {
            case "1" -> QuizTopic.JAVA;
            case "2" -> QuizTopic.PYTHON;
            case "3" -> QuizTopic.C;
            default -> {
                ConsoleUI.warn("Invalid choice, defaulting to Java");
                yield QuizTopic.JAVA;
            }
        };
    }

    private static int askCount() {
        System.out.print(ConsoleColors.WHITE_BRIGHT + "How many questions? (0 = all): " + ConsoleColors.RESET);
        try {
            int n = Integer.parseInt(sc.nextLine().trim());
            return Math.max(0, n);
        } catch (Exception e) {
            return 0;
        }
    }
}
