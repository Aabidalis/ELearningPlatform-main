# 🏛️ Architecture Documentation

## System Overview

EduLearn is a **full-stack web application** with a clear separation between frontend and backend, following modern web development practices.

```
┌─────────────────────────────────────────────────────┐
│                    Web Browser                      │
│              (HTML + CSS + JavaScript)              │
└────────────────────┬────────────────────────────────┘
                     │ HTTP/JSON
                     ▼
┌─────────────────────────────────────────────────────┐
│              Java HTTP Server (Port 8080)           │
│                  RESTful API Layer                  │
└────────────────────┬────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────┐
│              Business Logic Layer                   │
│              (ELearningSystem Service)              │
└────────────────────┬────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────┐
│                  Data Models                        │
│        (User, Student, Instructor, Course)          │
└─────────────────────────────────────────────────────┘
```

## Backend Architecture

### Layer Structure

#### 1. API Layer (`src/api/`)
**Purpose**: Handle HTTP requests and responses

**Components**:
- `APIServer.java` - Main server class
  - HTTP Server initialization
  - Route mapping
  - Request handlers
  - Session management
  - Static file serving

**Responsibilities**:
- ✅ Accept HTTP requests
- ✅ Parse JSON payloads
- ✅ Validate input
- ✅ Call business logic
- ✅ Format JSON responses
- ✅ Manage CORS headers
- ✅ Handle errors

**Key Classes**:
```java
APIServer
├── RegisterHandler
├── LoginHandler
├── CoursesHandler
├── EnrollHandler
├── CreateCourseHandler
├── MyCoursesHandler
├── LogoutHandler
└── StaticFileHandler
```

#### 2. Service Layer (`src/services/`)
**Purpose**: Implement business logic

**Components**:
- `ELearningSystem.java` - Core system service
  - User management
  - Course management
  - Authentication logic
  - Data operations

**Responsibilities**:
- ✅ User registration and login
- ✅ Course creation and retrieval
- ✅ Enrollment logic
- ✅ Data validation
- ✅ Business rules enforcement

#### 3. Model Layer (`src/models/`)
**Purpose**: Define data structures

**Components**:
- `User.java` - Base user class
- `Student.java` - Student specialization
- `Instructor.java` - Instructor specialization
- `Course.java` - Course entity

**Object Relationships**:
```
User (abstract base)
├── Student
│   └── enrolledCourses: List<Course>
└── Instructor
    └── coursesTeaching: List<Course>

Course
├── instructor: Instructor
└── enrolledStudents: List<Student>
```

### Design Patterns Used

#### 1. **MVC Pattern**
- **Model**: `models/` package
- **View**: Frontend (HTML/CSS/JS)
- **Controller**: API handlers in `APIServer`

#### 2. **Inheritance**
```java
User (base class)
├── Student extends User
└── Instructor extends User
```

#### 3. **Singleton Pattern**
- `ELearningSystem` instance in APIServer
- Session management Map

#### 4. **Handler Pattern**
- Each endpoint has dedicated handler class
- Implements `HttpHandler` interface

## Frontend Architecture

### Structure

```
frontend/
├── index.html      # Single-page application
├── styles.css      # All styling
└── app.js          # Application logic
```

### Page Flow

```
Landing Page
├── Login Modal
│   ├── Student Dashboard
│   │   ├── Browse Courses
│   │   ├── My Courses
│   │   └── Progress
│   └── Instructor Dashboard
│       ├── My Courses
│       ├── Create Course
│       └── Analytics
└── Register Modal
    └── (loops back to Login)
```

### JavaScript Architecture

#### Module Pattern
```javascript
// Global state
currentUser { sessionId, username, userType }

// Page management
showPage()
showLogin()
showRegister()
closeModal()

// Authentication
handleLogin()
handleRegister()
handleLogout()

// Data operations
loadAllCourses()
loadEnrolledCourses()
loadInstructorCourses()
enrollInCourse()
handleCreateCourse()

// UI helpers
showNotification()
searchCourses()
createCourseCard()
```

## Data Flow

### User Registration Flow
```
User fills form
    ↓
Frontend validates input
    ↓
POST /api/register with JSON
    ↓
APIServer.RegisterHandler
    ↓
ELearningSystem.registerStudent/Instructor
    ↓
Create User object → Add to ArrayList
    ↓
Return success JSON
    ↓
Frontend shows notification
    ↓
Redirect to login
```

### Login Flow
```
User enters credentials
    ↓
POST /api/login with JSON
    ↓
APIServer.LoginHandler
    ↓
ELearningSystem.studentLogin/instructorLogin
    ↓
Validate credentials
    ↓
Generate UUID session token
    ↓
Store in sessions Map
    ↓
Return sessionId + user data
    ↓
Frontend stores in localStorage
    ↓
Show appropriate dashboard
```

### Course Enrollment Flow
```
Student clicks "Enroll"
    ↓
POST /api/enroll with sessionId + courseId
    ↓
APIServer.EnrollHandler
    ↓
Validate session → Get Student object
    ↓
Find Course by ID
    ↓
student.enrollCourse(course)
course.addStudent(student)
    ↓
Return success
    ↓
Reload course lists
    ↓
Show success notification
```

