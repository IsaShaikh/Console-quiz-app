package com.quiz.model;

import java.util.*;

//===============================================================================================
// com/quiz/model/Question.java — Represents a single quiz question, its type, options, answer, and synonyms.
//===============================================================================================

public class Question {
    private final String id;
    private final QuizTopic topic;
    private final QuestionType type;
    private final String text;
    private final List<String> options;           // for MCQs, can be empty for TEXT
    private final String answer;                  // canonical answer (for MCQ: full option text)
    private final Set<String> acceptedSynonyms;   // for TEXT: extra accepted answers

    private Question(Builder b) {
        this.id = b.id;
        this.topic = b.topic;
        this.type = b.type;
        this.text = b.text;
        this.options = Collections.unmodifiableList(new ArrayList<>(b.options));
        this.answer = b.answer;
        this.acceptedSynonyms = Collections.unmodifiableSet(new HashSet<>(b.acceptedSynonyms));
    }

    public String getId() { return id; }
    public QuizTopic getTopic() { return topic; }
    public QuestionType getType() { return type; }
    public String getText() { return text; }
    public List<String> getOptions() { return options; }
    public String getAnswer() { return answer; }
    public Set<String> getAcceptedSynonyms() { return acceptedSynonyms; }

    public static class Builder {
        private String id;
        private QuizTopic topic;
        private QuestionType type;
        private String text;
        private List<String> options = new ArrayList<>();
        private String answer;
        private Set<String> acceptedSynonyms = new HashSet<>();

        public Builder id(String id) { this.id = id; return this; }
        public Builder topic(QuizTopic topic) { this.topic = topic; return this; }
        public Builder type(QuestionType type) { this.type = type; return this; }
        public Builder text(String text) { this.text = text; return this; }
        public Builder options(List<String> options) { this.options = options; return this; }
        public Builder answer(String answer) { this.answer = answer; return this; }
        public Builder synonyms(String... syns) { this.acceptedSynonyms.addAll(Arrays.asList(syns)); return this; }

        public Question build() {
            Objects.requireNonNull(id); Objects.requireNonNull(topic);
            Objects.requireNonNull(type); Objects.requireNonNull(text);
            Objects.requireNonNull(answer);
            if (type == QuestionType.MCQ && (options == null || options.isEmpty()))
                throw new IllegalStateException("MCQ must have options");
            return new Question(this);
        }
    }
}
