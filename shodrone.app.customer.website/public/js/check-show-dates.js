/**
 * US372 - Check Show Dates
 * Website frontend for customers to view their scheduled shows
 */
class CheckShowDatesApp {
    constructor() {
        this.shows = [];
        this.isLoading = false;
        this.apiBaseUrl = 'http://localhost:8080/api';

        this.init();
    }

    init() {
        console.log('🚀 Initializing Check Show Dates App...');

        // Check login status
        if (!this.checkLoginStatus()) {
            window.location.href = '../../index.html';
            return;
        }

        this.setupEventListeners();
        this.loadShows();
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
        // Retry button
        document.getElementById('retryBtn').addEventListener('click', () => {
            this.loadShows();
        });

        // Logout functionality
        document.getElementById('logoutBtn').addEventListener('click', () => {
            this.handleLogout();
        });

        // Refresh page on visibility change (when user comes back to tab)
        document.addEventListener('visibilitychange', () => {
            if (!document.hidden && this.shows.length === 0) {
                this.loadShows();
            }
        });
    }

    async loadShows() {
        if (this.isLoading) return;

        console.log('📅 Loading scheduled shows...');
        this.isLoading = true;
        this.showLoading();

        try {
            const user = JSON.parse(sessionStorage.getItem('shodrone_user'));
            const username = user.username;

            console.log(`📡 Requesting shows for user: ${username}`);

            // Use HTTP API
            const response = await this.makeServerRequest('CHECK_SHOWS_DATES', { username });

            console.log('📥 Server response:', response);

            // Check if the response indicates success
            if (response.success) {
                // The actual server response is in response.response
                this.handleShowsResponse(response.response);
            } else {
                this.showError('Request Failed', response.error || 'Failed to load shows. Please try again.');
            }

        } catch (error) {
            console.error('❌ Error loading shows:', error);

            // Provide user-friendly error messages based on error type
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

    handleShowsResponse(responseData) {
        console.log('📊 Processing shows response:', responseData);

        // The server response should be something like "SHOWS_DATES;NONE" or "SHOWS_DATES;date=...;time=...;location=...;duration=..."
        if (!responseData || typeof responseData !== 'string') {
            console.error('❌ Invalid response format:', responseData);
            this.showError('Data Error', 'Received invalid response format from server.');
            return;
        }

        // Check if it's a valid SHOWS_DATES response
        if (!responseData.startsWith('SHOWS_DATES;')) {
            console.error('❌ Response does not start with SHOWS_DATES:', responseData);
            this.showError('Data Error', 'Unexpected response format from server.');
            return;
        }

        // Extract the data part after "SHOWS_DATES;"
        const datapart = responseData.substring('SHOWS_DATES;'.length);

        console.log('📋 Data part:', datapart);

        // Check for no shows scenarios
        if (datapart === 'NONE' || datapart.trim() === '') {
            console.log('📅 No shows found for user');
            this.showNoShows();
            return;
        }

        try {
            // Parse shows data - format: "date=...;time=...;location=...;duration=...|date=..."
            this.shows = this.parseShowsData(datapart);
            console.log(`✅ Parsed ${this.shows.length} shows:`, this.shows);

            if (this.shows.length === 0) {
                this.showNoShows();
            } else {
                this.displayShows();
            }
        } catch (error) {
            console.error('❌ Error parsing shows data:', error);
            console.error('❌ Raw data was:', datapart);
            this.showError('Data Processing Error', 'We received show information but couldn\'t process it properly. Please try again.');
        }
    }

    parseShowsData(datapart) {
        const shows = [];

        console.log('🔍 Parsing shows data:', datapart);

        // Handle case where datapart might indicate no shows
        if (!datapart ||
            datapart === 'NONE' ||
            datapart.trim() === '' ||
            datapart.toLowerCase().includes('no shows')) {
            return shows;
        }

        try {
            // Split by | to get individual shows
            const showsArray = datapart.split('|');

            for (const showData of showsArray) {
                const trimmedShowData = showData.trim();
                if (!trimmedShowData) continue;

                const show = {};

                // Split by ; to get individual fields
                const fields = trimmedShowData.split(';');

                for (const field of fields) {
                    const trimmedField = field.trim();
                    if (!trimmedField.includes('=')) continue;

                    const [key, ...valueParts] = trimmedField.split('=');
                    const value = valueParts.join('='); // Handle values that might contain '='

                    if (key && value) {
                        show[key.trim()] = value.trim();
                    }
                }

                // Validate required fields and add show
                if (show.date && show.time && show.location && show.duration) {
                    try {
                        // Create a combined datetime for sorting
                        const dateTime = new Date(`${show.date}T${show.time}`);

                        // Validate that the date is valid
                        if (isNaN(dateTime.getTime())) {
                            console.warn('⚠️ Invalid date/time for show:', show);
                            continue;
                        }

                        shows.push({
                            date: show.date,
                            time: show.time,
                            location: show.location,
                            duration: show.duration,
                            datetime: dateTime
                        });
                    } catch (dateError) {
                        console.warn('⚠️ Error parsing date for show:', show, dateError);
                        // Still add the show even if date parsing fails
                        shows.push({
                            date: show.date,
                            time: show.time,
                            location: show.location,
                            duration: show.duration,
                            datetime: new Date() // Fallback to current date
                        });
                    }
                } else {
                    console.warn('⚠️ Incomplete show data:', show);
                }
            }

            // Sort shows by date/time
            shows.sort((a, b) => a.datetime - b.datetime);

        } catch (parseError) {
            console.error('❌ Error during parsing:', parseError);
            console.error('❌ Problem data:', datapart);
        }

        return shows;
    }

    displayShows() {
        console.log('🎪 Displaying shows...');

        // Hide other states and show shows container
        this.hideAllStates();
        document.getElementById('showsContainer').classList.remove('hidden');

        // Render shows
        this.renderShows();
        this.updateSummary();
    }

    renderShows() {
        const grid = document.getElementById('showsGrid');
        grid.innerHTML = '';

        this.shows.forEach((show, index) => {
            const showCard = this.createShowCard(show, index);
            grid.appendChild(showCard);
        });
    }

    createShowCard(show, index) {
        const card = document.createElement('div');
        card.className = 'show-card';

        // Determine if show is upcoming or past
        const isUpcoming = show.datetime > new Date();
        const statusClass = isUpcoming ? 'upcoming' : 'past';
        const statusIcon = isUpcoming ? '🔜' : '✅';
        const statusText = isUpcoming ? 'Upcoming' : 'Completed';

        // Format date and time for display
        const formattedDate = this.formatDate(show.date);
        const formattedTime = this.formatTime(show.time);

        card.innerHTML = `
            <div class="show-card-header">
                <div class="show-number">Show #${index + 1}</div>
                <div class="show-status ${statusClass}">
                    ${statusIcon} ${statusText}
                </div>
            </div>
            
            <div class="show-card-content">
                <div class="show-detail">
                    <div class="detail-icon">📅</div>
                    <div class="detail-content">
                        <strong>Date</strong>
                        <span>${formattedDate}</span>
                    </div>
                </div>
                
                <div class="show-detail">
                    <div class="detail-icon">⏰</div>
                    <div class="detail-content">
                        <strong>Time</strong>
                        <span>${formattedTime}</span>
                    </div>
                </div>
                
                <div class="show-detail">
                    <div class="detail-icon">📍</div>
                    <div class="detail-content">
                        <strong>Location</strong>
                        <span>${show.location}</span>
                    </div>
                </div>
                
                <div class="show-detail">
                    <div class="detail-icon">⏱️</div>
                    <div class="detail-content">
                        <strong>Duration</strong>
                        <span>${show.duration} minutes</span>
                    </div>
                </div>
            </div>
            
            <div class="show-card-actions">
                <button class="btn btn-info btn-sm" onclick="checkShowDatesApp.viewShowDetails('${show.date}', '${show.time}', '${show.location}')">
                    ℹ️ View Details
                </button>
                ${isUpcoming ? `
                    <button class="btn btn-primary btn-sm" onclick="checkShowDatesApp.addToCalendar('${show.date}', '${show.time}', '${show.location}', '${show.duration}')">
                        📅 Add to Calendar
                    </button>
                ` : ''}
            </div>
        `;

        return card;
    }

    updateSummary() {
        const totalShows = this.shows.length;
        const upcomingShows = this.shows.filter(show => show.datetime > new Date());
        const uniqueLocations = [...new Set(this.shows.map(show => show.location))].length;

        document.getElementById('totalShows').textContent = totalShows;
        document.getElementById('uniqueLocations').textContent = uniqueLocations;

        // Next show
        const nextShow = upcomingShows.length > 0 ? upcomingShows[0] : null;
        const nextShowElement = document.getElementById('nextShow');

        if (nextShow) {
            const formattedDate = this.formatDate(nextShow.date);
            nextShowElement.textContent = `${formattedDate} at ${nextShow.location}`;
            nextShowElement.className = 'summary-text';
        } else {
            nextShowElement.textContent = 'None scheduled';
            nextShowElement.className = 'summary-text muted';
        }
    }

    // Helper methods for show details and calendar
    viewShowDetails(date, time, location) {
        alert(`Show Details:\n\nDate: ${this.formatDate(date)}\nTime: ${this.formatTime(time)}\nLocation: ${location}\n\nNote: Detailed show information is available through "Show Details" feature.`);
    }

    addToCalendar(date, time, location, duration) {
        try {
            const startDateTime = new Date(`${date}T${time}`);
            const endDateTime = new Date(startDateTime.getTime() + (parseInt(duration) * 60000));

            const title = encodeURIComponent(`Shodrone Drone Show`);
            const details = encodeURIComponent(`Drone show performance at ${location}`);
            const calendarUrl = `https://calendar.google.com/calendar/render?action=TEMPLATE&text=${title}&dates=${this.formatDateTimeForCalendar(startDateTime)}/${this.formatDateTimeForCalendar(endDateTime)}&details=${details}&location=${encodeURIComponent(location)}`;

            window.open(calendarUrl, '_blank');
        } catch (error) {
            console.error('Error creating calendar event:', error);
            alert('Sorry, there was an error creating the calendar event. Please try again.');
        }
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
        document.getElementById('loadingState').classList.remove('hidden');
    }

    showError(title, message) {
        this.hideAllStates();
        const errorSection = document.getElementById('errorState');
        const errorTitleElement = errorSection.querySelector('h3');
        const errorMessageElement = document.getElementById('errorMessage');

        if (errorTitleElement) errorTitleElement.textContent = title;
        if (errorMessageElement) errorMessageElement.textContent = message;

        errorSection.classList.remove('hidden');
    }

    showNoShows() {
        console.log('📅 Showing no shows state');
        this.hideAllStates();
        const noShowsSection = document.getElementById('noShowsState');

        // Update the no shows message to be more user-friendly
        const titleElement = noShowsSection.querySelector('h3');
        const messageElements = noShowsSection.querySelectorAll('p');

        if (titleElement) {
            titleElement.textContent = 'No Shows Scheduled Yet';
        }

        if (messageElements.length >= 1) {
            messageElements[0].textContent = 'You don\'t have any drone shows scheduled at the moment.';
        }

        if (messageElements.length >= 2) {
            messageElements[1].textContent = 'Once show proposals are accepted and scheduled, they will appear here. Contact your CRM representative to create a show proposal!';
        }

        noShowsSection.classList.remove('hidden');
    }

    hideAllStates() {
        document.getElementById('loadingState').classList.add('hidden');
        document.getElementById('errorState').classList.add('hidden');
        document.getElementById('noShowsState').classList.add('hidden');
        document.getElementById('showsContainer').classList.add('hidden');
    }

    handleLogout() {
        sessionStorage.removeItem('shodrone_user');
        window.location.href = '../../index.html';
    }
}

// Global variable to access app methods from inline event handlers
let checkShowDatesApp;

// Initialize the application
document.addEventListener('DOMContentLoaded', function() {
    checkShowDatesApp = new CheckShowDatesApp();
});