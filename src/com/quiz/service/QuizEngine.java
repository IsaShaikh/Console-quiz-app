package com.quiz.service;

import com.quiz.model.*;
import com.quiz.repo.QuestionBank;
import com.quiz.ui.ConsoleUI;
import com.quiz.ConsoleColors;

import java.time.Duration;
import java.time.Instant;
import java.util.*;

//===============================================================================================
// com/quiz/service/QuizEngine.java — Core logic to run the quiz, ask questions, track score, and show results.
//===============================================================================================

public class QuizEngine {
    private final Scanner scanner = new Scanner(System.in);
    private final QuestionBank bank = new QuestionBank();
    private final AnswerEvaluator evaluator = new AnswerEvaluator();
    private final Random rnd = new Random();

    public QuizResult run(String playerName, QuizTopic topic, int numQuestions, Mode mode) {
        // Load all questions for the topic
        List<Question> pool = new ArrayList<>(bank.loadByTopic(topic));

    // Filter based on mode
            if (mode == Mode.MCQ) {
                pool.removeIf(q -> q.getType() != QuestionType.MCQ);
            } else if (mode == Mode.TEXT) {
                pool.removeIf(q -> q.getType() != QuestionType.TEXT);
            }
    // Mixed = no filter

    // Shuffle
            Collections.shuffle(pool, rnd);

    // If user picked limited number
            if (numQuestions > 0 && numQuestions < pool.size()) {
                pool = new ArrayList<>(pool.subList(0, numQuestions));
            }


        ConsoleUI.title(topic + " Quiz");
        ConsoleUI.info("Mode: " + mode);
        ConsoleUI.hr();

        int correct = 0;
        Instant start = Instant.now();

        for (int i = 0; i < pool.size(); i++) {
            Question q = pool.get(i);
            QuestionType type = (mode == Mode.MIXED) ? q.getType() :
                    (mode == Mode.MCQ ? QuestionType.MCQ : QuestionType.TEXT);

            System.out.println(ConsoleColors.BLUE_BOLD_BRIGHT + "Q" + (i+1) + ". " + q.getText() + ConsoleColors.RESET);

            String userAns;
            if (type == QuestionType.MCQ && !q.getOptions().isEmpty()) {
                for (int k = 0; k < q.getOptions().size(); k++) {
                    char label = (char)('A' + k);
                    System.out.println("  " + ConsoleColors.YELLOW_BOLD + label + ")" + ConsoleColors.RESET + " " + q.getOptions().get(k));
                }
                System.out.print(ConsoleColors.CYAN_BRIGHT + "Your answer (A/B/C/D or 1-4 or text): " + ConsoleColors.RESET);
                userAns = scanner.nextLine();
            } else {
                System.out.print(ConsoleColors.CYAN_BRIGHT + "Your answer: " + ConsoleColors.RESET);
                userAns = scanner.nextLine();
            }

            boolean ok = evaluator.isCorrect(q, userAns);
            if (ok) {
                correct++;
                ConsoleUI.success("✓ Correct");
            } else {
                ConsoleUI.error("✗ Incorrect");
                ConsoleUI.info("   Correct: " + ConsoleColors.GREEN_BRIGHT + q.getAnswer() + ConsoleColors.RESET);
            }
            ConsoleUI.hr();
        }

        long secs = Duration.between(start, Instant.now()).toSeconds();
        QuizResult r = new QuizResult(playerName, topic, correct, pool.size(), secs);

        ConsoleUI.title("Result");
        ConsoleUI.info("Player : " + playerName);
        ConsoleUI.info("Topic  : " + topic);
        ConsoleUI.info("Score  : " + r.correct + "/" + r.total + " (" + r.scorePercent() + "%)");
        ConsoleUI.info("Time   : " + r.totalTimeSeconds + "s");

        return r;
    }

    public enum Mode { MCQ, TEXT, MIXED }
}
