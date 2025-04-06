#!/bin/bash

# Function to display help
show_help() {
    echo "Commands:"
    echo "  build                 Build all modules."
    echo "  run <component>       Run a component. Valid options:"
    echo "                           backoffice   - Run only the backoffice app."
    echo "                           simulator    - Run only the show simulator."
    echo "  clean                 Clean build artifacts (runs \"mvn clean\")."
    echo "  help                  Display this help message."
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
                ./run-show_simulator.sh
                ;;
            *)
                echo "Error: Unknown component: $2"
                echo "Valid options: backoffice, simulator"
                exit 1
                ;;
        esac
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