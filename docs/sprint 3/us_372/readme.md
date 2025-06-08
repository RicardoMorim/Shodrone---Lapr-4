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

- US372.1: The system must authenticate the customer and associate the session with their user account.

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

- **Information Expert**: 
- **Controller**: 
- **Low Coupling**: 
- **High Cohesion**: 
- **Creator**: 

#### GoF Patterns

- **Factory Method**: 
- **Abstract Factory**:
- **Builder**:
- **Observer**:
- **Facade**:


#### Architecture & Other Patterns

- **Layered Architecture**: 
- **Ports and Adapters**:
 

### 4.4. Acceptance Tests

*Test 1:* Verifies that authenticated customers can retrieve a list of all their scheduled shows.

*Refers to Acceptance Criteria:* US372.1, US372.2

    @Test
    void listScheduledShows_shouldReturnShowsForAuthenticatedCustomer() {
        Customer customer = new Customer(...); // Authenticated customer
        List<Show> shows = showService.listScheduledShows(customer.getId());

        assertNotNull(shows);
        assertFalse(shows.isEmpty());
        for (Show show : shows) {
            assertEquals(customer.getId(), show.getCustomerId());
            assertNotNull(show.getDate());
            assertNotNull(show.getTime());
            assertNotNull(show.getLocation());
        }
    }

*()*

*Test 2:* Validate that each listed show includes the correct date, time, and location.

*Refers to Acceptance Criteria:* US372.3

    @Test
    void listScheduledShows_shouldIncludeDateTimeAndLocation() {
        Customer customer = new Customer(...); // Authenticated customer
        List<Show> shows = showService.listScheduledShows(customer.getId());

        for (Show show : shows) {
            assertNotNull(show.getDate(), "Show date should not be null");
            assertNotNull(show.getTime(), "Show time should not be null");
            assertNotNull(show.getLocation(), "Show location should not be null");
        }
    }

*()*




## 5. Implementation

Main components:

- ScheduledShow
    - Domain entity representing a show that has been accepted and scheduled for execution. Holds key information such as date, time, location, and associated customer.
  
- Customer
    - Represents the authenticated user in the Customer App. Each customer has access only to their own scheduled shows.
  
- ScheduledShowRepository
    - Provides methods to retrieve shows filtered by customer ID. Supports sorting by date to present upcoming shows in chronological order.

- ScheduledShowsController
    - Authenticates the request, delegates the logic to the service layer, and returns formatted data to the UI.

- ScheduledShowService
    - Handles business logic. Retrieves shows for the logged-in customer and formats results. Ensures access is limited to the requesting customer.

- ScheduledShowDTO & Mapper
  - Data transfer object returned by the controller. Includes date, time, and location fields. The mapper converts domain entities into DTOs.
  
Persistence setup:

- JpaScheduledShowRepository
   - Implements the repository interface using Spring Data JPA. Maps ScheduledShow entities to the database and allows queries by customer.

- JpaCustomerRepository
    - Provides access to customer data needed to authenticate and verify show ownership.
  
- Repository Factory & Context
    - Manages repository instantiation and ensures consistency across service and controller layers.
  
## 6. Integration/Demonstration

Integration Points:
- The Customer App UI includes a “My Shows” menu option that invokes the show listing functionality.
- The ScheduledShowsController handles HTTP requests and validates the customer identity.
- The ScheduledShowService fetches upcoming shows using the authenticated customer ID and returns filtered and formatted data.
- The JpaScheduledShowRepository queries the database to retrieve shows associated with the customer.
- The ScheduledShowDTO ensures consistent output to the UI, displaying date, time, and location for each show.

Demonstration Instructions:
- Start the application and in the menu, select the option "My Shows" section.
- The system should display a list of scheduled shows, each showing date, time, and location.
- Confirm that only the shows scheduled for the logged-in customer are shown.
- Attempt to directly access another customer’s show URL (if exposed via ID) and confirm that access is denied.
- Add a new scheduled show to the test customer via the back office or data setup tool.
- Refresh the UI and confirm the new show appears in the list.

## 7. Observations

- N/A



