#!/bin/bash
# Ensure JAVA_HOME and PATH are properly set

echo "Starting shodrone.app1..."
java -jar shodrone.app1/target/shodrone.app1-0.1.0.jar &
APP1_PID=$!

echo "Starting shodrone.app2..."
java -jar shodrone.app2/target/shodrone.app2-0.1.0.jar &
APP2_PID=$!

# Optionally, wait for the apps to finish if needed
wait $APP1_PID $APP2_PID
