# 🎓 EduLearn - Modern E-Learning Platform

A full-stack e-learning platform with a Java backend and beautiful modern web frontend. Features include course management, user authentication, student enrollment, and instructor dashboards.

## ✨ Features

### For Students
- 📚 Browse and search available courses
- ✅ Enroll in courses with one click
- 📊 Track learning progress and enrolled courses
- 🎯 Modern, intuitive dashboard

### For Instructors
- 📝 Create and manage courses
- 👥 View student enrollments
- 📈 Track course analytics
- 🎨 Beautiful course creation interface

### Platform Features
- 🔐 Secure authentication system
- 🎨 Modern, responsive UI with smooth animations
- ⚡ Fast, lightweight Java backend
- 💾 RESTful API architecture
- 📱 Mobile-responsive design
- 🌈 Beautiful gradient design system

## 🏗️ Project Structure

```
ELearningPlatform/
├── src/
│   ├── api/
│   │   └── APIServer.java         # REST API server with HTTP endpoints
│   ├── models/
│   │   ├── User.java              # Base user model
│   │   ├── Student.java           # Student model
│   │   ├── Instructor.java        # Instructor model
│   │   └── Course.java            # Course model
│   ├── services/
│   │   └── ELearningSystem.java   # Core business logic
│   └── main/
│       └── Main.java              # Original console application
├── frontend/
│   ├── index.html                 # Main HTML file
│   ├── styles.css                 # Beautiful modern CSS
│   └── app.js                     # Frontend JavaScript logic
├── pom.xml                        # Maven configuration
└── README.md                      # This file
```

## 🚀 Getting Started

### Prerequisites

- **Java 11 or higher** - [Download Java](https://www.oracle.com/java/technologies/downloads/)
- **Maven** - [Download Maven](https://maven.apache.org/download.cgi) (or use your IDE's built-in Maven)
- A modern web browser (Chrome, Firefox, Safari, Edge)

### Installation & Setup

1. **Clone or navigate to the project directory**
   ```bash
   cd "d:\sem 3\ELearningPlatform"
   ```

2. **Install dependencies using Maven**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn exec:java
   ```

   Or if you prefer to compile and run manually:
   ```bash
   mvn compile
   mvn exec:java -Dexec.mainClass="api.APIServer"
   ```

4. **Access the application**
   - Open your web browser
   - Navigate to: `http://localhost:8080`
   - The beautiful landing page will appear!

## 🎮 Demo Credentials

### Student Account
- **Username:** `mayank`
- **Password:** `pass123`

### Instructor Account
- **Username:** `prof_suresh`
- **Password:** `pass123`

### Or Create Your Own
Simply click "Sign Up" on the landing page and create a new account!

## 📚 Usage Guide

### As a Student

1. **Login** or **Register** as a student
2. **Browse Courses** - View all available courses
3. **Enroll** - Click "Enroll" on any course card
4. **View My Courses** - Track your enrolled courses
5. **Check Progress** - View your learning statistics

### As an Instructor

1. **Login** or **Register** as an instructor
2. **Create Course** - Fill in course details and create
3. **View My Courses** - See all courses you're teaching
4. **Track Analytics** - Monitor student enrollments and course performance

## 🔧 API Endpoints

The backend provides the following REST API endpoints:

- `POST /api/register` - Register new user
- `POST /api/login` - User authentication
- `GET /api/courses` - Get all courses
- `POST /api/enroll` - Enroll in a course
- `POST /api/create-course` - Create new course (instructor only)
- `GET /api/my-courses` - Get user's courses
- `POST /api/logout` - Logout user
- `GET /` - Serve frontend static files

## 🎨 Technology Stack

### Backend
- **Java 11** - Core programming language
- **com.sun.net.httpserver** - Built-in HTTP server
- **org.json** - JSON processing library
- **Maven** - Dependency management

### Frontend
- **HTML5** - Structure
- **CSS3** - Modern styling with animations
- **JavaScript (ES6+)** - Dynamic functionality
- **Font Awesome** - Icons
- **Google Fonts (Inter)** - Typography

## 🌟 Key Features Explained

### Modern UI/UX
- Gradient color schemes
- Smooth animations and transitions
- Floating card effects on landing page
- Responsive design for all screen sizes
- Modal-based authentication
- Toast notifications for user feedback

### Architecture
- **RESTful API** - Clean separation between frontend and backend
- **Session Management** - Secure user sessions with UUID tokens
- **Object-Oriented Design** - Proper OOP principles with inheritance
- **Modular Structure** - Clear separation of concerns

## 🛠️ Development

### Running in Development Mode

```bash
# Compile the project
mvn compile

# Run the server
mvn exec:java

# Server will start on http://localhost:8080
```

### Building for Production

```bash
# Create executable JAR
mvn package

# Run the JAR
java -jar target/ELearningPlatform-1.0.0.jar
```

## 📝 Troubleshooting

### Port Already in Use
If port 8080 is already in use, modify the `PORT` variable in `src/api/APIServer.java`:
```java
private static int PORT = 8081; // Change to any available port
```

### Dependencies Not Found
Run Maven clean and install:
```bash
mvn clean install -U
```

### Frontend Not Loading
Ensure the `frontend` folder is in the same directory as your `src` folder.

## 🎯 Future Enhancements

Potential features to add:
- Video lectures and course content
- Assignments and quizzes
- Progress tracking and certificates
- Discussion forums
- File uploads for course materials
- Email notifications
- Advanced search and filtering
- Course ratings and reviews
- Payment integration

## 📄 License

This project is created for educational purposes.

## 👥 Contributors

Built with ❤️ for learners worldwide.

## 📞 Support

For issues or questions:
1. Check the troubleshooting section
2. Review the code comments
3. Ensure all prerequisites are installed

---

**Happy Learning! 🚀**

