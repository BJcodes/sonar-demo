package com.example;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GradeCalculatorTest {

    private final GradeCalculator grades = new GradeCalculator();

    @Test
    void calculatesAverage() {
        assertEquals(85.0, grades.average(List.of(80, 90)));
    }

    @Test
    void emptyListThrowsException() {
        List<Integer> empty = Collections.emptyList();
        assertThrows(IllegalArgumentException.class, () -> grades.average(empty));
    }

    @Test
    void nullListThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> grades.average(null));
    }

    @Test
    void scoreOutOfRangeThrowsException() {
        List<Integer> invalid = List.of(50, 120);
        assertThrows(IllegalArgumentException.class, () -> grades.average(invalid));
    }

    @Test
    void negativeScoreThrowsException() {
        List<Integer> invalid = List.of(-5);
        assertThrows(IllegalArgumentException.class, () -> grades.average(invalid));
    }

    @Test
    void returnsCorrectLetterForEachRange() {
        assertEquals("A", grades.letterGrade(95));
        assertEquals("B", grades.letterGrade(85));
        assertEquals("C", grades.letterGrade(75));
        assertEquals("D", grades.letterGrade(65));
        assertEquals("F", grades.letterGrade(40));
    }

    @Test
    void passesWithGoodScores() {
        assertTrue(grades.hasPassed(List.of(70, 80)));
    }

    @Test
    void failsWithLowScores() {
        assertFalse(grades.hasPassed(List.of(30, 40)));
    }
}