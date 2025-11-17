# 🚀 Quick Setup Guide

## Windows Users

### Method 1: Using the Batch Script (Easiest)
1. Double-click `run.bat`
2. Wait for the server to start
3. Open browser to `http://localhost:8080`

### Method 2: Manual Setup
1. Open Command Prompt or PowerShell
2. Navigate to the project directory:
   ```cmd
   cd "d:\sem 3\ELearningPlatform"
   ```
3. Run Maven:
   ```cmd
   mvn clean install
   mvn exec:java
   ```
4. Open browser to `http://localhost:8080`

## Mac/Linux Users

### Method 1: Using the Shell Script
1. Make the script executable:
   ```bash
   chmod +x run.sh
   ```
2. Run it:
   ```bash
   ./run.sh
   ```
3. Open browser to `http://localhost:8080`

### Method 2: Manual Setup
1. Open Terminal
2. Navigate to the project directory
3. Run Maven:
   ```bash
   mvn clean install
   mvn exec:java
   ```
4. Open browser to `http://localhost:8080`

## First Time Setup

### Install Java (if not installed)
1. Download Java 11 or higher from [Oracle](https://www.oracle.com/java/technologies/downloads/)
2. Install and verify:
   ```bash
   java -version
   ```

### Install Maven (if not installed)
1. Download Maven from [Apache Maven](https://maven.apache.org/download.cgi)
2. Follow installation instructions for your OS
3. Verify installation:
   ```bash
   mvn -version
   ```

## Using an IDE

### IntelliJ IDEA
1. Open the project folder in IntelliJ
2. IntelliJ will auto-detect Maven and download dependencies
3. Navigate to `src/api/APIServer.java`
4. Right-click and select "Run APIServer.main()"
5. Open browser to `http://localhost:8080`

### Eclipse
1. Import as "Existing Maven Project"
2. Right-click on `pom.xml` → Run As → Maven install
3. Right-click on `APIServer.java` → Run As → Java Application
4. Open browser to `http://localhost:8080`

### VS Code
1. Install "Java Extension Pack"
2. Install "Maven for Java"
3. Open project folder
4. Run Maven install from command palette
5. Run `api.APIServer` from Run menu
6. Open browser to `http://localhost:8080`

## Troubleshooting

### "mvn: command not found"
- Maven is not installed or not in your PATH
- Install Maven and add it to your system PATH

### "Port 8080 is already in use"
- Another application is using port 8080
- Stop the other application or change the port in `APIServer.java`:
  ```java
  private static int PORT = 8081; // Change to any available port
  ```

### Dependencies not downloading
```bash
mvn clean install -U
```

### Frontend not showing
- Ensure `frontend` folder exists in the project root
- Check browser console for errors
- Try clearing browser cache

## Demo Login

Once the app is running:

**Student:**
- Username: `mayank`
- Password: `pass123`

**Instructor:**
- Username: `prof_suresh`
- Password: `pass123`

## Need Help?

1. Check `README.md` for detailed documentation
2. Verify all prerequisites are installed
3. Make sure you're in the correct directory
4. Check if port 8080 is available

---

**You're all set! Enjoy using EduLearn! 🎓**

