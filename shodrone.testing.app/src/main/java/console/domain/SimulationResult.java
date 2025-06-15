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


    /**
     * Gets collision details.
     *
     * @return the collision details
     */
    public List<String> getCollisionDetails() { return new ArrayList<>(collisionDetails); }

    /**
     * Gets warning details.
     *
     * @return the warning details
     */
    public List<String> getWarningDetails() { return new ArrayList<>(warningDetails); }

    /**
     * The type Builder.
     */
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

        /**
         * Success builder.
         *
         * @param success the success
         * @return the builder
         */
        public Builder success(boolean success) { this.success = success; return this; }

        /**
         * Error message builder.
         *
         * @param errorMessage the error message
         * @return the builder
         */
        public Builder errorMessage(String errorMessage) { this.errorMessage = errorMessage; return this; }

        /**
         * Collision count builder.
         *
         * @param collisionCount the collision count
         * @return the builder
         */
        public Builder collisionCount(int collisionCount) { this.collisionCount = collisionCount; return this; }

        /**
         * Warning count builder.
         *
         * @param warningCount the warning count
         * @return the builder
         */
        public Builder warningCount(int warningCount) { this.warningCount = warningCount; return this; }

        /**
         * Drone count builder.
         *
         * @param droneCount the drone count
         * @return the builder
         */
        public Builder droneCount(int droneCount) { this.droneCount = droneCount; return this; }

        /**
         * Time steps builder.
         *
         * @param timeSteps the time steps
         * @return the builder
         */
        public Builder timeSteps(int timeSteps) { this.timeSteps = timeSteps; return this; }

        /**
         * Execution time ms builder.
         *
         * @param executionTimeMs the execution time ms
         * @return the builder
         */
        public Builder executionTimeMs(long executionTimeMs) { this.executionTimeMs = executionTimeMs; return this; }

        /**
         * Report path builder.
         *
         * @param reportPath the report path
         * @return the builder
         */
        public Builder reportPath(String reportPath) { this.reportPath = reportPath; return this; }

        /**
         * Report content builder.
         *
         * @param reportContent the report content
         * @return the builder
         */
        public Builder reportContent(String reportContent) { this.reportContent = reportContent; return this; }

        /**
         * Build simulation result.
         *
         * @return the simulation result
         */
        public SimulationResult build() {
            return new SimulationResult(this);
        }
    }
}