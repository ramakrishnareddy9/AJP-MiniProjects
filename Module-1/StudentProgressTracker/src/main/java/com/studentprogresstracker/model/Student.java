package com.studentprogresstracker.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {

    private final String name;
    private final List<Double> scores;

    public Student(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be null or blank.");
        }
        this.name = name.trim();
        this.scores = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Double> getScores() {
        return Collections.unmodifiableList(scores);
    }

    public void addScore(double score) {
        if (score < 0.0 || score > 100.0) {
            throw new IllegalArgumentException(
                    "Score must be between 0 and 100. Got: " + score);
        }
        scores.add(score);
    }

    public double getAverageScore() {
        if (scores.isEmpty())
            return 0.0;
        return scores.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    public double getMaxScore() {
        return scores.stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(0.0);
    }

    public double getMinScore() {
        return scores.stream()
                .mapToDouble(Double::doubleValue)
                .min()
                .orElse(0.0);
    }

    public String getGrade() {
        double avg = getAverageScore();
        if (avg >= 90)
            return "A";
        if (avg >= 80)
            return "B";
        if (avg >= 70)
            return "C";
        if (avg >= 60)
            return "D";
        return "F";
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', scores=%s, avg=%.2f, grade=%s}",
                name, scores, getAverageScore(), getGrade());
    }
}
