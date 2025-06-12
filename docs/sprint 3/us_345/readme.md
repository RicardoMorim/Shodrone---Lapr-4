# US345 - Drone language Plugin

## 1. Context

In this user story, the Drone Tech configures a plugin that allows the system to analyze and validate the drone programs written in a specific language. This ensures that the system supports different drone brands or models, each possibly using different programming languages. The functionality described here is being developed for the first time and is essential for enabling simulation and validation of drone behavior.

### 1.1 List of issues

Analysis: Understand how drone programs are structured and validated for each model/language.

Design: Define a plugin architecture that allows plugging in new validators for drone languages.

Implement: Create the interface and infrastructure to register and use language-specific plugins.

Test: Verify that plugins can be registered, recognized, and used to validate drone programs.

## 2. Requirements

**US 345** As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse/validate a drone program.

**Customer Specifications and Clarifications**

**From the client clarifications:**

> **Question:** A dúvida que espero esclarecer é se, uma vez inserido o plugin para uma drone language, é possível removê-lo ou ele ficará para sempre no sistema?

> **Answer:** Lamento, mas não estou a ver em que aspeto o que pergunta tem a ver com os requisitos dados.

> **Question:** As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse/validate a drone program."
Caso, na validação do drone program, esta der inválida, é necessário guardar quais os erros presentes nele?

> **Answer:** Não. Não quer isso dizer que não seja vantajoso mostrá-los ao utilizador. Tal como faz o seu compilador de Java, por exemplo.



**Acceptance Criteria:**

- US345.1: There must be a registered plugin for each drone language configured in the system.

- US345.2: The system must allow registering a plugin for a given drone language.

- US345.3: A registered plugin must implement a standard interface for validating drone programs.

- US345.4: The system must be able to recognize and use the plugin for the corresponding drone language when validating drone programs.

**Dependencies/References:**

- There is a dependency on US253 - requires the programming language for each drone model to be configured.

- There is a reference of US344 - the code generated for a drone must be compatible with the plugin that will validate it.

- There is a reference to US346 - the plugin must be able to validate the code generated for a drone.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us345.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us345.svg "Class Diagram")

![Sequence Diagram](4.design/svg/sequence-diagram-us345.svg "Sequence Diagram")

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

*Test 1:* Verifies that the system enforces the existence of a plugin for each different drone language.

*Refers to Acceptance Criteria:* US345.1

    @Test
    void droneModelWithoutPlugin_shouldNotBeUsable() {
        DroneModel model = new DroneModel("X500", "Rust");
        assertFalse(pluginRegistry.isPluginRegisteredFor(model.getLanguage()));
    }

*()*

*Test 2:* Verifies that the system allows registering a plugin for a given drone language.
*Refers to Acceptance Criteria:* US345.2

    @Test
    void registerPluginForDroneLanguage_shouldSucceed() {
        DroneLanguagePlugin rustPlugin = new DroneLanguagePlugin("RustPlugin", "Rust");
        pluginRegistry.registerPlugin(rustPlugin);
        
        assertTrue(pluginRegistry.isPluginRegisteredFor("Rust"));
    }

*()*


*Test 3:* Verifies that each plugin implements a common validation interface used by the system.

*Refers to Acceptance Criteria:* US345.3

    @Test
    void pluginMustImplementValidationInterface() {
        DroneLanguagePlugin plugin = new LuaDronePlugin();
        assertTrue(plugin instanceof DroneLanguagePlugin);

        assertDoesNotThrow(() -> plugin.validate("validCode();"));
    }

*()*

*Test 4:* Verifies that the system uses the correct plugin to validate a drone program based on the drone model's language.

*Refers to Acceptance Criteria:* US345.4

    @Test
    void validateProgram_shouldUseCorrectPlugin() {
        pluginRegistry.registerPlugin("Python", new PythonDronePlugin());
        DroneModel model = new DroneModel("D200", "Python");
        String code = "move_forward()";

        DroneLanguagePlugin plugin = pluginRegistry.getPlugin(model.getLanguage());
        boolean result = plugin.validate(code);
    
        assertTrue(result);
    }

*()*


## 5. Implementation

Main components:

- DroneLanguagePlugin
    - Interface defining the validation contract (e.g., validate(String program)).
  
- DroneLanguagePluginImpl
    - Implements DroneLanguagePlugin and uses the ANTLR-generated parser and lexer to validate drone programs.
  
- DroneLanguagePluginRegistry
    - Manages registration and retrieval of plugins indexed by drone language name. Used to fetch the correct plugin during validation.
  
- DroneLanguagePluginDTO & Mapper
    - Used to send and receive plugin information between the system and the user interface. The mapper converts DTOs into internal plugin structures.

- DroneLanguagePluginController
    - Coordinates plugin registration, retrieval, and validation requests from the application or UI.

- RegisterDroneLanguagePluginUI
    - Console interface allowing Drone Techs to upload/register a plugin associated with a drone language.
  
- ANTLR Grammar (per language)
    - A .g4 file defining the syntax of a specific drone language. ANTLR generates Java parser classes from this grammar.

Persistence setup:

- JpaDroneLanguagePluginConfigRepository
   - Stores the associations between drone models and their programming languages, as configured before.
  
- Repository Factory & Context
    - Creates and manages access to repositories. Ensures proper transaction management for plugin-related operations.
  
## 6. Integration/Demonstration

Integration Points:
- The UI (RegisterDroneLanguagePluginUI) allows the Drone Tech to register a new plugin for a given drone language, possibly after compiling ANTLR grammar into a plugin.
- The controller (DroneLanguagePluginController) validates and stores the plugin, ensuring it conforms to the required interface.
- The plugin registry (DroneLanguagePluginRegistry) provides access to the correct plugin for validation based on the drone language configured for a model.
- The ANTLR-generated validator inside each plugin handles drone program parsing and syntax validation.
- The validation system (in US346) calls the appropriate plugin to validate the drone program before a simulation or deployment.

Demonstration Instructions:
- Start the application and select the option to register a new drone language plugin.
- Provide the language name and upload or select a compiled plugin that includes the ANTLR grammar-based parser.
- Submit the form – confirm the plugin is registered successfully (message shown in the UI).
- Use a drone model configured with that language.
- Input or select a drone program and request validation.
- Confirm that the plugin is used and that valid code passes without errors.
- Try using a drone language without a registered plugin – confirm that the system raises a plugin-not-found error.

## 7. Observations

- N/A



