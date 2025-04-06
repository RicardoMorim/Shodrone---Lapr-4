echo "Starting show simulator..."

# Get the directory where the script is located
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
DEPLOY_DIR="${SCRIPT_DIR}/deploy/simulator"

JAR_FILE=$(ls "${DEPLOY_DIR}"/*.jar 2>/dev/null | head -1)

if [ -z "$JAR_FILE" ]; then
  echo "Error: No JAR file found in ${DEPLOY_DIR}"
  exit 1
fi

echo "Using JAR file: $JAR_FILE"
java -jar "$JAR_FILE" &
APP2_PID=$!

wait $APP2_PID