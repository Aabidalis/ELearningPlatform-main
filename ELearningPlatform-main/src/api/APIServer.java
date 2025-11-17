package api;

import com.sun.net.httpserver.*;
import services.ELearningSystem;
import models.*;
import org.json.*;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class APIServer {
    private static ELearningSystem system = new ELearningSystem();
    private static Map<String, Object> sessions = new HashMap<>();
    private static int PORT = 8080;

    public static void main(String[] args) throws IOException {
        // Initialize sample data
        initializeSampleData();

        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // API endpoints
        server.createContext("/api/register", new RegisterHandler());
        server.createContext("/api/login", new LoginHandler());
        server.createContext("/api/courses", new CoursesHandler());
        server.createContext("/api/enroll", new EnrollHandler());
        server.createContext("/api/create-course", new CreateCourseHandler());
        server.createContext("/api/my-courses", new MyCoursesHandler());
        server.createContext("/api/logout", new LogoutHandler());
        
        // Static file serving
        server.createContext("/", new StaticFileHandler());
        
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:" + PORT);
    }

    // CORS headers helper
    private static void setCORSHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }

    // Register Handler
    static class RegisterHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            setCORSHeaders(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            JSONObject json = new JSONObject(body);
            
            String username = json.getString("username");
            String password = json.getString("password");
            String email = json.getString("email");
            String userType = json.getString("userType");

            try {
                if ("student".equals(userType)) {
                    system.registerStudent(username, password, email);
                } else if ("instructor".equals(userType)) {
                    system.registerInstructor(username, password, email);
                }
                sendResponse(exchange, 200, "{\"success\":true,\"message\":\"Registration successful\"}");
            } catch (Exception e) {
                sendResponse(exchange, 400, "{\"success\":false,\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Login Handler
    static class LoginHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            setCORSHeaders(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            JSONObject json = new JSONObject(body);
            
            String username = json.getString("username");
            String password = json.getString("password");
            String userType = json.getString("userType");

            Object user = null;
            if ("student".equals(userType)) {
                user = system.studentLogin(username, password);
            } else if ("instructor".equals(userType)) {
                user = system.instructorLogin(username, password);
            }

            if (user != null) {
                String sessionId = UUID.randomUUID().toString();
                sessions.put(sessionId, user);
                
                JSONObject response = new JSONObject();
                response.put("success", true);
                response.put("sessionId", sessionId);
                response.put("username", username);
                response.put("userType", userType);
                
                sendResponse(exchange, 200, response.toString());
            } else {
                sendResponse(exchange, 401, "{\"success\":false,\"error\":\"Invalid credentials\"}");
            }
        }
    }

    // Courses Handler
    static class CoursesHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            setCORSHeaders(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            JSONArray coursesArray = new JSONArray();
            for (Course course : system.getAllCourses()) {
                JSONObject courseObj = new JSONObject();
                courseObj.put("courseId", course.getCourseId());
                courseObj.put("courseName", course.getCourseName());
                courseObj.put("description", course.getDescription());
                courseObj.put("instructor", course.getInstructor().getUsername());
                courseObj.put("enrolledCount", course.getEnrolledStudents().size());
                coursesArray.put(courseObj);
            }
            
            sendResponse(exchange, 200, coursesArray.toString());
        }
    }

    // Enroll Handler
    static class EnrollHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            setCORSHeaders(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            JSONObject json = new JSONObject(body);
            
            String sessionId = json.getString("sessionId");
            int courseId = json.getInt("courseId");

            Object user = sessions.get(sessionId);
            if (user instanceof Student) {
                Student student = (Student) user;
                Course course = system.findCourse(courseId);
                if (course != null) {
                    student.enrollCourse(course);
                    course.addStudent(student);
                    sendResponse(exchange, 200, "{\"success\":true,\"message\":\"Enrolled successfully\"}");
                } else {
                    sendResponse(exchange, 404, "{\"success\":false,\"error\":\"Course not found\"}");
                }
            } else {
                sendResponse(exchange, 401, "{\"success\":false,\"error\":\"Not authorized\"}");
            }
        }
    }

    // Create Course Handler
    static class CreateCourseHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            setCORSHeaders(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            JSONObject json = new JSONObject(body);
            
            String sessionId = json.getString("sessionId");
            int courseId = json.getInt("courseId");
            String courseName = json.getString("courseName");
            String description = json.getString("description");

            Object user = sessions.get(sessionId);
            if (user instanceof Instructor) {
                Instructor instructor = (Instructor) user;
                Course course = instructor.createCourse(courseId, courseName, description);
                system.addCourse(course);
                sendResponse(exchange, 200, "{\"success\":true,\"message\":\"Course created successfully\"}");
            } else {
                sendResponse(exchange, 401, "{\"success\":false,\"error\":\"Not authorized\"}");
            }
        }
    }

    // My Courses Handler
    static class MyCoursesHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            setCORSHeaders(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            String sessionId = null;
            if (query != null) {
                for (String param : query.split("&")) {
                    String[] pair = param.split("=");
                    if ("sessionId".equals(pair[0])) {
                        sessionId = pair[1];
                    }
                }
            }

            Object user = sessions.get(sessionId);
            JSONArray coursesArray = new JSONArray();
            
            if (user instanceof Student) {
                Student student = (Student) user;
                for (Course course : student.getEnrolledCourses()) {
                    JSONObject courseObj = new JSONObject();
                    courseObj.put("courseId", course.getCourseId());
                    courseObj.put("courseName", course.getCourseName());
                    courseObj.put("description", course.getDescription());
                    courseObj.put("instructor", course.getInstructor().getUsername());
                    coursesArray.put(courseObj);
                }
            } else if (user instanceof Instructor) {
                Instructor instructor = (Instructor) user;
                for (Course course : instructor.getCoursesTeaching()) {
                    JSONObject courseObj = new JSONObject();
                    courseObj.put("courseId", course.getCourseId());
                    courseObj.put("courseName", course.getCourseName());
                    courseObj.put("description", course.getDescription());
                    courseObj.put("enrolledCount", course.getEnrolledStudents().size());
                    coursesArray.put(courseObj);
                }
            }
            
            sendResponse(exchange, 200, coursesArray.toString());
        }
    }

    // Logout Handler
    static class LogoutHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            setCORSHeaders(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            JSONObject json = new JSONObject(body);
            String sessionId = json.getString("sessionId");
            
            sessions.remove(sessionId);
            sendResponse(exchange, 200, "{\"success\":true}");
        }
    }

    // Static File Handler
    static class StaticFileHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("/".equals(path)) path = "/index.html";
            
            File file = new File("frontend" + path);
            if (file.exists() && !file.isDirectory()) {
                String contentType = getContentType(path);
                exchange.getResponseHeaders().set("Content-Type", contentType);
                byte[] bytes = Files.readAllBytes(file.toPath());
                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            } else {
                String response = "404 Not Found";
                exchange.sendResponseHeaders(404, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        }
        
        private String getContentType(String path) {
            if (path.endsWith(".html")) return "text/html";
            if (path.endsWith(".css")) return "text/css";
            if (path.endsWith(".js")) return "application/javascript";
            if (path.endsWith(".json")) return "application/json";
            if (path.endsWith(".png")) return "image/png";
            if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
            return "text/plain";
        }
    }

    private static void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private static void initializeSampleData() {
        system.registerInstructor("prof_suresh", "pass123", "sharma@college.edu");
        Instructor prof = system.instructorLogin("prof_suresh", "pass123");
        Course c1 = prof.createCourse(101, "Java Programming", "Master Java fundamentals, OOP concepts, and build real-world applications");
        Course c2 = prof.createCourse(102, "Data Structures & Algorithms", "Learn essential data structures and algorithmic problem-solving");
        Course c3 = prof.createCourse(103, "Web Development", "Build modern websites with HTML, CSS, JavaScript, and frameworks");
        system.addCourse(c1);
        system.addCourse(c2);
        system.addCourse(c3);

        system.registerInstructor("dr_patel", "pass123", "patel@college.edu");
        Instructor prof2 = system.instructorLogin("dr_patel", "pass123");
        Course c4 = prof2.createCourse(104, "Database Management", "Master SQL, database design, and management systems");
        Course c5 = prof2.createCourse(105, "Machine Learning", "Introduction to ML algorithms, neural networks, and AI");
        system.addCourse(c4);
        system.addCourse(c5);

        system.registerStudent("mayank", "pass123", "mayank@student.edu");
        system.registerStudent("demo_student", "demo123", "student@demo.edu");
        system.registerStudent("tauseef", "pass123", "tauseef@student.edu");
    }
}

