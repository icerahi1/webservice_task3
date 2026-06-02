package lt.viko.eif.imran.Task3.service;

import lt.viko.eif.imran.Task3.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the StudentService.
 * Tests ensure that our business logic works as expected.
 */
class StudentServiceTest {

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        // Initialize a new instance before each test to have a clean state
        studentService = new StudentServiceImpl();
    }

    @Test
    void testGetAllStudents() {
        List<Student> students = studentService.getAllStudents();
        assertNotNull(students);
        assertEquals(2, students.size(), "Should have 2 pre-populated students");
    }

    @Test
    void testGetStudentByIdFound() {
        Student student = studentService.getStudentById(1);
        assertNotNull(student);
        assertEquals("Alice", student.getName());
    }

    @Test
    void testGetStudentByIdNotFound() {
        Student student = studentService.getStudentById(99);
        assertNull(student);
    }

    @Test
    void testAddStudent() {
        Student newStudent = new Student(3, "Charlie", 3.0f, true, 'B');
        studentService.addStudent(newStudent);

        List<Student> students = studentService.getAllStudents();
        assertEquals(3, students.size());
        assertEquals("Charlie", studentService.getStudentById(3).getName());
    }

    @Test
    void testDeleteStudentSuccess() {
        boolean deleted = studentService.deleteStudent(1);
        assertTrue(deleted);
        assertNull(studentService.getStudentById(1));
    }

    @Test
    void testDeleteStudentFailure() {
        boolean deleted = studentService.deleteStudent(99);
        assertFalse(deleted);
    }
}
