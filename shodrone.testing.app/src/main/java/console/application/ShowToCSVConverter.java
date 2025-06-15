package console.application;

import eapli.shodrone.show.application.GenerateShowDSLController;
import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.services.ShowDSLGeneratorServiceImpl;
import eapli.shodrone.showproposal.domain.ShowProposalFigure;
import eapli.shodrone.show.services.ShowDSLGeneratorService;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

/**
 * Converts show data to CSV format for C simulation engine.
 * Generates time-based drone positions from show DSL.
 */
public class ShowToCSVConverter {

    private final GenerateShowDSLController dslGenerator = new GenerateShowDSLController();

    /**
     * Converts a show to CSV format for simulation.
     *
     * @param show the show to convert
     * @return CSV data string
     */
    public String convertShowToCSV(Show show) {
        // 1. Generate DSL from show proposal
        String dsl = dslGenerator.generateShowDSL(show.getOriginatingProposal());

        // 2. Parse DSL and extract figure movements
        List<DronePosition> positions = parseDSLToPositions(dsl, show);

        // 3. Convert to CSV format
        return formatAsCSV(positions);
    }

    private List<DronePosition> parseDSLToPositions(String dsl, Show show) {
        List<DronePosition> positions = new ArrayList<>();

        // Calculate simulation parameters
        int totalDrones = show.getTotalDroneCount();
        int durationMinutes = show.getDuration().minutes();
        int timeStepsPerSecond = 10; // 100ms intervals
        int totalTimeSteps = durationMinutes * 60 * timeStepsPerSecond;

        // Basic simulation: distribute drones across figures
        List<ShowProposalFigure> figures = new ArrayList<>(show.getOriginatingProposal().getFigures());
        figures.sort(Comparator.comparingInt(ShowProposalFigure::getPosition));

        int dronesPerFigure = totalDrones / Math.max(1, figures.size());
        int currentDroneId = 0;

        for (ShowProposalFigure figure : figures) {
            // Assign drones to this figure
            int figureStartTime = (figure.getPosition() - 1) * (totalTimeSteps / figures.size());
            int figureDuration = totalTimeSteps / figures.size();

            for (int drone = 0; drone < dronesPerFigure && currentDroneId < totalDrones; drone++) {
                // Generate positions for this drone in this figure
                generateDronePositionsForFigure(positions, currentDroneId, figure,
                        figureStartTime, figureDuration, totalTimeSteps);
                currentDroneId++;
            }
        }

        // Handle remaining drones
        while (currentDroneId < totalDrones) {
            generateBasicDronePositions(positions, currentDroneId, totalTimeSteps);
            currentDroneId++;
        }

        return positions;
    }

    private void generateDronePositionsForFigure(List<DronePosition> positions, int droneId,
                                                 ShowProposalFigure figure, int startTime, int duration, int totalTimeSteps) {

        // Basic figure interpretation based on figure code
        String figureCode = figure.getFigure().code().toString();

        // Starting position (could be parsed from DSL)
        double baseX = (droneId % 10) * 2.0; // Spread drones horizontally
        double baseY = (droneId / 10) * 2.0; // Stack rows
        double baseZ = 5.0; // Default altitude

        for (int time = 0; time < totalTimeSteps; time++) {
            double x = baseX;
            double y = baseY;
            double z = baseZ;

            // During figure execution
            if (time >= startTime && time < startTime + duration) {
                // Apply figure-specific movements
                double progress = (double)(time - startTime) / duration;

                if (figureCode.contains("CIRCLE") || figureCode.contains("Circle")) {
                    // Circular movement
                    double angle = progress * 2 * Math.PI;
                    double radius = 10.0;
                    x = baseX + radius * Math.cos(angle);
                    y = baseY + radius * Math.sin(angle);
                    z = baseZ + 2 * Math.sin(progress * Math.PI); // Up and down

                } else if (figureCode.contains("LINE") || figureCode.contains("Line")) {
                    // Linear movement
                    x = baseX + progress * 20.0;
                    y = baseY;
                    z = baseZ + Math.sin(progress * Math.PI) * 3;

                } else if (figureCode.contains("RECTANGLE") || figureCode.contains("Rectangle")) {
                    // Rectangle formation
                    if (progress < 0.25) {
                        x = baseX + progress * 4 * 15.0;
                    } else if (progress < 0.5) {
                        x = baseX + 15.0;
                        y = baseY + (progress - 0.25) * 4 * 10.0;
                    } else if (progress < 0.75) {
                        x = baseX + 15.0 - (progress - 0.5) * 4 * 15.0;
                        y = baseY + 10.0;
                    } else {
                        x = baseX;
                        y = baseY + 10.0 - (progress - 0.75) * 4 * 10.0;
                    }
                }
            }

            positions.add(new DronePosition(time, droneId, x, y, z));
        }
    }

    private void generateBasicDronePositions(List<DronePosition> positions, int droneId, int totalTimeSteps) {
        // Generate basic holding pattern for unused drones
        double x = (droneId % 5) * 3.0;
        double y = (droneId / 5) * 3.0;
        double z = 2.0;

        for (int time = 0; time < totalTimeSteps; time++) {
            positions.add(new DronePosition(time, droneId, x, y, z));
        }
    }

    private String formatAsCSV(List<DronePosition> positions) {
        StringBuilder csv = new StringBuilder();
        csv.append("time,id,pos\n");

        for (DronePosition pos : positions) {
            csv.append(String.format("%d,%d,\"(%.2f, %.2f, %.2f)\"\n",
                    pos.time, pos.droneId, pos.x, pos.y, pos.z));
        }

        return csv.toString();
    }

    /**
     * Data class for drone positions
     */
    private static class DronePosition {
        /**
         * The Time.
         */
        final int time;
        /**
         * The Drone id.
         */
        final int droneId;
        /**
         * The X.
         */
        final double x, /**
         * The Y.
         */
        y, /**
         * The Z.
         */
        z;

        /**
         * Instantiates a new Drone position.
         *
         * @param time    the time
         * @param droneId the drone id
         * @param x       the x
         * @param y       the y
         * @param z       the z
         */
        DronePosition(int time, int droneId, double x, double y, double z) {
            this.time = time;
            this.droneId = droneId;
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }
}