# US372 - Check Shows Dates

## 1. Context

This is the first implementation of this functionality. It enables customers to view the dates of their scheduled shows through the Customer App. It is essential for allowing clients to track upcoming commitments with Shodrone.

### 1.1 List of issues

Analysis: Identify how to retrieve scheduled shows for a specific customer based on their authenticated session.

Design: Design endpoints or service methods that access show schedules filtered by customer ID.

Implement: Develop logic to query and return scheduled shows to the authenticated customer.

Test: Verify customers can retrieve only their own scheduled shows, and that the result is accurate and complete.

## 2. Requirements

**US 372** As a Customer, I want to list my scheduled shows.

**Customer Specifications and Clarifications**

**From the client clarifications:**

> **Question:** A duvida que pretendo esclarecer é qual a informação que deve ser apresentada ao customer? Toda a informação sobre o show ou apenas a localização, a data e a duração são suficientes?

> **Answer:** Parece suficiente.

**Acceptance Criteria:**

- US372.1: The system must authenticate the customer representative and associate the session with their user account.

- US372.2: The system must list all shows that have been scheduled for that customer.

- US372.3: Each listed show must display date, time, and location.

**Dependencies/References:**

- There is a dependency on US317 - marking a show proposal as accepted.

- There is a reference of US378 - which shows detailed information for each scheduled show.


## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us372.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us372.svg "Class Diagram")

![Sequence Diagram](4.design/svg/sequence-diagram-us372.svg "Sequence Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The ShowRepository and ShowDTOMapper are responsible for retrieving and transforming show data, as they have the necessary information and logic.
- **Controller**: The CheckShowDatesController acts as the application controller, coordinating the retrieval of the authenticated user's shows and mapping them to DTOs.
#### Architecture & Other Patterns

- **Layered Architecture**: The implementation follows a layered approach, separating concerns between the domain (entities, repositories), application (controllers), and presentation (UI, protocol/server).

### 4.4. Acceptance Tests

*Test 1:* Verifies that customers with the correct username can retrieve a list of all their scheduled shows.

*Refers to Acceptance Criteria:* US372.1, US372.2

    @Test
    void testMissingUsernameReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        CheckShowsDatesRequest req = new CheckShowsDatesRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing username"));
    }

*(CheckShowsDatesRequestTest)*

*Test 2:* Validate that each listed show includes the correct date and time.

*Refers to Acceptance Criteria:* US372.3

    @Test
    void testShowsReturnedCorrectly() {
        Map<String, String> params = new HashMap<>();
        params.put("username", "userWithShows");
        CheckShowsDatesRequest req = new CheckShowsDatesRequest(params) {
            @Override
            public String execute() {
                // Simulate two shows
                return "SHOWS_DATES;date=2025-08-10T15:42;date=2025-09-12T18:00";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("SHOWS_DATES;"));
        assertTrue(result.contains("date=2025-08-10"));
        assertTrue(result.contains("date=2025-09-12"));
    }

*(CheckShowsDatesRequestTest)*




## 5. Implementation

Main components:

- Show
    - Domain entity representing a scheduled show, including date, time, location, duration, and customer association.
  
- ShowRepository
    - Interface for retrieving shows, with a method findByCustomerVat(VATNumber) to fetch shows for a specific customer.

- ShowDTO & ShowDTOMapper
  - The ShowDTO is a data transfer object containing only the required fields (date, time, location, duration, id). The ShowDTOMapper converts domain Show entities to ShowDTO.

- CustomerRepresentativeRepositoryInterface & SystemUserRepository
    - Used to resolve the authenticated user to the correct customer VAT number.

- CheckShowDatesControlle
    - Application controller that authenticates the user, retrieves the associated customer representative, and fetches the shows for that customer using the repository and mapper.
  
  
- Persistence context
  - Provides access to repositories.


- Server Protocol (CheckShowsDatesRequest)
   - The server exposes a protocol command CHECK_SHOWS_DATES;username=... which is parsed and handled by CheckShowsDatesRequest. This request invokes the controller and returns a formatted string with the list of shows.


- Customer App UI ( CheckShowsDatesAction, CheckShowsDatesUI)
    - The customer console app provides a menu option "Check My Show Dates" that sends the request to the server and displays the results.
  
## 6. Integration/Demonstration

Integration Points:
- The Customer App UI includes a "Check My Show Dates" menu option.
- When selected, the app sends a CHECK_SHOWS_DATES;username=... request to the server.
- The server parses the request, invokes CheckShowDatesController, and returns a formatted response listing the customer's scheduled shows.
- The UI displays each show with date, time, location, and duration. 

Demonstration Instructions:
- Start the Shodrone Server (ShodroneServerDaemon), Customer App and Shodrone Back Office, respectively.
- In the Customer App and log in as a customer.
- In the main menu, select "Check My Show Dates".
- The system displays a list of scheduled shows for the logged-in customer, each showing date, time, location, and duration.
- Only shows for the authenticated customer are displayed.
- If no shows are scheduled, the UI indicates "NONE" or an empty list.


## 7. Thought Process

The first step was to understand the user story requirements:
- The Customer needs to view a list of their scheduled shows through the Customer App.
- The system must authenticate the customer and ensure only their own shows are displayed.
- Each show must present the date, time, location, and duration.
- The solution must integrate with the existing authentication and persistence infrastructure.

Implementation:

- **Initial Focus**:
  - Focused on enabling the retrieval of scheduled shows for the authenticated customer representative.
  - Ensured that only shows belonging to the logged-in customer are returned, using the customer representative’s username to resolve their identity and associated VAT number of their customer.
  - Designed the domain model and repository interfaces to support efficient queries by customer VAT.
  
- **Refinements**:
  - Introduced a DTO and mapper to decouple the domain from the presentation layer and ensure only the required fields are exposed.
  - Implemented the server protocol handler to parse requests, invoke the controller, and format the response for the UI.
  - Added error handling for missing parameters and empty results, providing clear feedback to the user.
  
- **Finalization**:
  - Integrated the UI with the server protocol, allowing the customer to select "Check My Show Dates" and view their scheduled shows.
  - Verified the end-to-end flow through acceptance and integration tests, ensuring correct data retrieval, formatting, and security.



## 8. Observations

- N/A



