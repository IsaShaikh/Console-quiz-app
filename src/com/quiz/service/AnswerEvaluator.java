package com.quiz.service;

import com.quiz.model.Question;
import com.quiz.model.QuestionType;
import com.quiz.util.FuzzyMatcher;

//===============================================================================================
// com/quiz/service/AnswerEvaluator.java — Checks if a user answer is correct using exact and fuzzy matching.
//===============================================================================================

public class AnswerEvaluator {
    // tweak threshold if answer is : 0.82 ≈ forgiving but not too Unsimilar
    private static final double TEXT_SIMILARITY = 0.82;

    public boolean isCorrect(Question q, String userInputRaw) {
        if (userInputRaw == null) return false;
        String user = FuzzyMatcher.norm(userInputRaw);

        if (q.getType() == QuestionType.MCQ) {
            // accept A/B/C/D or 1/2/3/4 or option text
            String a = q.getAnswer();
            String normAns = FuzzyMatcher.norm(a);

            // if user typed 'a'..'d' or numbers
            if (user.matches("^[a-d]$")) {
                int idx = user.charAt(0) - 'a';
                if (idx >= 0 && idx < q.getOptions().size()) {
                    String chosen = q.getOptions().get(idx);
                    return FuzzyMatcher.norm(chosen).equals(normAns);
                }
            }
            if (user.matches("^[1-9]$")) {
                int idx = Integer.parseInt(user) - 1;
                if (idx >= 0 && idx < q.getOptions().size()) {
                    String chosen = q.getOptions().get(idx);
                    return FuzzyMatcher.norm(chosen).equals(normAns);
                }
            }
            // compare full text (close match allowed but mostly exact here)
            return FuzzyMatcher.norm(user).equals(normAns)
                    || FuzzyMatcher.closeMatch(a, userInputRaw, 0.93);
        } else {
            // TEXT: check canonical + synonyms + fuzzy
            if (FuzzyMatcher.closeMatch(q.getAnswer(), userInputRaw, TEXT_SIMILARITY))
                return true;
            for (String syn : q.getAcceptedSynonyms()) {
                if (FuzzyMatcher.closeMatch(syn, userInputRaw, TEXT_SIMILARITY)) return true;
            }
            return false;
        }
    }
}
