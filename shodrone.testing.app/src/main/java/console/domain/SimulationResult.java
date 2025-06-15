package console.domain;

import lombok.Getter;

import java.util.List;
import java.util.ArrayList;

/**
 * Data transfer object for simulation results.
 */
@Getter
public class SimulationResult {    private final boolean success;
    private final String errorMessage;
    private final int collisionCount;
    private final int warningCount;
    private final int droneCount;
    private final int timeSteps;
    private final long executionTimeMs;
    private final String reportPath;
    private final String reportContent;
    private final List<String> collisionDetails;
    private final List<String> warningDetails;    private SimulationResult(Builder builder) {
        this.success = builder.success;
        this.errorMessage = builder.errorMessage;
        this.collisionCount = builder.collisionCount;
        this.warningCount = builder.warningCount;
        this.droneCount = builder.droneCount;
        this.timeSteps = builder.timeSteps;
        this.executionTimeMs = builder.executionTimeMs;
        this.reportPath = builder.reportPath;
        this.reportContent = builder.reportContent;
        this.collisionDetails = new ArrayList<>(builder.collisionDetails);
        this.warningDetails = new ArrayList<>(builder.warningDetails);
    }


    public List<String> getCollisionDetails() { return new ArrayList<>(collisionDetails); }
    public List<String> getWarningDetails() { return new ArrayList<>(warningDetails); }

    public static class Builder {
        private boolean success = false;
        private String errorMessage = "";
        private int collisionCount = 0;
        private int warningCount = 0;
        private int droneCount = 0;        private int timeSteps = 0;
        private long executionTimeMs = 0;
        private String reportPath = "";
        private String reportContent = "";
        private List<String> collisionDetails = new ArrayList<>();
        private List<String> warningDetails = new ArrayList<>();

        public Builder success(boolean success) { this.success = success; return this; }
        public Builder errorMessage(String errorMessage) { this.errorMessage = errorMessage; return this; }
        public Builder collisionCount(int collisionCount) { this.collisionCount = collisionCount; return this; }
        public Builder warningCount(int warningCount) { this.warningCount = warningCount; return this; }
        public Builder droneCount(int droneCount) { this.droneCount = droneCount; return this; }        public Builder timeSteps(int timeSteps) { this.timeSteps = timeSteps; return this; }
        public Builder executionTimeMs(long executionTimeMs) { this.executionTimeMs = executionTimeMs; return this; }
        public Builder reportPath(String reportPath) { this.reportPath = reportPath; return this; }
        public Builder reportContent(String reportContent) { this.reportContent = reportContent; return this; }

        public SimulationResult build() {
            return new SimulationResult(this);
        }
    }
}