### Course Creation Flow
```
Instructor fills form
    ↓
POST /api/create-course with data
    ↓
APIServer.CreateCourseHandler
    ↓
Validate session → Get Instructor object
    ↓
instructor.createCourse(...)
    ↓
ELearningSystem.addCourse()
    ↓
Return success
    ↓
Reload instructor courses
    ↓
Navigate to courses section
```

## API Specification

### Endpoints

#### POST /api/register
**Request**:
```json
{
  "username": "string",
  "email": "string",
  "password": "string",
  "userType": "student" | "instructor"
}
```
**Response**:
```json
{
  "success": true,
  "message": "Registration successful"
}
```

#### POST /api/login
**Request**:
```json
{
  "username": "string",
  "password": "string",
  "userType": "student" | "instructor"
}
```
**Response**:
```json
{
  "success": true,
  "sessionId": "uuid",
  "username": "string",
  "userType": "string"
}
```

#### GET /api/courses
**Response**:
```json
[
  {
    "courseId": 101,
    "courseName": "Java Programming",
    "description": "Learn Java...",
    "instructor": "prof_suresh",
    "enrolledCount": 5
  }
]
```

#### POST /api/enroll
**Request**:
```json
{
  "sessionId": "uuid",
  "courseId": 101
}
```
**Response**:
```json
{
  "success": true,
  "message": "Enrolled successfully"
}
```

#### POST /api/create-course
**Request**:
```json
{
  "sessionId": "uuid",
  "courseId": 201,
  "courseName": "New Course",
  "description": "Description..."
}
```
**Response**:
```json
{
  "success": true,
  "message": "Course created successfully"
}
```

#### GET /api/my-courses?sessionId=uuid
**Response**:
```json
[
  {
    "courseId": 101,
    "courseName": "Java Programming",
    "description": "Learn Java...",
    "instructor": "prof_suresh"
  }
]
```

#### POST /api/logout
**Request**:
```json
{
  "sessionId": "uuid"
}
```
**Response**:
```json
{
  "success": true
}
```

## Security Considerations

### Current Implementation
- ✅ Session-based authentication
- ✅ UUID session tokens
- ✅ Server-side session validation
- ✅ Role-based access (student/instructor)
- ✅ Input validation

### Production Recommendations
- 🔒 Add HTTPS/TLS encryption
- 🔒 Hash passwords (bcrypt)
- 🔒 Add CSRF protection
- 🔒 Implement rate limiting
- 🔒 Add SQL injection prevention (when adding DB)
- 🔒 XSS protection
- 🔒 Session timeout
- 🔒 Strong password requirements

## Data Storage

### Current: In-Memory Storage
```java
ArrayList<Student> students
ArrayList<Instructor> instructors
ArrayList<Course> allCourses
Map<String, Object> sessions
```

**Advantages**:
- ⚡ Very fast
- 🎯 Simple to implement
- 🔧 No external dependencies
- 🚀 Quick startup

**Limitations**:
- ❌ Data lost on restart
- ❌ No persistence
- ❌ Limited scalability
- ❌ No concurrent access control

### Future: Database Integration

**Recommended**: PostgreSQL or MySQL

**Schema Example**:
```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE,
    password_hash VARCHAR(255),
    email VARCHAR(100),
    user_type ENUM('student', 'instructor'),
    created_at TIMESTAMP
);

CREATE TABLE courses (
    id INT PRIMARY KEY,
    name VARCHAR(200),
    description TEXT,
    instructor_id INT,
    created_at TIMESTAMP,
    FOREIGN KEY (instructor_id) REFERENCES users(id)
);

CREATE TABLE enrollments (
    student_id INT,
    course_id INT,
    enrolled_at TIMESTAMP,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES users(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);
```

## Scalability Considerations

### Current Limitations
- Single-threaded server
- In-memory storage
- No load balancing
- No caching layer

### Scaling Path
1. **Add Database** - PostgreSQL/MySQL
2. **Connection Pooling** - HikariCP
3. **Caching** - Redis
4. **Load Balancer** - Nginx
5. **Microservices** - Split into services
6. **Containerization** - Docker
7. **Orchestration** - Kubernetes

## Technology Choices

### Why Java?
- ✅ Strong OOP support
- ✅ Built-in HTTP server
- ✅ Platform independent
- ✅ Robust and mature
- ✅ Excellent IDE support

### Why Vanilla JS?
- ✅ No build tools needed
- ✅ Quick development
- ✅ Small bundle size
- ✅ Direct browser support
- ✅ Easy to understand

### Why No Framework?
- 🎯 Educational purpose
- 🎯 Show fundamental concepts
- 🎯 Minimal dependencies
- 🎯 Easy setup
- 🎯 Full control

## Performance Metrics

### Expected Performance
- **Startup Time**: < 2 seconds
- **Page Load**: < 500ms
- **API Response**: < 100ms
- **Memory Usage**: ~50MB
- **Concurrent Users**: ~100 (in-memory)

### Optimization Opportunities
- Add response compression
- Implement caching headers
- Lazy load courses
- Paginate course lists
- Add CDN for static assets

---

**This architecture provides a solid foundation that can evolve from a learning project to a production-ready system.** 🏗️

