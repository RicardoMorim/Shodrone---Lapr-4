class AcceptRejectProposalApp {
    constructor() {
        this.apiBaseUrl = 'http://localhost:8080/api';
        this.currentProposal = null;
        this.pendingDecision = null;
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
        // Search functionality
        document.getElementById('searchBtn').addEventListener('click', () => this.handleSearch());
        document.getElementById('proposalCode').addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                this.handleSearch();
            }
        });

        // Retry button
        document.getElementById('retryBtn').addEventListener('click', () => this.resetSearch());

        // Quick access buttons
        document.getElementById('viewProposalBtn').addEventListener('click', () => this.viewProposalDetails());
        document.getElementById('viewPdfBtn').addEventListener('click', () => this.viewPdf());
        document.getElementById('viewVideoBtn').addEventListener('click', () => this.viewVideo());

        // Decision buttons
        document.getElementById('acceptBtn').addEventListener('click', () => this.initiateDecision('accept'));
        document.getElementById('rejectBtn').addEventListener('click', () => this.initiateDecision('reject'));

        // Confirmation modal
        document.getElementById('confirmDecisionBtn').addEventListener('click', () => this.confirmDecision());
        document.getElementById('cancelDecisionBtn').addEventListener('click', () => this.hideConfirmationModal());

        // Feedback character counter
        document.getElementById('customerFeedback').addEventListener('input', () => this.updateCharacterCount());

        // Logout button
        document.getElementById('logoutBtn').addEventListener('click', () => this.handleLogout());
    }

    async handleSearch() {
        const proposalCode = document.getElementById('proposalCode').value.trim();

        if (!proposalCode) {
            this.showNotification('Please enter a proposal code', 'warning');
            return;
        }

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
            this.showError('Failed to load proposal', error.message);
        }
    }

    extractProposalId(input) {
        // Handle various input formats (same as analyse-proposal)
        if (/^\d+$/.test(input)) {
            return parseInt(input);
        }

        const urlMatch = input.match(/\/proposals\/(\d+)/);
        if (urlMatch) {
            return parseInt(urlMatch[1]);
        }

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
                } else if (response.status === 403) {
                    throw new Error('Proposal not accessible - may not be in the correct status for customer decisions');
                }
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            const proposalData = await response.json();
            console.log('[PROPOSAL] Loaded data:', proposalData);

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

        // Update summary
        document.getElementById('summaryStatus').textContent = proposal.status || 'Unknown';
        document.getElementById('summaryVideo').textContent = proposal.hasVideo ? 'Yes' : 'No';
        document.getElementById('summaryPdf').textContent = proposal.hasPdf ? 'Yes' : 'No';

        // Enable/disable quick access buttons
        document.getElementById('viewPdfBtn').disabled = !proposal.hasPdf;
        document.getElementById('viewVideoBtn').disabled = !proposal.hasVideo;
        document.getElementById('viewProposalBtn').disabled = false;

        // Check if proposal can be decided upon
        this.updateDecisionAvailability(proposal.status);

        // Show the proposal details
        this.showProposal();
    }

    updateDecisionAvailability(status) {
        const decisionSection = document.getElementById('decisionSection');
        const alreadyDecidedSection = document.getElementById('alreadyDecidedSection');

        if (status === 'SENT') {
            // Proposal can be decided upon
            decisionSection.classList.remove('hidden');
            alreadyDecidedSection.classList.add('hidden');
        } else {
            // Proposal already decided or not available for decision
            decisionSection.classList.add('hidden');
            alreadyDecidedSection.classList.remove('hidden');

            // Update already decided section
            this.updateAlreadyDecidedSection(status);
        }
    }

    updateAlreadyDecidedSection(status) {
        const icon = document.getElementById('decisionIcon');
        const title = document.getElementById('decisionTitle');
        const message = document.getElementById('decisionMessage');

        switch (status) {
            case 'ACCEPTED':
                icon.textContent = '✅';
                icon.className = 'decision-icon accepted';
                title.textContent = 'Proposal Accepted';
                message.textContent = 'This proposal has already been accepted and is being processed.';
                break;
            case 'REJECTED':
                icon.textContent = '❌';
                icon.className = 'decision-icon rejected';
                title.textContent = 'Proposal Rejected';
                message.textContent = 'This proposal has been rejected and is no longer active.';
                break;
            case 'SHOW_CREATED':
                icon.textContent = '🎯';
                icon.className = 'decision-icon show-created';
                title.textContent = 'Show Created';
                message.textContent = 'This proposal was accepted and a show has been created.';
                break;
            case 'PENDING':
                icon.textContent = '⏳';
                icon.className = 'decision-icon pending';
                title.textContent = 'Proposal Pending';
                message.textContent = 'This proposal is still being prepared and is not yet available for customer decision.';
                break;
            default:
                icon.textContent = '❓';
                icon.className = 'decision-icon unknown';
                title.textContent = 'Unknown Status';
                message.textContent = 'This proposal has an unknown status.';
        }
    }

    // Quick access methods
    viewProposalDetails() {
        // Navigate to the analyse-proposal page with this proposal ID
        const proposalId = this.currentProposal.id;
        window.open(`analyse-proposal.html?id=${proposalId}`, '_blank');
    }

    viewPdf() {
        if (this.currentProposal?.urls?.pdfUrl) {
            window.open(this.currentProposal.urls.pdfUrl, '_blank');
        }
    }

    viewVideo() {
        if (this.currentProposal?.urls?.videoUrl) {
            window.open(this.currentProposal.urls.videoUrl, '_blank');
        }
    }

    // Decision handling
    initiateDecision(decision) {
        this.pendingDecision = decision;
        const feedback = document.getElementById('customerFeedback').value.trim();

        // Show confirmation modal
        this.showConfirmationModal(decision, feedback);
    }

    showConfirmationModal(decision, feedback) {
        const modal = document.getElementById('confirmationModal');
        const title = document.getElementById('confirmationTitle');
        const message = document.getElementById('confirmationMessage');
        const feedbackSection = document.getElementById('confirmationFeedback');
        const feedbackPreview = document.getElementById('feedbackPreview');

        if (decision === 'accept') {
            title.textContent = 'Confirm Acceptance';
            message.textContent = 'Are you sure you want to ACCEPT this proposal?';
        } else {
            title.textContent = 'Confirm Rejection';
            message.textContent = 'Are you sure you want to REJECT this proposal?';
        }

        if (feedback) {
            feedbackSection.classList.remove('hidden');
            feedbackPreview.textContent = feedback;
        } else {
            feedbackSection.classList.add('hidden');
        }

        modal.classList.remove('hidden');
    }

    hideConfirmationModal() {
        document.getElementById('confirmationModal').classList.add('hidden');
        this.pendingDecision = null;
    }

    async confirmDecision() {
        if (!this.pendingDecision) return;

        const decision = this.pendingDecision;
        const feedback = document.getElementById('customerFeedback').value.trim();
        const proposalId = this.currentProposal.id;

        try {
            this.hideConfirmationModal();
            this.showNotification(`Processing ${decision}...`, 'info');

            // Make API call to accept/reject proposal
            const response = await this.makeServerRequest('DECIDE_PROPOSAL', {
                proposalId: proposalId.toString(),
                decision: decision.toUpperCase(),
                feedback: feedback || ''
            });

            if (response.success) {
                this.showNotification(`Proposal ${decision}ed successfully!`, 'success');

                // Update proposal status and UI
                this.currentProposal.status = decision.toUpperCase() === 'ACCEPT' ? 'ACCEPTED' : 'REJECTED';
                this.updateDecisionAvailability(this.currentProposal.status);

                // Update status badge
                document.getElementById('proposalStatus').textContent = this.currentProposal.status;
                document.getElementById('proposalStatus').className = `status-badge status-${this.currentProposal.status.toLowerCase()}`;
                document.getElementById('summaryStatus').textContent = this.currentProposal.status;

            } else {
                throw new Error(response.response || 'Failed to process decision');
            }

        } catch (error) {
            console.error('[DECISION] Error:', error);
            this.showNotification(`Failed to ${decision} proposal: ${error.message}`, 'error');
        }

        this.pendingDecision = null;
    }

    async makeServerRequest(command, params = {}) {
        try {
            const requestData = { command, ...params };
            const response = await fetch(`${this.apiBaseUrl}/request`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(requestData)
            });

            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            return await response.json();
        } catch (error) {
            console.error('[SERVER] Request failed:', error);
            throw error;
        }
    }

    updateCharacterCount() {
        const textarea = document.getElementById('customerFeedback');
        const counter = document.getElementById('charCount');
        const currentLength = textarea.value.length;

        counter.textContent = currentLength;

        if (currentLength > 900) {
            counter.style.color = '#e74c3c';
        } else if (currentLength > 800) {
            counter.style.color = '#f39c12';
        } else {
            counter.style.color = '#7f8c8d';
        }
    }

    // UI State Methods
    showLoading() {
        document.getElementById('loadingState').classList.remove('hidden');
        document.getElementById('errorState').classList.add('hidden');
        document.getElementById('proposalDetails').classList.add('hidden');
    }

    showError(title, message) {
        document.getElementById('errorTitle').textContent = title;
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
        document.getElementById('customerFeedback').value = '';
        this.updateCharacterCount();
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
document.addEventListener('DOMContentLoaded', function() {
    window.acceptRejectProposalApp = new AcceptRejectProposalApp();
    console.log('Accept/Reject Proposal App initialized');
});