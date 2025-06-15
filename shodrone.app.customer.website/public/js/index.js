class ShodroneApp {
    constructor() {
        this.apiBaseUrl = 'http://localhost:8080/api';
        this.currentUser = null;
        this.init();
    }

    init() {
        this.setupEventListeners();
        this.checkLoginStatus();
    }

    setupEventListeners() {
        // Login form
        const loginForm = document.getElementById('loginForm');
        if (loginForm) {
            loginForm.addEventListener('submit', (e) => this.handleLogin(e));
        }

        // Logout button
        const logoutBtn = document.getElementById('logoutBtn');
        if (logoutBtn) {
            logoutBtn.addEventListener('click', () => this.handleLogout());
        }

        // Navigation cards
        const navCards = document.querySelectorAll('.nav-card');
        navCards.forEach(card => {
            card.addEventListener('click', (e) => this.handleNavigation(e));

            // Keyboard support
            card.addEventListener('keydown', (e) => {
                if (e.key === 'Enter' || e.key === ' ') {
                    e.preventDefault();
                    this.handleNavigation(e);
                }
            });

            card.setAttribute('tabindex', '0');
        });
    }

    checkLoginStatus() {
        const savedUser = sessionStorage.getItem('shodrone_user');
        if (savedUser) {
            this.currentUser = JSON.parse(savedUser);
            this.showMainApp();
        } else {
            this.showLoginModal();
        }
    }

    async handleLogin(event) {
        event.preventDefault();

        const username = document.getElementById('username').value.trim();
        const password = document.getElementById('password').value;
        const errorDiv = document.getElementById('loginError');

        errorDiv.textContent = '';

        if (!username || !password) {
            errorDiv.textContent = 'Please enter both username and password';
            return;
        }

        try {
            const submitBtn = event.target.querySelector('button[type="submit"]');
            const originalText = submitBtn.textContent;
            submitBtn.textContent = 'Logging in...';
            submitBtn.disabled = true;

            const loginResult = await this.validateLogin(username, password);

            if (loginResult.success) {
                this.currentUser = { username: username };
                sessionStorage.setItem('shodrone_user', JSON.stringify(this.currentUser));
                this.showMainApp();
                this.showNotification('Login successful!', 'success');
            } else {
                errorDiv.textContent = loginResult.error || 'Invalid username or password';
            }

            submitBtn.textContent = originalText;
            submitBtn.disabled = false;

        } catch (error) {
            console.error('Login error:', error);
            document.getElementById('loginError').textContent = 'Connection error. Please check if the server is running.';

            const submitBtn = event.target.querySelector('button[type="submit"]');
            submitBtn.textContent = 'Login';
            submitBtn.disabled = false;
        }
    }

    async validateLogin(username, password) {
        try {
            console.log('[API] Attempting login for:', username);

            const response = await fetch(`${this.apiBaseUrl}/login`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    username: username,
                    password: password
                })
            });

            console.log('[API] Response status:', response.status);

            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            const result = await response.json();
            console.log('[API] Login result:', result);

            return result;

        } catch (error) {
            console.error('[API] Login error:', error);
            throw new Error('Could not connect to server. Please ensure the server is running.');
        }
    }

    // Generic method to make API requests
    async makeApiRequest(endpoint, data = {}) {
        try {
            console.log(`[API] Making request to ${endpoint}:`, data);

            const response = await fetch(`${this.apiBaseUrl}${endpoint}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(data)
            });

            console.log(`[API] Response status:`, response.status);

            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            const result = await response.json();
            console.log(`[API] Response:`, result);

            return result;

        } catch (error) {
            console.error(`[API] Request error:`, error);
            throw error;
        }
    }

    // Method to make server protocol requests via REST API
    async makeServerRequest(command, params = {}) {
        try {
            const requestData = { command, ...params };
            return await this.makeApiRequest('/request', requestData);
        } catch (error) {
            console.error('[SERVER] Request failed:', error);
            throw error;
        }
    }

    handleLogout() {
        this.currentUser = null;
        sessionStorage.removeItem('shodrone_user');
        this.showLoginModal();
        this.showNotification('Logged out successfully', 'info');
    }

    showLoginModal() {
        document.getElementById('loginModal').classList.remove('hidden');
        document.getElementById('mainApp').classList.add('hidden');

        setTimeout(() => {
            document.getElementById('username').focus();
        }, 100);
    }

    showMainApp() {
        document.getElementById('loginModal').classList.add('hidden');
        document.getElementById('mainApp').classList.remove('hidden');

        const loggedInUser = document.getElementById('loggedInUser');
        if (loggedInUser && this.currentUser) {
            loggedInUser.textContent = this.currentUser.username;
        }

        this.initializeAnimations();
    }

    handleNavigation(event) {
        event.preventDefault();

        const targetUrl = event.currentTarget.getAttribute('href');
        const cardTitle = event.currentTarget.querySelector('h4').textContent;

        console.log('Navigating to:', targetUrl);

        if (this.currentUser) {
            sessionStorage.setItem('shodrone_current_page', targetUrl);
            sessionStorage.setItem('shodrone_user', JSON.stringify(this.currentUser));
        }

        this.showNotification(`Loading ${cardTitle}...`, 'info');

        setTimeout(() => {
            window.location.href = targetUrl;
        }, 500);
    }

    initializeAnimations() {
        const navCards = document.querySelectorAll('.nav-card');

        navCards.forEach(card => {
            card.style.opacity = '0';
            card.style.transform = 'translateY(20px)';
            card.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
        });

        navCards.forEach((card, index) => {
            setTimeout(() => {
                card.style.opacity = '1';
                card.style.transform = 'translateY(0)';
            }, index * 100 + 200);
        });
    }

    showNotification(message, type = 'info') {
        const existingNotifications = document.querySelectorAll('.notification');
        existingNotifications.forEach(notification => notification.remove());

        const notification = document.createElement('div');
        notification.className = `notification notification-${type}`;
        notification.textContent = message;

        Object.assign(notification.style, {
            position: 'fixed',
            top: '20px',
            right: '20px',
            padding: '1rem 1.5rem',
            borderRadius: '8px',
            color: 'white',
            fontWeight: '500',
            zIndex: '1001',
            opacity: '0',
            transform: 'translateX(100%)',
            transition: 'all 0.3s ease',
            maxWidth: '300px',
            wordWrap: 'break-word'
        });

        const colors = {
            info: '#3498db',
            success: '#2ecc71',
            warning: '#f39c12',
            error: '#e74c3c'
        };
        notification.style.backgroundColor = colors[type] || colors.info;

        document.body.appendChild(notification);

        setTimeout(() => {
            notification.style.opacity = '1';
            notification.style.transform = 'translateX(0)';
        }, 100);

        setTimeout(() => {
            notification.style.opacity = '0';
            notification.style.transform = 'translateX(100%)';
            setTimeout(() => notification.remove(), 300);
        }, 4000);
    }

    getCurrentUser() {
        return this.currentUser || JSON.parse(sessionStorage.getItem('shodrone_user') || 'null');
    }

    // Health check method
    async checkServerHealth() {
        try {
            const response = await fetch(`${this.apiBaseUrl.replace('/api', '')}/health`);
            return response.ok;
        } catch (error) {
            console.error('[HEALTH] Server health check failed:', error);
            return false;
        }
    }
}

// Initialize the application when DOM is loaded
document.addEventListener('DOMContentLoaded', function() {
    window.shodroneApp = new ShodroneApp();

    window.addEventListener('error', function(event) {
        console.error('Application error:', event.error);
        if (window.shodroneApp) {
            window.shodroneApp.showNotification('An unexpected error occurred', 'error');
        }
    });

    console.log('SHODrone Customer App initialized');
});

window.ShodroneApp = ShodroneApp;