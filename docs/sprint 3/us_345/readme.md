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

- **Information Expert**: The `DroneDSLVisitor` and `ParsedDroneScript` classes are Information Experts, as they encapsulate the logic and data for parsing and representing drone scripts, respectively.
- **Controller**: The `DroneDSLPluginControllerImpl` class acts as the Controller, coordinating the validation and analysis of drone DSL code and delegating to the appropriate services.
- **Low Coupling**: The use of interfaces (`DroneDSLAnalyzerFacade`, `DroneVersionStrategy`) and separation of concerns (visitor, listener, strategies) ensures low coupling between components.
- **High Cohesion**: Each class has a focused responsibility, such as parsing (`DroneDSLVisitor`), error listening (`DroneErrorListener`), or strategy logic (`DroneOneStrategy`, `DroneTwoStrategy`).
- **Creator**: The `DroneVersionStrategyFactory` is responsible for creating the appropriate strategy objects for each drone type.

#### GoF Patterns

- **Factory Method**: The `DroneVersionStrategyFactory.createStrategy()` method implements the Factory Method pattern to instantiate the correct strategy for a given drone type.
- **Abstract Factory**: The combination of `DroneVersionStrategyFactory` and the `DroneVersionStrategy` interface provides an Abstract Factory for creating families of related strategy objects.
- **Facade**: The `DroneDSLAnalyzerFacadeImpl` class provides a Facade for all drone DSL analysis operations, hiding the complexity of parsing, validation, and interpretation.


#### Architecture & Other Patterns

- **Layered Architecture**: The solution is organized in layers, separating domain logic, parsing, and plugin interfaces.
- **Ports and Adapters**: The plugin system and the use of interfaces (facade, strategy) follow the Ports and Adapters (Hexagonal) architecture, allowing different drone language plugins to be integrated easily.
 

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

- DroneDSLAnalyzerFacade
  - Interface defining the contract for validating, parsing, and interpreting drone DSL code.

- DroneDSLAnalyzerFacadeImpl
  - Implements DroneDSLAnalyzerFacade. Uses ANTLR-generated parser/lexer and custom visitor/listener for syntax and semantic validation of drone programs.

- DroneDSLPluginControllerImpl
  - Implements DroneDSLPluginController. Handles authorization and delegates DSL code validation and analysis to the analyzer facade, returning results as DTOs.
  
- DroneVersionStrategy & Factory
  - Strategy interface and factory for version-specific validation logic (e.g., DroneOneStrategy, DroneTwoStrategy).

- DroneCommand, DroneCommandType, ParsedDroneScript
  - Domain value objects representing parsed commands, command types, and the overall parsed script structure.

- DroneValidationResult
  - Encapsulates the result of validation, including errors, warnings, and parsed data.

- DroneDSLVisitor & DroneDSLListener
  - Custom ANTLR visitor and listener for semantic analysis, error collection, and extraction of domain objects from the parse tree.

- DroneErrorListener
  - Enhanced ANTLR error listener for user-friendly syntax error messages.

- ANTLR Grammar (per drone language)
  - `.g4` grammar file defines the syntax for each drone language. ANTLR generates Java parser and lexer classes.


## 6. Integration/Demonstration

Integration Points:
- The UI (`RegisterDroneLanguagePluginUI`) enables the Drone Tech to register a new drone language plugin, which includes the ANTLR grammar-based parser and validator.
- The controller (`DroneDSLPluginController`) is responsible for validating the uploaded plugin and ensuring it implements the required `DroneDSLAnalyzerFacade` interface.
- The plugin registry (`DroneLanguagePluginRegistry`) manages all registered plugins and provides the correct plugin for drone program validation based on the drone model's configured language.
- Each plugin contains an ANTLR-generated parser and a domain-specific implementation (e.g., `DroneDSLAnalyzerFacadeImpl`) that uses the `DroneDSLVisitor` and `DroneDSLListener` for syntax and semantic analysis.
- The validation system (see US346) invokes the appropriate plugin via the registry to validate drone programs before simulation or deployment, using the `DroneValidationResult` to report errors and warnings.

Demonstration Instructions:
- Start the application and navigate to the plugin registration section.
- Select the option to register a new drone language plugin.
- Enter the language name and upload the compiled plugin JAR, which must include the ANTLR grammar and the implementation of `DroneDSLAnalyzerFacade`.
- Submit the form and verify that a success message confirms the plugin registration.
- Configure a drone model to use the registered language.
- Input or select a drone program and request validation.
- Confirm that the correct plugin is used, and that valid code is accepted without errors or warnings.
- Attempt to validate a drone program for a language without a registered plugin and confirm that the system reports a plugin-not-found error.
- 
## 7. Observations

- N/A



