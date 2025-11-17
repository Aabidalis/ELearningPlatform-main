package services;

import models.Student;
import models.Instructor;
import models.Course;

import java.util.ArrayList;

public class ELearningSystem {
    private ArrayList<Student> students;
    private ArrayList<Instructor> instructors;
    private ArrayList<Course> allCourses;

    public ELearningSystem() {
        students = new ArrayList<>();
        instructors = new ArrayList<>();
        allCourses = new ArrayList<>();
    }

    // Register new student
    public void registerStudent(String username, String password, String email) {
        int newId = students.size() + 1;
        Student newStudent = new Student(newId, username, password, email);
        students.add(newStudent);
        System.out.println("Student registered successfully!");
    }

    // Register new instructor
    public void registerInstructor(String username, String password, String email) {
        int newId = instructors.size() + 1;
        Instructor newInstructor = new Instructor(newId, username, password, email);
        instructors.add(newInstructor);
        System.out.println("Instructor registered successfully!");
    }

    // Student login
    public Student studentLogin(String username, String password) {
        for (Student student : students) {
            if (student.login(username, password)) {
                return student;
            }
        }
        return null;
    }

    // Instructor login
    public Instructor instructorLogin(String username, String password) {
        for (Instructor instructor : instructors) {
            if (instructor.login(username, password)) {
                return instructor;
            }
        }
        return null;
    }

    // Add course to system
    public void addCourse(Course course) {
        allCourses.add(course);
    }

    // View all courses
    public void displayAllCourses() {
        if (allCourses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("\n=== Available Courses ===");
        for (Course course : allCourses) {
            System.out.println(course);
        }
    }

    // Find course by ID
    public Course findCourse(int courseId) {
        for (Course course : allCourses) {
            if (course.getCourseId() == courseId) {
                return course;
            }
        }
        return null;
    }

    public ArrayList<Course> getAllCourses() {
        return allCourses;
    }
}
