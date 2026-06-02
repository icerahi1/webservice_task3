package lt.viko.eif.imran.Task3.model;

import java.util.List;
import java.util.ArrayList;

/**
 * Student represents the main entity in our system.
 * It contains various data types to demonstrate data modeling in Java,
 * and a list of dependent Subject objects.
 */
public class Student {

    private int id;                 // integer type
    private String name;            // String type
    private float gpa;              // float type
    private boolean isActive;       // boolean type
    private char grade;             // char type
    private List<Subject> subjects; // List type holding dependent objects

    /**
     * Default constructor required for JSON serialization/deserialization.
     */
    public Student() {
        this.subjects = new ArrayList<>();
    }

    /**
     * Parameterized constructor to create a Student.
     * 
     * @param id       student ID
     * @param name     student name
     * @param gpa      student GPA
     * @param isActive whether the student is active
     * @param grade    student's overall grade
     */
    public Student(int id, String name, float gpa, boolean isActive, char grade) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.isActive = isActive;
        this.grade = grade;
        this.subjects = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getGpa() {
        return gpa;
    }

    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public char getGrade() {
        return grade;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }
}
