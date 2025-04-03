# Project Shodrone

## 1. Description of the Project

Shodrone is a drone-based system designed for **autonomous package delivery**. It integrates **navigation, obstacle avoidance, and delivery mechanisms** to transport packages efficiently. The system comprises a **drone unit**, a **control interface**, and **backend processing** to handle logistics, routing, and security. The goal is to provide a **reliable, efficient, and scalable solution** for automated last-mile delivery.

## 2. Planning and Technical Documentation

[Planning and Technical Documentation](docs/readme.md)

## 3. How to Build

...

All compile, test and runtime dependencies are managed thru maven. Main dependencies include:

    JDK 11+
    Apache Commons Logging
    JPA
    Spring Framework
    Spring Data JPA


<!-- REVER ISTO

To build the Shodrone system, follow these steps:

1. Clone the repository:
    ```
    git clone https://github.com/your-repo/shodrone.git
    ```
2. Navigate to the project directory:
    ```
    cd shodrone
    ```
3. Install dependencies:
    ```
    ./install_dependencies.sh
    ```
4. Compile the project:
    ```
    make build
    ```
-->

## 4. How to Execute Tests

Building with maven will automatically run all unit tests in the projects.

<!-- REVER ISTO

Run the unit and integration tests using:

```
make test
```

To run specific test modules:

```
pytest tests/test_navigation.py
```
-->

## 5. How to Run

To start the system, execute the following command:

```
./run_shodrone.sh
```

For debugging mode:

```
./run_shodrone.sh --debug
```

## 6. How to Install/Deploy into Another Machine (or Virtual Machine)

1. Copy the repository to the target machine:
    ```
    scp -r shodrone user@remote_machine:/path/to/destination
    ```
2. SSH into the remote machine:
    ```
    ssh user@remote_machine
    ```
3. Install dependencies and set up the environment:
    ```
    cd /path/to/destination/shodrone
    ./install_dependencies.sh
    ```
4. Run the system:
    ```
    ./run_shodrone.sh
    ```

## 7. How to Generate PlantUML Diagrams

To generate PlantUML diagrams for documentation, execute the script (for Linux/Unix/macOS only):

```
./generate-plantuml-diagrams.sh
```

