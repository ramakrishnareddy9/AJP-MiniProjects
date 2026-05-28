package com.studentprogresstracker.service;

import com.studentprogresstracker.model.Student;
import com.studentprogresstracker.repository.InMemoryStudentRepository;
import com.studentprogresstracker.repository.StudentRepository;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class StudentServiceTest {

    private StudentService service;

    @Before
    public void setUp() {
        StudentRepository repo = new InMemoryStudentRepository();
        service = new StudentServiceImpl(repo);
    }

    @Test
    public void testRegisterStudentSuccess() {
        Student s = service.registerStudent("Bob");
        assertNotNull(s);
        assertEquals("Bob", s.getName());
    }

    @Test(expected = IllegalStateException.class)
    public void testRegisterDuplicateStudentThrows() {
        service.registerStudent("Charlie");
        service.registerStudent("Charlie");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRegisterBlankNameThrows() {
        service.registerStudent("  ");
    }

    @Test
    public void testAddScoreToExistingStudent() {
        service.registerStudent("Diana");
        service.addScore("Diana", 88.5);
        assertEquals(88.5, service.getAverageScore("Diana"), 0.001);
    }

    @Test(expected = IllegalStateException.class)
    public void testAddScoreToNonExistentStudentThrows() {
        service.addScore("Ghost", 50.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddInvalidScoreThrows() {
        service.registerStudent("Eve");
        service.addScore("Eve", 110.0);
    }

    @Test
    public void testAverageOfMultipleScores() {
        service.registerStudent("Frank");
        service.addScore("Frank", 70.0);
        service.addScore("Frank", 80.0);
        service.addScore("Frank", 90.0);
        assertEquals(80.0, service.getAverageScore("Frank"), 0.001);
    }

    @Test
    public void testFindExistingStudent() {
        service.registerStudent("Grace");
        Optional<Student> found = service.findStudent("Grace");
        assertTrue(found.isPresent());
        assertEquals("Grace", found.get().getName());
    }

    @Test
    public void testFindNonExistentStudentReturnsEmpty() {
        Optional<Student> found = service.findStudent("NoOne");
        assertFalse(found.isPresent());
    }

    @Test
    public void testGetAllStudentsSortedByPerformanceDescending() {
        service.registerStudent("Heidi");
        service.registerStudent("Ivan");
        service.registerStudent("Judy");

        service.addScore("Heidi", 95.0);
        service.addScore("Ivan", 60.0);
        service.addScore("Judy", 78.0);

        List<Student> sorted = service.getAllStudentsSortedByPerformance();

        assertEquals("Heidi", sorted.get(0).getName());
        assertEquals("Judy", sorted.get(1).getName());
        assertEquals("Ivan", sorted.get(2).getName());
    }

    @Test
    public void testGetAllStudentsEmptyList() {
        List<Student> sorted = service.getAllStudentsSortedByPerformance();
        assertTrue(sorted.isEmpty());
    }

    @Test
    public void testTotalStudentsCount() {
        assertEquals(0, service.getTotalStudents());
        service.registerStudent("Karl");
        service.registerStudent("Liam");
        assertEquals(2, service.getTotalStudents());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullRepositoryThrows() {
        new StudentServiceImpl(null);
    }
}
