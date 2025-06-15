class GetShowInfoApp {
    constructor() {
        this.currentShow = null;
        this.isLoading = false;
        this.apiBaseUrl = 'http://localhost:8080/api';

        this.init();
    }

    init() {
        console.log('🚀 Initializing Get Show Info App...');

        // Check login status
        if (!this.checkLoginStatus()) {
            window.location.href = '../../index.html';
            return;
        }

        this.setupEventListeners();
        this.focusSearchInput();
    }

    checkLoginStatus() {
        const user = sessionStorage.getItem('shodrone_user');
        if (!user) {
            console.warn('❌ No authenticated user found');
            return false;
        }

        try {
            const userData = JSON.parse(user);
            document.getElementById('loggedInUser').textContent = userData.username || 'User';
            return true;
        } catch (e) {
            console.error('❌ Error parsing user data:', e);
            return false;
        }
    }

    setupEventListeners() {
        // Search functionality
        document.getElementById('searchBtn').addEventListener('click', () => {
            this.handleSearch();
        });

        document.getElementById('showIdInput').addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                this.handleSearch();
            }
        });

        // Retry button
        document.getElementById('retryBtn').addEventListener('click', () => {
            this.handleSearch();
        });

        // Search again buttons
        document.getElementById('searchAgainBtn').addEventListener('click', () => {
            this.resetSearch();
        });

        document.getElementById('searchAnotherBtn').addEventListener('click', () => {
            this.resetSearch();
        });

        // Action buttons
        document.getElementById('addToCalendarBtn').addEventListener('click', () => {
            this.addToCalendar();
        });

        document.getElementById('backToCalendarBtn').addEventListener('click', () => {
            window.location.href = '../us372/index.html';
        });

        // Logout functionality
        document.getElementById('logoutBtn').addEventListener('click', () => {
            this.handleLogout();
        });
    }

    focusSearchInput() {
        document.getElementById('showIdInput').focus();
    }

    async handleSearch() {
        const showId = document.getElementById('showIdInput').value.trim();

        if (!showId) {
            this.showError('Invalid Input', 'Please enter a show ID to search for.');
            return;
        }

        if (this.isLoading) return;

        console.log(`🔍 Searching for show ID: ${showId}`);
        this.isLoading = true;
        this.showLoading();

        try {
            // Use HTTP API to get show info
            const response = await this.makeServerRequest('GET_SHOW_INFO', { id: showId });

            console.log('📥 Server response:', response);

            if (response.success) {
                this.handleShowInfoResponse(response.response);
            } else {
                this.showError('Request Failed', response.error || 'Failed to get show information. Please try again.');
            }

        } catch (error) {
            console.error('❌ Error getting show info:', error);

            if (error.message.includes('NetworkError') || error.message.includes('fetch')) {
                this.showError('Connection Problem', 'Unable to connect to the server. Please check your internet connection and try again.');
            } else if (error.message.includes('timeout')) {
                this.showError('Request Timeout', 'The request took too long to complete. Please try again.');
            } else {
                this.showError('Something Went Wrong', 'We encountered an unexpected error. Please try again in a few moments.');
            }
        } finally {
            this.isLoading = false;
        }
    }

    /**
     * Makes a server request using the HTTP REST API
     */
    async makeServerRequest(command, params = {}) {
        try {
            const requestData = { command, ...params };

            console.log('📤 Making HTTP request:', requestData);

            const response = await fetch(`${this.apiBaseUrl}/request`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(requestData)
            });

            if (!response.ok) {
                throw new Error(`Server responded with ${response.status}: ${response.statusText}`);
            }

            const result = await response.json();
            console.log('📥 Received HTTP response:', result);

            return result;

        } catch (error) {
            console.error('[SERVER] Request failed:', error);
            throw error;
        }
    }

    handleShowInfoResponse(responseData) {
        console.log('📊 Processing show info response:', responseData);

        if (!responseData || typeof responseData !== 'string') {
            console.error('❌ Invalid response format:', responseData);
            this.showError('Data Error', 'Received invalid response format from server.');
            return;
        }

        // Check if show was found
        if (responseData === 'SHOW_INFO;NONE' || responseData.includes('NONE')) {
            console.log('🔍 Show not found');
            this.showNoShow();
            return;
        }

        // Check if it's a valid SHOW_INFO response
        if (!responseData.startsWith('SHOW_INFO;')) {
            console.error('❌ Response does not start with SHOW_INFO:', responseData);
            this.showError('Data Error', 'Unexpected response format from server.');
            return;
        }

        try {
            // Parse show data - format: SHOW_INFO;id=...;date=...;time=...;location=...;duration=...;droneModels=...;figures=...
            this.currentShow = this.parseShowData(responseData);
            console.log('✅ Parsed show:', this.currentShow);

            if (this.currentShow) {
                this.displayShowDetails();
            } else {
                this.showNoShow();
            }
        } catch (error) {
            console.error('❌ Error parsing show data:', error);
            console.error('❌ Raw data was:', responseData);
            this.showError('Data Processing Error', 'We received show information but couldn\'t process it properly. Please try again.');
        }
    }

    parseShowData(responseData) {
        // Extract the data part after "SHOW_INFO;"
        const datapart = responseData.substring('SHOW_INFO;'.length);

        console.log('📋 Data part:', datapart);

        if (!datapart || datapart === 'NONE') {
            return null;
        }

        const show = {};

        // Split by ; to get individual fields
        const fields = datapart.split(';');

        for (const field of fields) {
            const trimmedField = field.trim();
            if (!trimmedField.includes('=')) continue;

            const [key, ...valueParts] = trimmedField.split('=');
            const value = valueParts.join('='); // Handle values that might contain '='

            if (key && value) {
                show[key.trim()] = value.trim();
            }
        }

        // Validate required fields
        if (!show.id || !show.date || !show.time || !show.location || !show.duration) {
            console.warn('⚠️ Missing required show fields:', show);
            return null;
        }

        // Parse drone models (comma-separated)
        show.droneModels = show.droneModels ? show.droneModels.split(',').map(m => m.trim()).filter(m => m) : [];

        // Parse figures (comma-separated)
        show.figures = show.figures ? show.figures.split(',').map(f => f.trim()).filter(f => f) : [];

        // Create datetime for status determination
        try {
            show.datetime = new Date(`${show.date}T${show.time}`);
        } catch (e) {
            console.warn('⚠️ Error parsing datetime:', e);
            show.datetime = new Date();
        }

        return show;
    }

    displayShowDetails() {
        console.log('🎪 Displaying show details...');

        // Hide other states and show details container
        this.hideAllStates();
        document.getElementById('showDetailsContainer').classList.remove('hidden');

        // Populate basic information
        this.populateBasicInfo();
        this.populateDroneModels();
        this.populateFigures();
        this.updateShowStatus();
    }

    populateBasicInfo() {
        const show = this.currentShow;

        document.getElementById('showTitle').textContent = `🎪 Show #${show.id} Details`;
        document.getElementById('detailShowId').textContent = show.id;
        document.getElementById('detailDate').textContent = this.formatDate(show.date);
        document.getElementById('detailTime').textContent = this.formatTime(show.time);
        document.getElementById('detailLocation').textContent = show.location;
        document.getElementById('detailDuration').textContent = `${show.duration} minutes`;
    }

    populateDroneModels() {
        const show = this.currentShow;
        const droneModelsList = document.getElementById('droneModelsList');
        const droneCountBadge = document.getElementById('droneCountBadge');

        droneCountBadge.textContent = `${show.droneModels.length} models`;

        if (show.droneModels.length === 0) {
            droneModelsList.innerHTML = '<p class="no-data-text">No drone models specified</p>';
            return;
        }

        droneModelsList.innerHTML = show.droneModels.map((model, index) => `
            <div class="model-item">
                <div class="model-icon">🚁</div>
                <div class="model-content">
                    <span class="model-number">#${index + 1}</span>
                    <span class="model-name">${model}</span>
                </div>
            </div>
        `).join('');
    }

    populateFigures() {
        const show = this.currentShow;
        const figuresList = document.getElementById('figuresList');
        const figuresCountBadge = document.getElementById('figuresCountBadge');

        figuresCountBadge.textContent = `${show.figures.length} figures`;

        if (show.figures.length === 0) {
            figuresList.innerHTML = '<p class="no-data-text">No figures specified for this show</p>';
            return;
        }

        figuresList.innerHTML = show.figures.map((figure, index) => `
            <div class="figure-item">
                <div class="figure-icon">🎨</div>
                <div class="figure-content">
                    <span class="figure-number">Figure ${index + 1}</span>
                    <span class="figure-name">${figure}</span>
                </div>
            </div>
        `).join('');
    }

    updateShowStatus() {
        const show = this.currentShow;
        const statusBadge = document.getElementById('showStatusBadge');
        const statusText = document.getElementById('showStatus');
        const addToCalendarBtn = document.getElementById('addToCalendarBtn');

        const isUpcoming = show.datetime > new Date();

        if (isUpcoming) {
            statusBadge.className = 'show-status-badge upcoming';
            statusText.textContent = '🔜 Upcoming';
            addToCalendarBtn.style.display = 'inline-block';
        } else {
            statusBadge.className = 'show-status-badge completed';
            statusText.textContent = '✅ Completed';
            addToCalendarBtn.style.display = 'none';
        }
    }

    addToCalendar() {
        if (!this.currentShow) return;

        try {
            const show = this.currentShow;
            const startDateTime = new Date(`${show.date}T${show.time}`);
            const endDateTime = new Date(startDateTime.getTime() + (parseInt(show.duration) * 60000));

            const title = encodeURIComponent(`Shodrone Drone Show #${show.id}`);
            const details = encodeURIComponent(`Drone show performance at ${show.location}\n\nFeaturing ${show.figures.length} figures with ${show.droneModels.length} drone models.`);
            const calendarUrl = `https://calendar.google.com/calendar/render?action=TEMPLATE&text=${title}&dates=${this.formatDateTimeForCalendar(startDateTime)}/${this.formatDateTimeForCalendar(endDateTime)}&details=${details}&location=${encodeURIComponent(show.location)}`;

            window.open(calendarUrl, '_blank');
        } catch (error) {
            console.error('Error creating calendar event:', error);
            alert('Sorry, there was an error creating the calendar event. Please try again.');
        }
    }

    resetSearch() {
        this.hideAllStates();
        document.querySelector('.search-section').style.display = 'block';
        document.getElementById('showIdInput').value = '';
        this.currentShow = null;
        this.focusSearchInput();
    }

    // Utility methods
    formatDate(dateStr) {
        try {
            const date = new Date(dateStr);
            if (isNaN(date.getTime())) return dateStr;

            return date.toLocaleDateString('en-US', {
                weekday: 'long',
                year: 'numeric',
                month: 'long',
                day: 'numeric'
            });
        } catch (e) {
            return dateStr;
        }
    }

    formatTime(timeStr) {
        try {
            const [hours, minutes] = timeStr.split(':');
            const date = new Date();
            date.setHours(parseInt(hours), parseInt(minutes));
            return date.toLocaleTimeString('en-US', {
                hour: '2-digit',
                minute: '2-digit',
                hour12: true
            });
        } catch (e) {
            return timeStr;
        }
    }

    formatDateTimeForCalendar(date) {
        try {
            return date.toISOString().replace(/[-:]/g, '').split('.')[0] + 'Z';
        } catch (e) {
            return '';
        }
    }

    // UI State Methods
    showLoading() {
        this.hideAllStates();
        document.querySelector('.search-section').style.display = 'none';
        document.getElementById('loadingState').classList.remove('hidden');
    }

    showError(title, message) {
        this.hideAllStates();
        document.querySelector('.search-section').style.display = 'none';
        const errorTitleElement = document.getElementById('errorTitle');
        const errorMessageElement = document.getElementById('errorMessage');

        if (errorTitleElement) errorTitleElement.textContent = title;
        if (errorMessageElement) errorMessageElement.textContent = message;

        document.getElementById('errorState').classList.remove('hidden');
    }

    showNoShow() {
        this.hideAllStates();
        document.querySelector('.search-section').style.display = 'none';
        document.getElementById('noShowState').classList.remove('hidden');
    }

    hideAllStates() {
        document.getElementById('loadingState').classList.add('hidden');
        document.getElementById('errorState').classList.add('hidden');
        document.getElementById('noShowState').classList.add('hidden');
        document.getElementById('showDetailsContainer').classList.add('hidden');
    }

    handleLogout() {
        sessionStorage.removeItem('shodrone_user');
        window.location.href = '../../index.html';
    }
}

// Initialize the application
document.addEventListener('DOMContentLoaded', function() {
    new GetShowInfoApp();
});