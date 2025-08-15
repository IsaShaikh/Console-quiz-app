package com.quiz.repo;

import com.quiz.model.*;

import java.util.*;

public class QuestionBank {

    public List<Question> loadByTopic(QuizTopic topic) {
        List<Question> all = new ArrayList<>();
        switch (topic) {
            case JAVA -> all.addAll(javaQs());
            case PYTHON -> all.addAll(pythonQs());
            case C -> all.addAll(cQs());
        }
        return all;
    }

    private List<Question> javaQs() {
        List<Question> q = new ArrayList<>();

        // MCQ
        q.add(new Question.Builder()
                .id("J1").topic(QuizTopic.JAVA).type(QuestionType.MCQ)
                .text("Which loop is best when the number of iterations is known?")
                .options(List.of("while loop", "do-while loop", "for loop", "enhanced for loop"))
                .answer("for loop")
                .build());
        q.add(new Question.Builder()
                .id("J2").topic(QuizTopic.JAVA).type(QuestionType.MCQ)
                .text("Which collection does not allow duplicate keys?")
                .options(List.of("ArrayList", "HashMap", "LinkedList", "Vector"))
                .answer("HashMap")
                .build());
        q.add(new Question.Builder()
                .id("J3").topic(QuizTopic.JAVA).type(QuestionType.MCQ)
                .text("Which keyword is used to inherit a class in Java?")
                .options(List.of("extends", "implements", "inherits", "super"))
                .answer("extends")
                .build());
        q.add(new Question.Builder()
                .id("J4").topic(QuizTopic.JAVA).type(QuestionType.MCQ)
                .text("Which package contains the Collections Framework?")
                .options(List.of("java.lang", "java.util", "java.io", "java.net"))
                .answer("java.util")
                .build());
        q.add(new Question.Builder()
                .id("J5").topic(QuizTopic.JAVA).type(QuestionType.MCQ)
                .text("Which method is the entry point of a Java application?")
                .options(List.of("main()", "start()", "run()", "execute()"))
                .answer("main()")
                .build());

        // Short Answer
        q.add(new Question.Builder()
                .id("J6").topic(QuizTopic.JAVA).type(QuestionType.TEXT)
                .text("Name the interface that represents a resizable array in Java Collections.")
                .answer("List")
                .synonyms("ArrayList interface", "java.util.List", "List interface")
                .build());
        q.add(new Question.Builder()
                .id("J7").topic(QuizTopic.JAVA).type(QuestionType.TEXT)
                .text("What is the enhanced for-loop commonly used for?")
                .answer("iterating over collections or arrays")
                .synonyms("for-each loop", "iterate collection", "iterate array")
                .build());
        q.add(new Question.Builder()
                .id("J8").topic(QuizTopic.JAVA).type(QuestionType.TEXT)
                .text("Which keyword is used to prevent a method from being overridden?")
                .answer("final")
                .build());
        q.add(new Question.Builder()
                .id("J9").topic(QuizTopic.JAVA).type(QuestionType.TEXT)
                .text("What is the parent class of all Java classes?")
                .answer("Object")
                .build());
        q.add(new Question.Builder()
                .id("J10").topic(QuizTopic.JAVA).type(QuestionType.TEXT)
                .text("Name the Java keyword used to create an object.")
                .answer("new")
                .build());

        return q;
    }

