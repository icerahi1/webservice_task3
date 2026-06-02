package lt.viko.eif.imran.Task3.service;

import lt.viko.eif.imran.Task3.model.Student;
import lt.viko.eif.imran.Task3.model.Subject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the StudentService.
 * The @Service annotation tells Spring Boot to treat this as a service class (business logic).
 */
@Service
public class StudentServiceImpl implements StudentService {

    // Simulating a database with an in-memory list
    private final List<Student> students = new ArrayList<>();

    public StudentServiceImpl() {
        // Pre-populate with some data for testing
        Student s1 = new Student(1, "Alice", 3.8f, true, 'A');
        s1.getSubjects().add(new Subject("Mathematics", 4));
        s1.getSubjects().add(new Subject("Physics", 3));
        
        Student s2 = new Student(2, "Bob", 2.5f, false, 'C');
        s2.getSubjects().add(new Subject("History", 3));

        students.add(s1);
        students.add(s2);
    }

    @Override
    public List<Student> getAllStudents() {
        return students;
    }

    @Override
    public Student getStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addStudent(Student student) {
        students.add(student);
    }

    @Override
    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}
