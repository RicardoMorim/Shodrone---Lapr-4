# US230 Show request

## 1. Context
As a CRM Collaborator, I want to register (create) a show request.

## 2. Requirements 
### Specifications:
* Only show requests of active customers can be registered.
* A show request includes the customer, place, time, number of drones requested (tentative) and
  duration. It also should include the show’s description, i.e. a document with the sequence of figures
  from the Shodrone’s catalogue and/or request of new figures, as well as customer’s exclusivity
  requirements. As usual, basic workflow information should also be kept (author of the request, history,
  etc.)

**Client Specifications:**
None

**Acceptance Criteria:**
* The show request must be persisted in the database with all required information
* The system must maintain an audit log of who created the request and when
* The system must generate a unique identifier for each show request
* All validations must occur before saving the request to the database
* The system must properly handle and report validation errors

**Dependencies/References:**
No dependencies

## 3. Analysis

This task enables the creation of a show request.

**Show Request Aggregate**

![Domain Model](docs/sprint 2/us_230/domain model excerpt/domain model.png)

**System Sequence Diagram**

![System Sequence Diagram](docs/sprint 2/us_230/ssd/ssd.png)

## 4. Design

**Class Diagram**

![Class Diagram](docs/sprint 2/us_230/class diagram/class diagram.png)

**Sequence Diagram**

![Sequence Diagram](docs/sprint 2/us_230/sd/sd.png)
