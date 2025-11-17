package models;
import java.util.ArrayList;

public class Course {
    private int courseId;
    private String courseName;
    private String description;
    private Instructor instructor;
    private ArrayList<Student> enrolledStudents = new ArrayList<>();

    public Course(int id, String name, String desc, Instructor instructor) {
        this.courseId = id;
        this.courseName = name;
        this.description = desc;
        this.instructor = instructor;
    }

    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) enrolledStudents.add(student);
    }

    @Override
    public String toString() {
        return courseId + ": " + courseName + " by " + instructor.getUsername();
    }

    // Getters
    public int getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getDescription() { return description; }
    public Instructor getInstructor() { return instructor; }
    public ArrayList<Student> getEnrolledStudents() { return enrolledStudents; }
}
