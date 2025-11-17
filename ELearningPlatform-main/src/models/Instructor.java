package models;
import java.util.ArrayList;

public class Instructor extends User {
    private ArrayList<Course> coursesTeaching = new ArrayList<>();

    public Instructor(int userId, String username, String password, String email) {
        super(userId, username, password, email, "INSTRUCTOR");
    }

    public Course createCourse(int courseId, String name, String desc) {
        Course newCourse = new Course(courseId, name, desc, this);
        coursesTeaching.add(newCourse);
        return newCourse;
    }

    public void viewCoursesTeaching() {
        System.out.println("Your Courses:");
        for (Course c : coursesTeaching) System.out.println(c);
    }

    public ArrayList<Course> getCoursesTeaching() { return coursesTeaching; }
}
