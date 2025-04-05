echo "Starting shodrone.app2..."
java -jar shodrone.app2/target/shodrone.app2-0.1.0.jar &
APP2_PID=$!

wait $APP2_PID