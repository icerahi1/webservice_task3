package lt.viko.eif.imran.Task3.service;

import lt.viko.eif.imran.Task3.model.Student;
import java.util.List;

/**
 * Service interface for Student operations.
 * Demonstrates the S.O.L.I.D Dependency Inversion Principle.
 * High-level modules should not depend on low-level modules; both should depend on abstractions.
 */
public interface StudentService {

    /**
     * Retrieves all students.
     * @return a list of students
     */
    List<Student> getAllStudents();

    /**
     * Retrieves a specific student by ID.
     * @param id the ID of the student
     * @return the Student object, or null if not found
     */
    Student getStudentById(int id);

    /**
     * Adds a new student to the system.
     * @param student the student to add
     */
    void addStudent(Student student);

    /**
     * Deletes a student by ID.
     * @param id the ID of the student to delete
     * @return true if successful, false otherwise
     */
    boolean deleteStudent(int id);
}
