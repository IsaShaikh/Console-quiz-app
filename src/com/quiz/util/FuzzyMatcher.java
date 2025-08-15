package com.quiz.util;

import java.text.Normalizer;

//===============================================================================================
// com/quiz/util/FuzzyMatcher.java — For string matching to accept close/typoed answers.
//===============================================================================================

public final class FuzzyMatcher {
    private FuzzyMatcher() {}

    public static boolean closeMatch(String expected, String given, double threshold) {
        if (expected == null || given == null) return false;
        String a = norm(expected);
        String b = norm(given);
        if (a.equals(b)) return true;

        int dist = levenshtein(a, b);
        int max = Math.max(a.length(), b.length());
        double sim = (max == 0) ? 1.0 : 1.0 - (dist / (double) max);
        return sim >= threshold;
    }

    public static String norm(String s) {
        s = Normalizer.normalize(s, Normalizer.Form.NFKC)
                .toLowerCase()
                .replaceAll("[^a-z0-9.+# ]", " ")
                .replaceAll("\\s+", " ")
                .trim();
        return s;
    }


    private static int levenshtein(String a, String b) {
        int[] prev = new int[b.length() + 1];
        int[] cur = new int[b.length() + 1];
        for (int j = 0; j <= b.length(); j++) prev[j] = j;

        for (int i = 1; i <= a.length(); i++) {
            cur[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int cost = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;
                cur[j] = Math.min(Math.min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost);
            }
            int[] tmp = prev; prev = cur; cur = tmp;
        }
        return prev[b.length()];
    }
}
