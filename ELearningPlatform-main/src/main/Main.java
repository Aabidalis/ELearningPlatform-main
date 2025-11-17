package main;

import services.ELearningSystem;
import models.Student;
import models.Instructor;
import models.Course;

import java.util.Scanner;

public class Main {
    private static ELearningSystem system = new ELearningSystem();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Sample data for testing (optional)
        initializeSampleData();

        while (true) {
            System.out.println("\n======= E-LEARNING PLATFORM =======");
            System.out.println("1. Student Login");
            System.out.println("2. Instructor Login");
            System.out.println("3. Register as Student");
            System.out.println("4. Register as Instructor");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    studentLogin();
                    break;
                case 2:
                    instructorLogin();
                    break;
                case 3:
                    registerStudent();
                    break;
                case 4:
                    registerInstructor();
                    break;
                case 5:
                    System.out.println("Thank you for using E-Learning Platform!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void studentLogin() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Student student = system.studentLogin(username, password);
        if (student != null) {
            System.out.println("Login successful! Welcome " + student.getUsername());
            studentMenu(student);
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private static void studentMenu(Student student) {
        while (true) {
            System.out.println("\n=== STUDENT MENU ===");
            System.out.println("1. View All Courses");
            System.out.println("2. Enroll in Course");
            System.out.println("3. View My Enrolled Courses");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    system.displayAllCourses();
                    break;
                case 2:
                    enrollInCourse(student);
                    break;
                case 3:
                    student.viewEnrolledCourses();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void enrollInCourse(Student student) {
        system.displayAllCourses();
        System.out.print("Enter Course ID to enroll: ");
        int courseId = getIntInput();

        Course course = system.findCourse(courseId);
        if (course != null) {
            student.enrollCourse(course);
            course.addStudent(student);
        } else {
            System.out.println("Course not found!");
        }
    }

    private static void instructorLogin() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Instructor instructor = system.instructorLogin(username, password);
        if (instructor != null) {
            System.out.println("Login successful! Welcome " + instructor.getUsername());
            instructorMenu(instructor);
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private static void instructorMenu(Instructor instructor) {
        while (true) {
            System.out.println("\n=== INSTRUCTOR MENU ===");
            System.out.println("1. Create New Course");
            System.out.println("2. View My Courses");
            System.out.println("3. View All Courses");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    createCourse(instructor);
                    break;
                case 2:
                    instructor.viewCoursesTeaching();
                    break;
                case 3:
                    system.displayAllCourses();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void createCourse(Instructor instructor) {
        System.out.print("Enter Course ID: ");
        int courseId = getIntInput();
        System.out.print("Enter Course Name: ");
        String courseName = scanner.nextLine();
        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        Course newCourse = instructor.createCourse(courseId, courseName, description);
        system.addCourse(newCourse);
        System.out.println("Course added successfully!");
    }

    private static void registerStudent() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        system.registerStudent(username, password, email);
    }

    private static void registerInstructor() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        system.registerInstructor(username, password, email);
    }

    private static void initializeSampleData() {
        system.registerInstructor("prof_suresh", "pass123", "sharma@college.edu");
        Instructor prof = system.instructorLogin("prof_suresh", "pass123");
        Course c1 = prof.createCourse(101, "Java Programming", "Learn Java basics and OOP");
        Course c2 = prof.createCourse(102, "Data Structures", "Learn DS concepts");
        system.addCourse(c1);
        system.addCourse(c2);

        system.registerStudent("mayank", "pass123", "mayank@student.edu");
    }

    // Helper for safe int input
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Enter a valid number!");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }
}
