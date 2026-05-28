package com.studentprogresstracker.model;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class StudentTest {

    private Student student;

    @Before
    public void setUp() {
        student = new Student("Alice");
    }

    @Test
    public void testStudentNameIsStoredCorrectly() {
        assertEquals("Alice", student.getName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBlankNameThrowsException() {
        new Student("   ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullNameThrowsException() {
        new Student(null);
    }

    @Test
    public void testAddScoreAndRetrieve() {
        student.addScore(85.0);
        assertEquals(1, student.getScores().size());
        assertEquals(85.0, student.getScores().get(0), 0.001);
    }

    @Test
    public void testAverageScoreIsCorrect() {
        student.addScore(80.0);
        student.addScore(90.0);
        assertEquals(85.0, student.getAverageScore(), 0.001);
    }

    @Test
    public void testAverageScoreWithNoScoresIsZero() {
        assertEquals(0.0, student.getAverageScore(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScoreAbove100Throws() {
        student.addScore(101.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeScoreThrows() {
        student.addScore(-1.0);
    }

    @Test
    public void testScoreBoundariesAreValid() {
        student.addScore(0.0);
        student.addScore(100.0);
        assertEquals(2, student.getScores().size());
    }

    @Test
    public void testMaxScore() {
        student.addScore(60.0);
        student.addScore(90.0);
        student.addScore(75.0);
        assertEquals(90.0, student.getMaxScore(), 0.001);
    }

    @Test
    public void testMinScore() {
        student.addScore(60.0);
        student.addScore(90.0);
        student.addScore(75.0);
        assertEquals(60.0, student.getMinScore(), 0.001);
    }

    @Test
    public void testGradeA() {
        student.addScore(95.0);
        assertEquals("A", student.getGrade());
    }

    @Test
    public void testGradeB() {
        student.addScore(85.0);
        assertEquals("B", student.getGrade());
    }

    @Test
    public void testGradeC() {
        student.addScore(75.0);
        assertEquals("C", student.getGrade());
    }

    @Test
    public void testGradeD() {
        student.addScore(65.0);
        assertEquals("D", student.getGrade());
    }

    @Test
    public void testGradeF() {
        student.addScore(45.0);
        assertEquals("F", student.getGrade());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testScoreListIsUnmodifiable() {
        student.addScore(70.0);
        student.getScores().add(99.0);
    }
}
