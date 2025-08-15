package com.quiz.ui;

import com.quiz.ConsoleColors;

//===============================================================================================
// com/quiz/ui/ConsoleUI.java — Helping methods to print  messages with styles (titles, info, success, errors) with colors.
//===============================================================================================
public class ConsoleUI {

    public static void title(String t) {
        System.out.println(ConsoleColors.CYAN_BOLD_BRIGHT + "\n=== " + t + " ===" + ConsoleColors.RESET);
    }

    public static void info(String m) {
        System.out.println(ConsoleColors.WHITE_BRIGHT + m + ConsoleColors.RESET);
    }

    public static void success(String m) {
        System.out.println(ConsoleColors.GREEN_BOLD_BRIGHT + m + ConsoleColors.RESET);
    }

    public static void warn(String m) {
        System.out.println(ConsoleColors.YELLOW_BOLD_BRIGHT + m + ConsoleColors.RESET);
    }

    public static void error(String m) {
        System.out.println(ConsoleColors.RED_BOLD_BRIGHT + m + ConsoleColors.RESET);
    }

    public static void hr() {
        System.out.println(ConsoleColors.PURPLE_BRIGHT + "-------------------------------------------" + ConsoleColors.RESET);
    }
}
