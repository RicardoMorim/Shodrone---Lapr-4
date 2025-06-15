class AnalyseProposalApp {
    constructor() {
        this.apiBaseUrl = 'http://localhost:8080/api';
        this.currentProposal = null;
        this.init();
    }

    init() {
        this.checkLoginStatus();
        this.setupEventListeners();
    }

    checkLoginStatus() {
        const savedUser = sessionStorage.getItem('shodrone_user');
        if (!savedUser) {
            window.location.href = '../index.html';
            return;
        }

        const user = JSON.parse(savedUser);
        document.getElementById('loggedInUser').textContent = user.username;
    }

    setupEventListeners() {
        // Search button
        document.getElementById('searchBtn').addEventListener('click', () => this.handleSearch());

        // Enter key in search input
        document.getElementById('proposalCode').addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                this.handleSearch();
            }
        });

        // Retry button
        document.getElementById('retryBtn').addEventListener('click', () => this.resetSearch());

        // Media action buttons
        document.getElementById('viewPdfBtn').addEventListener('click', () => this.viewPdf());
        document.getElementById('downloadPdfBtn').addEventListener('click', () => this.downloadPdf());
        document.getElementById('viewVideoBtn').addEventListener('click', () => this.viewVideo());
        document.getElementById('downloadVideoBtn').addEventListener('click', () => this.downloadVideo());

        // Copy link buttons
        document.querySelectorAll('.copy-link-btn').forEach(btn => {
            btn.addEventListener('click', (e) => this.copyLink(e.target.dataset.type));
        });

        // Logout button
        document.getElementById('logoutBtn').addEventListener('click', () => this.handleLogout());
    }

    async handleSearch() {
        const proposalCode = document.getElementById('proposalCode').value.trim();

        if (!proposalCode) {
            this.showNotification('Please enter a proposal code', 'warning');
            return;
        }

        // Extract numeric ID from code/link
        const proposalId = this.extractProposalId(proposalCode);
        if (!proposalId) {
            this.showNotification('Invalid proposal code format', 'error');
            return;
        }

        this.showLoading();

        try {
            await this.loadProposal(proposalId);
        } catch (error) {
            console.error('Error loading proposal:', error);
            this.showError('Failed to load proposal. Please check the code and try again.');
        }
    }

    extractProposalId(input) {
        // Handle various input formats:
        // - Direct ID: "123"
        // - URL: "http://localhost:8080/api/proposals/123/pdf"
        // - Code: "PROP-123"

        // Try direct number first
        if (/^\d+$/.test(input)) {
            return parseInt(input);
        }

        // Extract from URL
        const urlMatch = input.match(/\/proposals\/(\d+)/);
        if (urlMatch) {
            return parseInt(urlMatch[1]);
        }

        // Extract from code format
        const codeMatch = input.match(/PROP-(\d+)/i);
        if (codeMatch) {
            return parseInt(codeMatch[1]);
        }

        return null;
    }

    async loadProposal(proposalId) {
        try {
            console.log('[PROPOSAL] Loading proposal:', proposalId);

            const response = await fetch(`${this.apiBaseUrl}/proposals/${proposalId}/info`);

            if (!response.ok) {
                if (response.status === 404) {
                    throw new Error('Proposal not found');
                }
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            // Get the raw text first to debug
            const rawText = await response.text();
            console.log('[PROPOSAL] Raw response:', rawText);

            // Try to parse it
            const proposalData = JSON.parse(rawText);
            console.log('[PROPOSAL] Parsed data:', proposalData);

            this.currentProposal = {
                id: proposalId,
                ...proposalData
            };

            this.displayProposal();
            this.showNotification('Proposal loaded successfully!', 'success');

        } catch (error) {
            console.error('[PROPOSAL] Load error:', error);
            throw error;
        }
    }

    displayProposal() {
        const proposal = this.currentProposal;

        // Update proposal header
        document.getElementById('proposalId').textContent = proposal.id;
        document.getElementById('proposalStatus').textContent = proposal.status || 'Unknown';
        document.getElementById('proposalStatus').className = `status-badge status-${(proposal.status || 'unknown').toLowerCase()}`;

        // Display PDF information
        this.displayPdfInfo(proposal.pdf, proposal.urls.pdfUrl);

        // Display video information
        this.displayVideoInfo(proposal.video, proposal.urls.videoUrl);

        // Update quick access links
        this.updateQuickAccessLinks(proposal.urls);

        // Show the proposal details
        this.showProposal();
    }

    displayPdfInfo(pdfData, pdfUrl) {
        const pdfInfo = document.getElementById('pdfInfo');
        const pdfStatus = document.getElementById('pdfStatus');
        const viewBtn = document.getElementById('viewPdfBtn');
        const downloadBtn = document.getElementById('downloadPdfBtn');

        if (pdfData && pdfUrl) {
            pdfStatus.textContent = '✅ Available';
            pdfStatus.className = 'media-status available';

            pdfInfo.innerHTML = `
                <div class="info-grid">
                    <div class="info-item">
                        <strong>Generated:</strong> 
                        <span>${new Date(pdfData.generatedAt).toLocaleString()}</span>
                    </div>
                    <div class="info-item">
                        <strong>Size:</strong> 
                        <span>${pdfData.sizeKB.toFixed(1)} KB</span>
                    </div>
                    <div class="info-item">
                        <strong>Template:</strong> 
                        <span>${pdfData.templateId}</span>
                    </div>
                </div>
            `;

            viewBtn.disabled = false;
            downloadBtn.disabled = false;
        } else {
            pdfStatus.textContent = '❌ Not Available';
            pdfStatus.className = 'media-status unavailable';

            pdfInfo.innerHTML = '<p class="no-content">No PDF document available for this proposal.</p>';

            viewBtn.disabled = true;
            downloadBtn.disabled = true;
        }
    }

    displayVideoInfo(videoData, videoUrl) {
        const videoInfo = document.getElementById('videoInfo');
        const videoStatus = document.getElementById('videoStatus');
        const viewBtn = document.getElementById('viewVideoBtn');
        const downloadBtn = document.getElementById('downloadVideoBtn');

        if (videoData && videoUrl) {
            videoStatus.textContent = '✅ Available';
            videoStatus.className = 'media-status available';

            videoInfo.innerHTML = `
                <div class="info-grid">
                    <div class="info-item">
                        <strong>Filename:</strong> 
                        <span>${videoData.fileName}</span>
                    </div>
                    <div class="info-item">
                        <strong>Size:</strong> 
                        <span>${videoData.sizeMB.toFixed(1)} MB</span>
                    </div>
                    <div class="info-item">
                        <strong>Format:</strong> 
                        <span>${videoData.format || 'Video'}</span>
                    </div>
                </div>
            `;

            viewBtn.disabled = false;
            downloadBtn.disabled = false;
        } else {
            videoStatus.textContent = '❌ Not Available';
            videoStatus.className = 'media-status unavailable';

            videoInfo.innerHTML = '<p class="no-content">No video file available for this proposal.</p>';

            viewBtn.disabled = true;
            downloadBtn.disabled = true;
        }
    }

    updateQuickAccessLinks(urls) {
        const pdfLink = document.getElementById('pdfLink');
        const videoLink = document.getElementById('videoLink');
        const pdfCopyBtn = document.querySelector('[data-type="pdf"]');
        const videoCopyBtn = document.querySelector('[data-type="video"]');

        if (urls.pdfUrl) {
            pdfLink.textContent = urls.pdfUrl;
            pdfCopyBtn.disabled = false;
            pdfCopyBtn.dataset.url = urls.pdfUrl;
        } else {
            pdfLink.textContent = 'Not available';
            pdfCopyBtn.disabled = true;
        }

        if (urls.videoUrl) {
            videoLink.textContent = urls.videoUrl;
            videoCopyBtn.disabled = false;
            videoCopyBtn.dataset.url = urls.videoUrl;
        } else {
            videoLink.textContent = 'Not available';
            videoCopyBtn.disabled = true;
        }
    }

    // Media action methods
    viewPdf() {
        if (this.currentProposal?.urls?.pdfUrl) {
            window.open(this.currentProposal.urls.pdfUrl, '_blank');
            this.showNotification('Opening PDF in new tab', 'info');
        }
    }

    downloadPdf() {
        if (this.currentProposal?.urls?.pdfUrl) {
            const link = document.createElement('a');
            link.href = this.currentProposal.urls.pdfUrl;
            link.download = `Proposal_${this.currentProposal.id}.pdf`;
            link.click();
            this.showNotification('PDF download started', 'success');
        }
    }

    viewVideo() {
        if (this.currentProposal?.urls?.videoUrl) {
            window.open(this.currentProposal.urls.videoUrl, '_blank');
            this.showNotification('Opening video in new tab', 'info');
        }
    }

    downloadVideo() {
        if (this.currentProposal?.urls?.videoUrl) {
            const link = document.createElement('a');
            link.href = this.currentProposal.urls.videoUrl;
            link.download = this.currentProposal.video?.fileName || `Proposal_${this.currentProposal.id}_video`;
            link.click();
            this.showNotification('Video download started', 'success');
        }
    }

    async copyLink(type) {
        const url = type === 'pdf' ? this.currentProposal?.urls?.pdfUrl : this.currentProposal?.urls?.videoUrl;

        if (url) {
            try {
                await navigator.clipboard.writeText(url);
                this.showNotification(`${type.toUpperCase()} link copied to clipboard!`, 'success');
            } catch (error) {
                console.error('Failed to copy link:', error);
                this.showNotification('Failed to copy link', 'error');
            }
        }
    }

    // UI State Methods
    showLoading() {
        document.getElementById('loadingState').classList.remove('hidden');
        document.getElementById('errorState').classList.add('hidden');
        document.getElementById('proposalDetails').classList.add('hidden');
    }

    showError(message) {
        document.getElementById('errorMessage').textContent = message;
        document.getElementById('errorState').classList.remove('hidden');
        document.getElementById('loadingState').classList.add('hidden');
        document.getElementById('proposalDetails').classList.add('hidden');
    }

    showProposal() {
        document.getElementById('proposalDetails').classList.remove('hidden');
        document.getElementById('loadingState').classList.add('hidden');
        document.getElementById('errorState').classList.add('hidden');
    }

    resetSearch() {
        document.getElementById('proposalCode').value = '';
        document.getElementById('proposalCode').focus();
        document.getElementById('errorState').classList.add('hidden');
        document.getElementById('loadingState').classList.add('hidden');
        document.getElementById('proposalDetails').classList.add('hidden');
    }

    handleLogout() {
        sessionStorage.removeItem('shodrone_user');
        window.location.href = '../index.html';
    }

    showNotification(message, type = 'info') {
        // Reuse the notification system from the main app
        if (window.shodroneApp && window.shodroneApp.showNotification) {
            window.shodroneApp.showNotification(message, type);
        } else {
            // Fallback simple alert
            alert(message);
        }
    }
}

// Initialize the application
document.addEventListener('DOMContentLoaded', function () {
    window.analyseProposalApp = new AnalyseProposalApp();
    console.log('Analyse Proposal App initialized');
});