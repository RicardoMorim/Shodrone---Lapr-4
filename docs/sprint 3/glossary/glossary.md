# Glossary

**Terms, Expressions and Acronyms (TEA) must be organized alphabetically.**

| Term (EN)                            | Description (EN)                                                                                                                                  |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------|
| *Address*                            | A value object representing the customer's physical location for identification and correspondence.                                               |
| *Category*                           | A value object representing the classification of a figure for organizational purposes.                                                           |
| *Customer*                           | An entity representing a client who requests or purchases drone shows.                                                                            |
| *Customer Registration*              | A process for creating customer records by CRM Managers, associating each record with a VAT number and address.                                   |
| *Customer Representative*            | An entity representing a person who acts on behalf of a customer, storing their name, email, and position.                                        |
| *Customer Representative Management* | A model for linking one or more representatives to a customer, storing essential contact information.                                             |
| *Customer Status*                    | A value object indicating the current situation of a customer (e.g., Created, Regular, VIP, etc.).                                                |
| *Customer Status Management*         | A mechanism for classifying customers by their current state, ensuring that only active customers are processed.                                  |
| *Drone*                              | A drone is an unmanned aerial vehicle (UAV) equipped with advanced technology for capturing and creating figures.                                 |
| *Drone Count*                        | A value object indicating the number of drones assigned to a show or proposed in a proposal.                                                      |
| *Drone Model*                        | A value object representing the immutable specifications and capabilities of a drone type.                                                        |
| *Drone Model Specifications*         | A set of immutable attributes that define the capabilities and features of a drone model.                                                         |
| *Drone Serial Number Identification* | A system for uniquely identifying each drone in the inventory via its serial number.                                                              |
| *DSL Code*                           | A value object containing the source code that defines how a figure is built and executed.                                                        |
| *DSL Version*                        | A value object representing the version of the DSL code used to define a figure.                                                                  |
| *Duration*                           | A value object that defines the length of time a show, proposal, or request is expected to last.                                                  |
| *Exclusivity Contract*               | A value object detailing the exclusivity terms for a show or proposal.                                                                            |
| *Exclusivity of Figures*             | A designation marking a figure as exclusive to a specific customer for a defined period.                                                          |
| *Exclusivity Requirements*           | A value object describing special exclusivity conditions requested by a customer for a show.                                                      |
| *Figure*                             | A figure is a visual representation of a character or object, created by a drone, typically used in the context of shows.                         |
| *Figure Catalogue Management*        | A repository of figure entities, each uniquely identified by a figure code and associated with DSL code and version for traceability.             |
| *Figure Classification*              | A system for categorizing figures based on attributes such as category and keywords.                                                              |
| *Figure Code*                        | A value object uniquely identifying each figure.                                                                                                  |
| *Figure Composition*                 | The structural aggregation of a figure, consisting of one or more figure elements with distinct properties.                                       |
| *Figure Description*                 | A value object describing the figure in detail for documentation and cataloguing purposes.                                                        |
| *Figure DSL Specification*           | A high-level, neutral domain-specific language used to describe figures, ensuring scalability and avoiding vendor lock-in.                        |
| *Figure Element*                     | An entity representing an individual component or drone involved in the execution of a figure.                                                    |
| *Figure Type*                        | A value object categorizing a figure as either STATIC or DYNAMIC.                                                                                 |
| *Inter-Aggregate Relationships*      | The defined associations between aggregates (e.g., shows, customers, figures, and drone inventory) that facilitate integrated business processes. |
| *Keywords*                           | A value object representing a list of keywords associated with a figure for search and classification purposes.                                   |
| *Library of Figures*                 | A catalogue of figures available for use in the drone shows.                                                                                      |
| *Place*                              | A value object representing the location where a show will take place.                                                                            |
| *Position*                           | A value object indicating the professional position of a customer representative.                                                                 |
| *Proposal Status*                    | A value object describing the state of a show proposal (e.g., Draft, Sent, Accepted, Rejected).                                                   |
| *Requested Drone Count*              | A value object indicating how many drones the customer wants for the requested show.                                                              |
| *Representative Email*               | A value object containing the email address of a customer representative.                                                                         |
| *Representative Name*                | A value object containing the full name of a customer representative.                                                                             |
| *Request Status*                     | A value object indicating the current situation of a show request (e.g., Pending, Submitted, Cancelled).                                          |
| *Serial Number*                      | A value object that represents the unique identifier assigned to a drone.                                                                         |
| *Show*                               | Sequential composition of figures with associated scheduling and proposal details.                                                                |
| *Show Creation and Management*       | An entity representing a show, defined as a sequential composition of figures with associated scheduling and proposal details.                    |
| *Show Description*                   | A value object containing a figureDescription of the show or proposal sequence, including catalogued figures and/or custom requests.                    |
| *Show Location*                      | Defines where the drone show happens, including address, coordinates, and airspace details.                                                       |
| *Show Proposal*                      | A root entity representing a formal offer to perform a show, including time, number of drones, and exclusivity terms.                             |
| *Show Proposal Document*             | A value object encapsulating the details of a proposed show, including formatted content and a video preview link.                                |
| *Show Proposal Management*           | The business logic and processes involved in creating, updating, and managing show proposals.                                                     |
| *Show Request*                       | A root entity representing a customer's formal request for a drone show.                                                                          |
| *Show Request Approval Process*      | A workflow that validates, approves, or rejects show requests based on predefined criteria.                                                       |
| *Show Request Management*            | The business logic and processes related to handling customer requests for shows.                                                                 |
| *Show Request Submission*            | A formal request entity capturing customer details, location, schedule, tentative drone count, duration, and a comprehensive figureDescription.         |
| *Show Time*                          | A value object that defines the proposed or scheduled date and time of a show.                                                                    |
| *Time*                               | A value object representing the specific date and time requested for a show.                                                                      |
| *VAT Number*                         | A value object containing the customer's tax identification number (VAT).                                                                         |