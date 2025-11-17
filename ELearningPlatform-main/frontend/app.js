// API Configuration
const API_BASE = 'http://localhost:8080/api';

// Session Management
let currentUser = {
    sessionId: localStorage.getItem('sessionId') || null,
    username: localStorage.getItem('username') || null,
    userType: localStorage.getItem('userType') || null
};

// Initialize app
document.addEventListener('DOMContentLoaded', () => {
    // Check if user is logged in
    if (currentUser.sessionId) {
        if (currentUser.userType === 'student') {
            showStudentDashboard();
        } else if (currentUser.userType === 'instructor') {
            showInstructorDashboard();
        }
    } else {
        loadLandingPageCourses();
    }
});

// Page Navigation
function showPage(pageId) {
    document.querySelectorAll('.page').forEach(page => {
        page.classList.remove('active');
    });
    document.getElementById(pageId).classList.add('active');
}

function showLogin() {
    document.getElementById('login-modal').classList.add('active');
}

function showRegister() {
    document.getElementById('register-modal').classList.add('active');
}

function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('active');
}

function scrollToCourses() {
    document.getElementById('courses-preview').scrollIntoView({ behavior: 'smooth' });
}

// Authentication
async function handleLogin(event) {
    event.preventDefault();
    const form = event.target;
    const formData = new FormData(form);
    
    const data = {
        username: formData.get('username'),
        password: formData.get('password'),
        userType: formData.get('userType')
    };

    try {
        const response = await fetch(`${API_BASE}/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });

        const result = await response.json();

        if (result.success) {
            currentUser = {
                sessionId: result.sessionId,
                username: result.username,
                userType: result.userType
            };
            
            // Save to localStorage
            localStorage.setItem('sessionId', result.sessionId);
            localStorage.setItem('username', result.username);
            localStorage.setItem('userType', result.userType);

            closeModal('login-modal');
            
            if (result.userType === 'student') {
                showStudentDashboard();
            } else {
                showInstructorDashboard();
            }

            showNotification('Login successful! Welcome back, ' + result.username, 'success');
        } else {
            showNotification('Login failed: ' + result.error, 'error');
        }
    } catch (error) {
        showNotification('Error: ' + error.message, 'error');
    }
}

async function handleRegister(event) {
    event.preventDefault();
    const form = event.target;
    const formData = new FormData(form);
    
    const data = {
        username: formData.get('username'),
        email: formData.get('email'),
        password: formData.get('password'),
        userType: formData.get('userType')
    };

    try {
        const response = await fetch(`${API_BASE}/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });

        const result = await response.json();

        if (result.success) {
            showNotification('Registration successful! Please login.', 'success');
            closeModal('register-modal');
            form.reset();
            setTimeout(() => showLogin(), 500);
        } else {
            showNotification('Registration failed: ' + result.error, 'error');
        }
    } catch (error) {
        showNotification('Error: ' + error.message, 'error');
    }
}

async function handleLogout() {
    try {
        await fetch(`${API_BASE}/logout`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ sessionId: currentUser.sessionId })
        });
    } catch (error) {
        console.error('Logout error:', error);
    }

    currentUser = { sessionId: null, username: null, userType: null };
    localStorage.clear();
    showPage('landing-page');
    showNotification('Logged out successfully', 'success');
}

// Load Courses
async function loadLandingPageCourses() {
    try {
        const response = await fetch(`${API_BASE}/courses`);
        const courses = await response.json();
        
        const grid = document.getElementById('landing-courses-grid');
        grid.innerHTML = '';
        
        courses.slice(0, 6).forEach(course => {
            grid.innerHTML += createCourseCard(course, false);
        });
    } catch (error) {
        console.error('Error loading courses:', error);
    }
}

async function loadAllCourses() {
    try {
        const response = await fetch(`${API_BASE}/courses`);
        const courses = await response.json();
        
        const grid = document.getElementById('all-courses-grid');
        grid.innerHTML = '';
        
        if (courses.length === 0) {
            grid.innerHTML = '<p class="no-courses">No courses available yet.</p>';
            return;
        }
        
        courses.forEach(course => {
            grid.innerHTML += createCourseCard(course, true);
        });
    } catch (error) {
        console.error('Error loading courses:', error);
    }
}

