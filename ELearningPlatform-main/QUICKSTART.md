# ⚡ Quick Start - Get Running in 2 Minutes!

## The Fastest Way to Start

### Windows
```cmd
# Double-click this file:
run.bat
```

### Mac/Linux
```bash
chmod +x run.sh
./run.sh
```

Then open: **http://localhost:8080**

---

## First Time? Install These First

### 1. Install Java
- Download: https://www.oracle.com/java/technologies/downloads/
- Get Java 11 or newer
- Verify: `java -version`

### 2. Install Maven
- Download: https://maven.apache.org/download.cgi
- Follow install guide for your OS
- Verify: `mvn -version`

---

## Manual Start (If scripts don't work)

```bash
# Step 1: Navigate to project
cd "d:\sem 3\ELearningPlatform"

# Step 2: Build
mvn clean install

# Step 3: Run
mvn exec:java

# Step 4: Open browser
# Go to http://localhost:8080
```

---

## Try It Out Immediately

### Demo Student Login
```
Username: mayank
Password: pass123
```
**What to do:**
1. Browse courses
2. Click "Enroll" on any course
3. View "My Courses"
4. Check your progress

### Demo Instructor Login
```
Username: prof_suresh
Password: pass123
```
**What to do:**
1. View your existing courses
2. Create a new course
3. See student enrollments
4. Check analytics

### Create Your Own Account
1. Click "Sign Up"
2. Fill in details
3. Choose Student or Instructor
4. Click "Create Account"
5. Login with your new account

---

## What You'll See

### Landing Page
- Beautiful gradient hero section
- Floating course cards animation
- Feature highlights
- Popular courses preview
- Login/Sign up buttons

### Student Dashboard
**Left Sidebar:**
- Browse Courses
- My Courses
- Progress

**Main Area:**
- Search bar
- Course grid with cards
- Enroll buttons
- Statistics

### Instructor Dashboard
**Left Sidebar:**
- My Courses
- Create Course
- Analytics

**Main Area:**
- Course creation form
- Your courses list
- Student enrollment counts
- Teaching statistics

---

## Common Issues & Fixes

### "Port 8080 already in use"
```java
// Edit src/api/APIServer.java line 16
private static int PORT = 8081; // Change to any port
```

### "mvn: command not found"
Install Maven and add to PATH

### "Cannot find frontend files"
Make sure `frontend/` folder exists in project root

### "Dependencies not found"
```bash
mvn clean install -U
```

---

## Next Steps

1. ✅ **Run the app** - Get it working first
2. 📖 **Read README.md** - Understand the project
3. 🏗️ **Read ARCHITECTURE.md** - Learn the structure
4. 🌟 **Read FEATURES.md** - Discover all features
5. 🔧 **Modify and experiment** - Make it yours!

---

## File Structure Quick Reference

```
ELearningPlatform/
├── run.bat / run.sh          ← Start here!
├── pom.xml                   ← Maven config
├── README.md                 ← Full documentation
├── QUICKSTART.md            ← This file
├── src/
│   ├── api/
│   │   └── APIServer.java    ← Backend server
│   ├── models/               ← Data models
│   ├── services/             ← Business logic
│   └── main/                 ← Old console app
└── frontend/
    ├── index.html            ← Main page
    ├── styles.css            ← All styling
    └── app.js                ← Frontend logic
```

---

## Getting Help

1. **Check docs**: README.md, SETUP.md, ARCHITECTURE.md
2. **Verify setup**: Java installed? Maven installed?
3. **Check console**: Look for error messages
4. **Port conflict?**: Change PORT in APIServer.java
5. **Browser console**: Press F12 to see errors

---

## That's It!

You should now see a beautiful e-learning platform running at:

🌐 **http://localhost:8080**

**Enjoy! 🚀**

