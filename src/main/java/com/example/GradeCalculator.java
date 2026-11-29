package com.example;

import java.util.List;

public class GradeCalculator {

    public double average(List<Integer> scores) {
        if (scores == null || scores.isEmpty()) {
            throw new IllegalArgumentException("Scores must not be empty");
        }
        int total = 0;
        for (int score : scores) {
            validate(score);
            total += score;
        }
        return (double) total / scores.size();
    }

    public String letterGrade(double average) {
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        }
        return "F";
    }

    public boolean hasPassed(List<Integer> scores) {
        return !"F".equals(letterGrade(average(scores)));
    }

    private void validate(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score out of range: " + score);
        }
    }
}