async function loadEnrolledCourses() {
    try {
        const response = await fetch(`${API_BASE}/my-courses?sessionId=${currentUser.sessionId}`);
        const courses = await response.json();
        
        const grid = document.getElementById('enrolled-courses-grid');
        grid.innerHTML = '';
        
        if (courses.length === 0) {
            grid.innerHTML = '<p class="no-courses">You haven\'t enrolled in any courses yet. Browse courses to get started!</p>';
            return;
        }
        
        courses.forEach(course => {
            grid.innerHTML += createCourseCard(course, false);
        });

        // Update progress stats
        document.getElementById('enrolled-count').textContent = courses.length;
    } catch (error) {
        console.error('Error loading enrolled courses:', error);
    }
}

async function loadInstructorCourses() {
    try {
        const response = await fetch(`${API_BASE}/my-courses?sessionId=${currentUser.sessionId}`);
        const courses = await response.json();
        
        const grid = document.getElementById('instructor-courses-grid');
        grid.innerHTML = '';
        
        if (courses.length === 0) {
            grid.innerHTML = '<p class="no-courses">You haven\'t created any courses yet. Create your first course!</p>';
            return;
        }
        
        let totalStudents = 0;
        courses.forEach(course => {
            grid.innerHTML += createInstructorCourseCard(course);
            totalStudents += course.enrolledCount || 0;
        });

        // Update analytics
        document.getElementById('total-courses').textContent = courses.length;
        document.getElementById('total-students').textContent = totalStudents;
    } catch (error) {
        console.error('Error loading instructor courses:', error);
    }
}

// Course Card Creation
function createCourseCard(course, showEnroll) {
    const icons = ['📚', '💻', '🎨', '🔬', '📊', '🎯', '🚀', '⚡'];
    const randomIcon = icons[course.courseId % icons.length];
    
    return `
        <div class="course-card">
            <div class="course-header">${randomIcon}</div>
            <div class="course-body">
                <h3 class="course-title">${course.courseName}</h3>
                <p class="course-instructor">
                    <i class="fas fa-user"></i>
                    ${course.instructor}
                </p>
                <p class="course-description">${course.description}</p>
                <div class="course-footer">
                    <span class="course-students">
                        <i class="fas fa-users"></i>
                        ${course.enrolledCount || 0} students
                    </span>
                    ${showEnroll ? `<button class="btn btn-primary" onclick="enrollInCourse(${course.courseId})">
                        <i class="fas fa-plus"></i> Enroll
                    </button>` : ''}
                </div>
            </div>
        </div>
    `;
}

function createInstructorCourseCard(course) {
    const icons = ['📚', '💻', '🎨', '🔬', '📊', '🎯', '🚀', '⚡'];
    const randomIcon = icons[course.courseId % icons.length];
    
    return `
        <div class="course-card">
            <div class="course-header">${randomIcon}</div>
            <div class="course-body">
                <h3 class="course-title">${course.courseName}</h3>
                <p class="course-description">${course.description}</p>
                <div class="course-footer">
                    <span class="course-students">
                        <i class="fas fa-users"></i>
                        ${course.enrolledCount || 0} students enrolled
                    </span>
                </div>
            </div>
        </div>
    `;
}

// Enroll in Course
async function enrollInCourse(courseId) {
    try {
        const response = await fetch(`${API_BASE}/enroll`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                sessionId: currentUser.sessionId,
                courseId: courseId
            })
        });

        const result = await response.json();

        if (result.success) {
            showNotification('Successfully enrolled in course!', 'success');
            loadAllCourses();
            loadEnrolledCourses();
        } else {
            showNotification('Enrollment failed: ' + result.error, 'error');
        }
    } catch (error) {
        showNotification('Error: ' + error.message, 'error');
    }
}

