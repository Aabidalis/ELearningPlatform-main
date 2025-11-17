package models;
import java.util.ArrayList;

public class Student extends User {
    private ArrayList<Course> enrolledCourses = new ArrayList<>();

    public Student(int userId, String username, String password, String email) {
        super(userId, username, password, email, "STUDENT");
    }

    public void enrollCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            System.out.println("Enrolled: " + course.getCourseName());
        }
    }

    public void viewEnrolledCourses() {
        System.out.println("Your Courses:");
        for (Course c : enrolledCourses) System.out.println(c);
    }

    public ArrayList<Course> getEnrolledCourses() { return enrolledCourses; }
}
