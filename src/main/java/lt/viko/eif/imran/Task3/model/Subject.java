package lt.viko.eif.imran.Task3.model;

/**
 * Subject represents a course or class that a Student can take.
 * It contains standard details like the name and credits.
 */
public class Subject {

    private String name;
    private int credits;

    /**
     * Default constructor required for JSON serialization/deserialization.
     */
    public Subject() {
    }

    /**
     * Parameterized constructor to create a Subject.
     * 
     * @param name    the name of the subject
     * @param credits the number of credits for the subject
     */
    public Subject(String name, int credits) {
        this.name = name;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}