    private List<Question> pythonQs() {
        List<Question> q = new ArrayList<>();

        // MCQ
        q.add(new Question.Builder()
                .id("P1").topic(QuizTopic.PYTHON).type(QuestionType.MCQ)
                .text("What data type does range() return in Python 3?")
                .options(List.of("list", "tuple", "range", "generator"))
                .answer("range")
                .build());
        q.add(new Question.Builder()
                .id("P2").topic(QuizTopic.PYTHON).type(QuestionType.MCQ)
                .text("Which keyword is used to define a function in Python?")
                .options(List.of("function", "define", "def", "lambda"))
                .answer("def")
                .build());
        q.add(new Question.Builder()
                .id("P3").topic(QuizTopic.PYTHON).type(QuestionType.MCQ)
                .text("Which collection is unordered and mutable?")
                .options(List.of("list", "tuple", "set", "string"))
                .answer("set")
                .build());
        q.add(new Question.Builder()
                .id("P4").topic(QuizTopic.PYTHON).type(QuestionType.MCQ)
                .text("Which keyword is used for creating an anonymous function?")
                .options(List.of("lambda", "func", "anon", "def"))
                .answer("lambda")
                .build());
        q.add(new Question.Builder()
                .id("P5").topic(QuizTopic.PYTHON).type(QuestionType.MCQ)
                .text("Which built-in function returns the type of an object?")
                .options(List.of("type()", "class()", "typeof()", "getType()"))
                .answer("type()")
                .build());

        // Short Answer
        q.add(new Question.Builder()
                .id("P6").topic(QuizTopic.PYTHON).type(QuestionType.TEXT)
                .text("Name the keyword used to define a function in Python.")
                .answer("def")
                .synonyms("define", "def keyword")
                .build());
        q.add(new Question.Builder()
                .id("P7").topic(QuizTopic.PYTHON).type(QuestionType.TEXT)
                .text("What built-in function gives the number of elements in a collection?")
                .answer("len")
                .synonyms("length", "len()")
                .build());
        q.add(new Question.Builder()
                .id("P8").topic(QuizTopic.PYTHON).type(QuestionType.TEXT)
                .text("What symbol is used for list comprehension iteration?")
                .answer("for")
                .build());
        q.add(new Question.Builder()
                .id("P9").topic(QuizTopic.PYTHON).type(QuestionType.TEXT)
                .text("What is the file extension for Python modules?")
                .answer(".py")
                .build());
        q.add(new Question.Builder()
                .id("P10").topic(QuizTopic.PYTHON).type(QuestionType.TEXT)
                .text("Name the keyword used to import a module.")
                .answer("import")
                .build());

        return q;
    }

    private List<Question> cQs() {
        List<Question> q = new ArrayList<>();

        // MCQ
        q.add(new Question.Builder()
                .id("C1").topic(QuizTopic.C).type(QuestionType.MCQ)
                .text("Which header is required for printf and scanf?")
                .options(List.of("<stdio.h>", "<stdlib.h>", "<string.h>", "<ctype.h>"))
                .answer("<stdio.h>")
                .build());
        q.add(new Question.Builder()
                .id("C2").topic(QuizTopic.C).type(QuestionType.MCQ)
                .text("Which loop guarantees at least one execution?")
                .options(List.of("for", "while", "do-while", "none"))
                .answer("do-while")
                .build());
        q.add(new Question.Builder()
                .id("C3").topic(QuizTopic.C).type(QuestionType.MCQ)
                .text("Which operator is used for pointer dereferencing?")
                .options(List.of("*", "&", "->", "%"))
                .answer("*")
                .build());
        q.add(new Question.Builder()
                .id("C4").topic(QuizTopic.C).type(QuestionType.MCQ)
                .text("Which keyword is used to define a constant in C?")
                .options(List.of("#define", "const", "static", "immutable"))
                .answer("const")
                .build());
        q.add(new Question.Builder()
                .id("C5").topic(QuizTopic.C).type(QuestionType.MCQ)
                .text("Which format specifier is used for floating-point numbers?")
                .options(List.of("%f", "%d", "%c", "%lf"))
                .answer("%f")
                .build());

        // Short Answer
        q.add(new Question.Builder()
                .id("C6").topic(QuizTopic.C).type(QuestionType.TEXT)
                .text("What is the format specifier for an integer in C?")
                .answer("%d")
                .synonyms("d", "percent d")
                .build());
        q.add(new Question.Builder()
                .id("C7").topic(QuizTopic.C).type(QuestionType.TEXT)
                .text("Name the operator used to get the address of a variable.")
                .answer("&")
                .synonyms("ampersand", "address-of")
                .build());
        q.add(new Question.Builder()
                .id("C8").topic(QuizTopic.C).type(QuestionType.TEXT)
                .text("Which function is used to dynamically allocate memory?")
                .answer("malloc")
                .build());
        q.add(new Question.Builder()
                .id("C9").topic(QuizTopic.C).type(QuestionType.TEXT)
                .text("Name the keyword used to exit from a loop prematurely.")
                .answer("break")
                .build());
        q.add(new Question.Builder()
                .id("C10").topic(QuizTopic.C).type(QuestionType.TEXT)
                .text("Which function is used to close a file in C?")
                .answer("fclose")
                .build());

        return q;
    }
}
