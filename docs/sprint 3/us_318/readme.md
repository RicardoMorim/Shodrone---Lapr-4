# US318 - Templates for Show Proposal

## 1. Context

This feature enables a CRM Manager to perform full lifecycle management for `ProposalTemplate`s. This includes registering new templates, validating their syntax against a predefined grammar, storing them, and viewing and managing existing templates. These templates are then used for formatting new show proposal documents sent to customers.

The ANTLR grammar and the core validation logic ("plugin") used to check the syntax of proposal templates are defined and provided by **[US255 - Define an ANTLR grammar to validate templates](docs/sprint%202/us_255/readme.md)**. This User Story (US318) utilizes that grammar and validation mechanism during the registration or update of any `ProposalTemplate`.

This ensures that all templates stored in the system are syntactically correct and that outgoing proposals adhere to a valid standard format and branding.

## 2. Requirements

_As a CRM Manager, I want to register and manage show proposal templates. The plugin (ANTLR grammar from US255) used to validate the proposal template must be registered in the system beforehand and used during template registration/update._

**Acceptance Criteria:**

- **US318.1**: The CRM Manager can register a new `ProposalTemplate` by providing necessary details (unique name, description, language, type, and the template content itself).
- **US318.2**: Upon registration or update, the content of the `ProposalTemplate` **must** be validated against the ANTLR grammar defined in [US255](docs/sprint%202/us_255/readme.md). If validation fails, the template should not be saved (or the update rejected), and appropriate feedback must be provided.
- **US318.3**: Successfully validated `ProposalTemplate`s are persisted in the system.
- **US318.4**: The CRM Manager can view a list of all registered `ProposalTemplate`s.
- **US318.5**: The CRM Manager can view the details of a specific `ProposalTemplate`.
- **US318.6**: The CRM Manager can update the details (including content, which would trigger re-validation) of an existing `ProposalTemplate`.

**Dependencies/References:**

- **US255 - Define an ANTLR grammar to validate templates**: The ANTLR grammar definition (the "plugin") used for validating template syntax. US318 invokes this validator.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-excerpt-us318.svg "Domain Model for US318")

## 4. Design

![Sequence Diagram ](4.design/svg/sequence-diagram-us318.svg "Sequence Diagram")

![Class Diagram](4.design/svg/class-diagram-us318.svg "Class Diagram")

### 4.2. Applied Patterns

  - **MVC/Presentation-Domain Separation**
  - **Aggregate**: `ProposalTemplate` will likely be an aggregate root.
  - **Factory**: For creating `ProposalTemplate` instances, ensuring validation.
  - **Repository**: `ProposalTemplateRepository`.
  - **Service Layer**: Application services for template management.
  - **DTO**: For data transfer, especially for lists and UI forms.
  - **Strategy/Plugin**: The ANTLR validator from US255 acts as a validation strategy/plugin.

### 4.3. Acceptance Tests

*Test 1:* Register a new ProposalTemplate with valid parameters.

    @Test
    void constructor_validParameters_shouldCreateInstance() {
        when(mockValidator.validate(any(TemplateContent.class))).thenReturn(new ValidationResult(true, Collections.emptyList()));
    
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);
    
        assertNotNull(template);
        assertEquals(name, template.identity());
        assertEquals(description, template.description());
        assertEquals(content, template.content());
        assertEquals(language, template.language());
        assertEquals(type, template.type());
    }


*Test 2:* Register a new ProposalTemplate with invalid parameters.

    @Test
    void constructor_initialValidationFails_shouldThrowIllegalArgumentException() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(false, Collections.singletonList("Initial validation failed")));
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, content, language, type, mockValidator));
    }

*Test 3:* Validate a ProposalTemplate with invalid content.

    @Test
    void constructor_invalidAndWithErrorMessages_shouldCreateInstance() {
        List<String> errors = List.of("Error 1", "Error 2");
        ValidationResult result = new ValidationResult(false, errors);
        assertFalse(result.isValid());
        assertEquals(errors, result.errorMessages());
    }

## 5. Implementation

Main components:

- **ProposalTemplate**
    - Domain entity representing a template for formatting show proposals. Contains key information such as name, description, content, language, and type. Includes methods for validation and updating content.

- **TemplateValidator**
    - Domain service responsible for validating the syntax of the template content using the ANTLR grammar defined in **US255**.

- **ProposalTemplateRepository**
    - Provides methods to retrieve, save, and update proposal templates. Supports querying by name and listing all templates.

- **ProposalTemplateController**
    - Authenticates the request, delegates the logic to the service layer, and returns formatted data to the UI.

- **ProposalTemplateManagementService**
    - Handles business logic for managing proposal templates. Ensures validation of content and persistence of valid templates.

- **ProposalTemplateDTO & Mapper**
    - Data transfer object returned by the controller. Includes name, description, content, language, and type fields. The mapper converts domain entities into DTOs.

Persistence setup:

- **JpaProposalTemplateRepository**
    - Implements the repository interface using Spring Data JPA. Maps `ProposalTemplate` entities to the database and allows queries by name.

- **Repository Factory & Context**
    - Manages repository instantiation and ensures consistency across service and controller layers.

## 6. Integration

Integration Points:
- The UI allows the CRM Manager to register a new proposal template.
- The controller validates the template's content, saves it, and provides feedback.

Demonstration Instructions:
1. Start the application and select the option to register a proposal template.
2. Fill in the required fields for the new proposal template.
3. Confirm that the template content is valid.
4. Verify that the template is successfully saved and a confirmation message is displayed.

## 7. Thought Process

The first step was to understand the user story requirements:
- The CRM Manager needs to register and manage templates for formatting show proposals.
- The templates must include details such as name, description, content, language, and type.
- The content of the templates must be validated using the ANTLR grammar defined in **US255** before being saved or updated.
- Successfully validated templates must be persisted in the system, and the CRM Manager should be able to view and update them.

Implementation:

- **Initial Focus**:
  - Focused on enabling the registration of new templates by validating their content using the ANTLR grammar.
  - Ensured that invalid templates were rejected with appropriate feedback.

- **Refinements**:
  - Added functionality to update existing templates, triggering re-validation of the content.
  - Implemented methods to retrieve and display all registered templates and their details.
  - Improved error handling for invalid operations, such as attempting to save a template with duplicate names or invalid content.

- **Finalization**:
  - Integrated the UI with the controller to allow the CRM Manager to register, view, and update templates.
  - Verified the end-to-end flow through integration tests.

## 8. Observations

- N/A