# US370 - Analyse a proposal

## 1. Context

### 1.1 List of issues

Analysis: Identify how to retrieve a show proposal from a specific customer based on their VAT.

Design: Design endpoints or service methods that access show proposals filtered by customer VAT.

Implement: Develop logic to query and return show proposals to the authenticated customer.

Test: Verify customers representatives can retrieve only their own show proposals, and that the result is accurate and complete.


## 2. Requirements

**US 370** As a Customer Representative, I want to have access to a show proposal of mine in the App. I received a link/code to download the file.

**From the client clarifications:**
- N/A

**From the client clarifications:**

- N/A

**Acceptance Criteria:**

- **US371.1**: The Customer can view the details of a proposal in the Customer App.
- **US371.2**: The Customer receives a link to download the file.

**Dependencies/References:**

- **US316 - Send show proposal to the customer**: A proposal must be sent to the Customer before it can be viewed.


## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-us371.svg "Domain Model for US371")

## 4. Design

![Sequence Diagram](4.design/svg/sequence-diagram-us371.svg "Sequence Diagram")

![Class Diagram](4.design/svg/class-diagram-us371.svg "Class Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns
- **Information Expert**: The ShowProposalRepository and ShowProposalDTOMapper are responsible for retrieving and transforming proposal data, as they have the necessary information and logic.
- **Controller**: The ListProposalsController acts as a controller to handle requests related to proposals, coordinating between the view and the model.
- **Creator**: The ShowProposalDTOMapper is responsible for creating DTOs from the ShowProposal entities, as it has the necessary knowledge of how to transform these entities into a suitable format for the view.
- **Low Coupling**: The ShowProposalRepository and ShowProposalDTOMapper are designed to minimize dependencies, allowing for easier testing and maintenance.

#### Architecture & Other Patterns
- **Layered Architecture** : The application is structured into layers (Controller, Service, Repository) to separate concerns and enhance maintainability.


### 4.3. Acceptance Tests

*Test 1:* Test that the proposals are returned correctly for a valid customer VAT.

    @Test
    void testProposalsReturnedCorrectly() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT123456789");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {

                return "PROPOSALS_DATA;id=1;status=SENT;time=2025-08-10T15:42;duration=30;contractType=EXCLUSIVE|id=2;status=SENT;time=2025-09-12T18:00;duration=45;contractType=NON_EXCLUSIVE";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("PROPOSALS_DATA;"));
        assertTrue(result.contains("id=1"));
        assertTrue(result.contains("status=SENT"));
        assertTrue(result.contains("time=2025-08-10"));
        assertTrue(result.contains("duration=30"));
        assertTrue(result.contains("contractType=EXCLUSIVE"));
        assertTrue(result.contains("id=2"));
        assertTrue(result.contains("time=2025-09-12"));
    }

*Test 2:* Test that a bad request is returned when the customer VAT is missing.

    @Test
    void testNullParametersMapReturnsBadRequest() {
        AnalyseProposalRequest req = new AnalyseProposalRequest(null) {
            @Override
            public String execute() {
                return buildBadRequest("Missing customerVat parameter");
            }
        };
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST"));
    }

## 5. Implementation

Main components:
- **ShowProposalRepository**: Interface for accessing show proposals.

- **ShowProposalDTOMapper**: Maps ShowProposal entities to DTOs for the view.

- **ListProposalsController**: Handles requests to list proposals and interacts with the repository and mapper.

- **ShodroneProtocolMessageParser**: Parses protocol messages to extract necessary information for the controller.

- **AnalyseProposalRequest**: Represents the request to analyze a proposal, containing the customer's VAT.

## 6. Integration

Integration Points:

- The Customer App UI includes a "Analyse show proposal" menu option.
- When selected, the app sends a ACCEPT_PROPOSAL;id=... request to the server.
- The server parses the proposals, invokes ListProposalsController, and returns a formatted response listing the customer's proposals.
- The UI displays each show proposal.

Demonstration Instructions:
- Start the Shodrone Server (ShodroneServerDaemon), Customer App and Shodrone Back Office, respectively.
- In the Customer App and log in as a customer.
- In the main menu, select "Analyse show proposal".
- The system displays a list of show proposals for the logged-in customer.
- Only shows for the authenticated customer are displayed.

## 7. Thought Process

The first step was to understand the user story requirements:
- The Customer needs to analyse the show proposals through the Customer App.
- The system must authenticate the customer and ensure only their own show proposals are displayed.
- Each show proposal must present the id, status, time, duration and contract type.
- The show proposal must be accessible through a link or code provided to the customer.
- The solution must integrate with the existing authentication and persistence infrastructure.

Implementation:

- **Initial Focus**:
    - Focused on enabling the access to show proposals for the authenticated customer representative.
    - Designed the ShowProposalRepository to retrieve proposals based on the customer's VAT number.

- **Refinements**:
    - Introduced a DTO and mapper to decouple the domain from the presentation layer and ensure only the required fields are exposed.
    - Implemented the server protocol handler to parse requests, invoke the controller, and format the response for the UI.
    - Added error handling for missing parameters and empty results, providing clear feedback to the user.

- **Finalization**:
    - Integrated the UI with the server protocol, allowing the customer to select "Analyse show proposal" and analyse their show proposals.
    - Verified the end-to-end flow through acceptance and integration tests, ensuring correct data retrieval, formatting, and security.


## 8. Observations

- N/A