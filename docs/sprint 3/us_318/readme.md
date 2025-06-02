# Feature: US 318 - Register and Manage Show Proposal Templates

## 1. Context

This feature enables a CRM Manager to perform full lifecycle management for `ProposalTemplate`s. This includes registering new templates, validating their syntax against a predefined grammar, storing them, and viewing and managing existing templates. These templates are then used for formatting new show proposal documents sent to customers.

The ANTLR grammar and the core validation logic ("plugin") used to check the syntax of proposal templates are defined and provided by **[US255 - Define an ANTLR grammar to validate templates](docs/sprint%202/us_255/readme.md)**. This User Story (US318) utilizes that grammar and validation mechanism during the registration or update of any `ProposalTemplate`.

This ensures that all templates stored in the system are syntactically correct and that outgoing proposals adhere to a valid standard format and branding.

## 2. Requirements

_As a CRM Manager, I want to register and manage show proposal templates. The plugin (ANTLR grammar from US255) used to validate the proposal template must be registered in the system beforehand and used during template registration/update._

**Acceptance Criteria:**

- The CRM Manager can register a new `ProposalTemplate` by providing necessary details (unique name, description, language, type, and the template content itself).
- Upon registration or update, the content of the `ProposalTemplate` **must** be validated against the ANTLR grammar defined in [US255](docs/sprint%202/us_255/readme.md). If validation fails, the template should not be saved (or the update rejected), and appropriate feedback must be provided.
- Successfully validated `ProposalTemplate`s are persisted in the system.
- The CRM Manager can view a list of all registered `ProposalTemplate`s.
- The CRM Manager can view the details of a specific `ProposalTemplate`.
- The CRM Manager can update the details (including content, which would trigger re-validation) of an existing `ProposalTemplate`.
- The system should provide clear feedback to the CRM Manager upon successful operations or if any issues arise.

**Dependencies/References:**

- **[US255 - Define an ANTLR grammar to validate templates](docs/sprint%202/us_255/readme.md)**: This US relies on US255 for:
  - The ANTLR grammar definition (the "plugin") used for validating template syntax. US318 invokes this validator.

## 3. Analysis

This user story now covers the complete management of `ProposalTemplate` entities, from creation and validation to their use in proposals. The system needs robust mechanisms for storing template data and invoking the US255 validator.

*   **Domain Entities/Value Objects:**
    *   `ProposalTemplate` (Aggregate Root): Represents a specific template. Key attributes include `id` (as `TemplateName` VO), `description`, `content` (as `TemplateContent` VO), `language`, and `type`. Its creation and content modification involve validation.
    *   `TemplateName` (Value Object): Represents the unique name/identifier for a template.
    *   `TemplateContent` (Value Object): Represents the actual template string.
    *   `TemplateValidator` (Domain Service - Interface): An abstraction for validating the syntax of `TemplateContent` using the grammar from [US255](docs/sprint%202/us_255/readme.md). It returns a `ValidationResult`.
    *   `ValidationResult` (Value Object): Contains the outcome of a validation, including success status and any error messages.

*   **Key Decisions:**
    *   Template validation via the `TemplateValidator` domain service is a critical step during the registration and update of `ProposalTemplate` content.
    *   `ProposalTemplate` is the aggregate root, ensuring its invariants are maintained, including valid content.
    *   `TemplateName` serves as the unique identifier for `ProposalTemplate`s.
    *   Error handling for validation failures must be user-friendly, facilitated by `ValidationResult`.


![Domain Model](analysis/svg/domain-model-us318.svg "Domain Model for US318")


## 4. Design

The design will involve UI components for template management (CRUD operations). Application services will orchestrate these operations, including the validation step.

- **Sequence Diagrams:**
  - Register New Proposal Template (including validation)
  - List Proposal Templates

![Sequence Diagram - Register Template](design/svg/sequence-diagram-register-template-us318.svg "Sequence Diagram for US318 - Register Template")

- **Class Diagram**
  ![Class Diagram](design/svg/class-diagram-us318.svg "Class Diagram for US318")
  _(Placeholder for Class Diagram - to be created later. It will include UI, Controller, Application Services for `ProposalTemplate` CRUD, Repositories, and the `ProposalTemplate` entity. It should also indicate interaction with a `TemplateValidator` service/component that encapsulates US255's grammar.)_

- **Applied Patterns**:
  - **MVC/Presentation-Domain Separation**
  - **Aggregate**: `ProposalTemplate` will likely be an aggregate root.
  - **Factory**: For creating `ProposalTemplate` instances, ensuring validation.
  - **Repository**: `ProposalTemplateRepository`.
  - **Service Layer**: Application services for template management.
  - **DTO**: For data transfer, especially for lists and UI forms.
  - **Strategy/Plugin**: The ANTLR validator from US255 acts as a validation strategy/plugin.

## 5. Implementation

- **Domain Layer**:
  - Define the `ProposalTemplate` aggregate root, including its identity (e.g., `TemplateName` or a UUID), properties (description, content, language, type), and business rules (e.g., invariants).
  - The `ProposalTemplate`'s factory method or constructor should ensure that content is validated using the `TemplateValidator` before an instance is created or updated.
  - Value Objects like `TemplateName`, `TemplateContent`.
- **Application Layer**:
  - `ProposalTemplateManagementService`: Handles CRUD operations for `ProposalTemplate`s.
    - `registerTemplate(dto)`: Takes template data, invokes `TemplateValidator`, creates and saves `ProposalTemplate`.
    - `updateTemplate(id, dto)`: Similar to register, but for existing templates.
    - `deleteTemplate(id)`
    - `listTemplates()`: Returns DTOs of available templates.
    - `getTemplateDetails(id)`
  - `TemplateValidator` (Interface/Service): An abstraction over the ANTLR validation logic from US255. The implementation of this service will use the grammar.
  - DTOs for template data input and output.
- **Persistence Layer**:
  - `ProposalTemplateRepository`: For CRUD operations on `ProposalTemplate` entities.
- **Presentation Layer (Backoffice Console)**:
  - UI Actions and Controllers for:
    - Registering a new template (form to input details and content).
    - Listing all templates.
    - Viewing/Editing a template.
    - Deleting a template.

## 6. Integration

- This feature (US318) is responsible for creating and managing the `ProposalTemplate` entities that will be used by:
  - **US310 - Start a new show proposal**: To associate a new proposal with a chosen `ProposalTemplate`.
  - **US316 - Send the proposal to the customer**: To fetch the content of the chosen `ProposalTemplate` for rendering the final document.
- US318 directly uses the ANTLR grammar and validation mechanism developed in **[US255 - Define an ANTLR grammar to validate templates](docs/sprint%202/us_255/readme.md)**. The `TemplateValidator` service in US318 will be the component that integrates with US255's output.

## 7. Notes

- The "plugin" mentioned in the user story refers to the ANTLR grammar and its associated validation logic from [US255](docs/sprint%202/us_255/readme.md). US318 implements the template management features and _calls_ this validator.
- Error messages from the template validation process should be clearly communicated to the CRM Manager.
- Consider how template content will be input (e.g., text area, file upload) and stored.
- The example templates (`standard-pt`, `standard-en`, `vip-en`) will be registered into the system using the functionality developed in this US.