// Create Course
async function handleCreateCourse(event) {
    event.preventDefault();
    const form = event.target;
    const formData = new FormData(form);
    
    const data = {
        sessionId: currentUser.sessionId,
        courseId: parseInt(formData.get('courseId')),
        courseName: formData.get('courseName'),
        description: formData.get('description')
    };

    try {
        const response = await fetch(`${API_BASE}/create-course`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });

        const result = await response.json();

        if (result.success) {
            showNotification('Course created successfully!', 'success');
            form.reset();
            loadInstructorCourses();
            showInstructorSection('courses');
        } else {
            showNotification('Failed to create course: ' + result.error, 'error');
        }
    } catch (error) {
        showNotification('Error: ' + error.message, 'error');
    }
}

// Search Courses
function searchCourses(query) {
    const cards = document.querySelectorAll('#all-courses-grid .course-card');
    query = query.toLowerCase();
    
    cards.forEach(card => {
        const title = card.querySelector('.course-title').textContent.toLowerCase();
        const description = card.querySelector('.course-description').textContent.toLowerCase();
        
        if (title.includes(query) || description.includes(query)) {
            card.style.display = '';
        } else {
            card.style.display = 'none';
        }
    });
}

// Dashboard Navigation
function showStudentDashboard() {
    showPage('student-dashboard');
    document.getElementById('student-username').textContent = currentUser.username;
    loadAllCourses();
    loadEnrolledCourses();
}

function showInstructorDashboard() {
    showPage('instructor-dashboard');
    document.getElementById('instructor-username').textContent = currentUser.username;
    loadInstructorCourses();
}

function showStudentSection(section) {
    // Update menu
    document.querySelectorAll('#student-dashboard .menu-item').forEach(item => {
        item.classList.remove('active');
    });
    event.target.classList.add('active');
    
    // Update sections
    document.querySelectorAll('#student-dashboard .dashboard-section').forEach(sec => {
        sec.classList.remove('active');
    });
    
    if (section === 'browse') {
        document.getElementById('browse-section').classList.add('active');
    } else if (section === 'enrolled') {
        document.getElementById('enrolled-section').classList.add('active');
        loadEnrolledCourses();
    } else if (section === 'progress') {
        document.getElementById('progress-section').classList.add('active');
    }
}

function showInstructorSection(section) {
    // Update menu
    document.querySelectorAll('#instructor-dashboard .menu-item').forEach(item => {
        item.classList.remove('active');
    });
    event.target.classList.add('active');
    
    // Update sections
    document.querySelectorAll('#instructor-dashboard .dashboard-section').forEach(sec => {
        sec.classList.remove('active');
    });
    
    if (section === 'courses') {
        document.getElementById('instructor-courses-section').classList.add('active');
        loadInstructorCourses();
    } else if (section === 'create') {
        document.getElementById('create-course-section').classList.add('active');
    } else if (section === 'analytics') {
        document.getElementById('analytics-section').classList.add('active');
    }
}

// Notifications
function showNotification(message, type) {
    const notification = document.createElement('div');
    notification.className = `notification ${type}`;
    notification.innerHTML = `
        <div class="notification-content">
            <i class="fas fa-${type === 'success' ? 'check-circle' : 'exclamation-circle'}"></i>
            <span>${message}</span>
        </div>
    `;
    
    document.body.appendChild(notification);
    
    // Add styles if not already present
    if (!document.getElementById('notification-styles')) {
        const style = document.createElement('style');
        style.id = 'notification-styles';
        style.textContent = `
            .notification {
                position: fixed;
                top: 20px;
                right: 20px;
                padding: 1rem 1.5rem;
                border-radius: 0.5rem;
                box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
                z-index: 10000;
                animation: slideInRight 0.3s ease-out;
            }
            .notification.success {
                background: #10b981;
                color: white;
            }
            .notification.error {
                background: #ef4444;
                color: white;
            }
            .notification-content {
                display: flex;
                align-items: center;
                gap: 0.75rem;
            }
            .notification-content i {
                font-size: 1.25rem;
            }
            @keyframes slideInRight {
                from {
                    transform: translateX(400px);
                    opacity: 0;
                }
                to {
                    transform: translateX(0);
                    opacity: 1;
                }
            }
        `;
        document.head.appendChild(style);
    }
    
    setTimeout(() => {
        notification.style.animation = 'slideOutRight 0.3s ease-out';
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

// Close modal on outside click
window.onclick = function(event) {
    if (event.target.classList.contains('modal')) {
        event.target.classList.remove('active');
    }
}

