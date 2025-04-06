#!/bin/bash

# Function to display help
show_help() {
    echo "Commands:"
    echo "  build                 Build all modules."
    echo "  run <component>       Run a component. Valid options:"
    echo "                           backoffice   - Run only the backoffice app."
    echo "                           simulator    - Run only the simulator app."
    echo "  deploy <component>    Deploy a component with updated database config."
    echo "  clean                 Clean build artifacts (runs \"mvn clean\")."
    echo "  help                  Display this help message."
}

# Function to deploy an application
deploy_app() {
    local component=$1
    local MODULE_DIR=""
    if [ "$component" = "backoffice" ]; then
         APP_NAME="backoffice"
         MODULE_DIR="backoffice"
    elif [ "$component" = "simulator" ]; then
         APP_NAME="simulator"
         MODULE_DIR="show_simulator"
    else
         echo "Unknown component: $component"
         exit 1
    fi

    # Find jar file using a wildcard pattern in the module's target folder
    JAR_FILE=$(ls ${MODULE_DIR}/target/*.jar 2>/dev/null | head -n 1)
    if [ -z "$JAR_FILE" ]; then
         echo "Error: No jar file found in ${MODULE_DIR}/target."
         exit 1
    fi
    echo "Found jar: $JAR_FILE"

    # Get the base name of the jar file
    JAR_BASE=$(basename "$JAR_FILE")

    # Set DEPLOY_DIR relative to the script's location (like the BAT version)
    DEPLOY_DIR="$(dirname "$0")/deploy/${APP_NAME}"

    # Database configuration variables (using H2)
    DATABASE_URL="jdbc:h2:C:/db/lapr/db"
    DATABASE_USER="lapr"
    DATABASE_PASSWORD="lapr"


    echo "Deploying ${APP_NAME}..."

    # Stop the app if it is running
    if pgrep -f "${JAR_BASE}" > /dev/null; then
        echo "Stopping the application ${APP_NAME}..."
        pkill -f "${JAR_BASE}"
        sleep 5
    fi

    # Create the deploy directory if it doesn't exist
    if [ ! -d "${DEPLOY_DIR}" ]; then
         echo "Creating deploy directory: ${DEPLOY_DIR}"
         mkdir -p "${DEPLOY_DIR}"
    fi

    # Copy the jar file to the deploy directory
    echo "Copying ${JAR_BASE} to ${DEPLOY_DIR}..."
    cp "$JAR_FILE" "${DEPLOY_DIR}"

    # Create the application.properties file
    echo "Creating application.properties file..."
    cat > "${DEPLOY_DIR}/application.properties" <<EOL
spring.datasource.url=${DATABASE_URL}
spring.datasource.username=${DATABASE_USER}
spring.datasource.password=${DATABASE_PASSWORD}
# Other application settings can be added here
EOL

    # Start the application in the background
    echo "Starting the application ${APP_NAME}..."
    nohup java -jar "${DEPLOY_DIR}/${JAR_BASE}" > "${DEPLOY_DIR}/application.log" 2>&1 &
    echo "Deployment of ${APP_NAME} completed."
}

# Check if command is provided
if [ $# -eq 0 ]; then
    show_help
    exit 0
fi

# Process commands
case "${1,,}" in
    "build")
        ./build-all.sh
        ;;
    "run")
        if [ -z "$2" ]; then
            echo "Error: Please specify a component to run"
            echo "Valid options: backoffice, simulator"
            exit 1
        fi
        case "${2,,}" in
            "backoffice")
                ./run-backoffice.sh
                ;;
            "simulator")
                ./run-simulator.sh
                ;;
            *)
                echo "Error: Unknown component: $2"
                echo "Valid options: backoffice, simulator"
                exit 1
                ;;
        esac
        ;;
    "deploy")
        if [ -z "$2" ]; then
            echo "Error: Please specify a component to deploy"
            echo "Valid options: backoffice, simulator"
            exit 1
        fi
        deploy_app "${2,,}"
        ;;
    "clean")
        mvn clean
        ;;
    "help")
        show_help
        ;;
    *)
        echo "Unknown command: $1"
        show_help
        exit 1
        ;;
esac