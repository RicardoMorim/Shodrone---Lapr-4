package console.presentation.tests;

import console.application.ShowTestController;
import console.application.ShowToCSVConverter;
import console.application.SimulationClient;
import console.domain.SimulationResult;
import console.presentation.DTOPrinter;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.show.domain.Show;

import java.util.List;
import java.util.ArrayList;

/**
 * UI for testing shows in the simulation environment (US376).
 * Allows Drone Techs to select accepted shows and run them in the C simulation engine.
 */
public class ShowTestLauncherUI extends AbstractUI {
    
    private final ShowTestController controller = new ShowTestController();
    private final ShowToCSVConverter csvConverter = new ShowToCSVConverter();
    private final SimulationClient simulationClient = new SimulationClient();
    
    @Override
    protected boolean doShow() {
        try {
            // 1. List available shows for testing
            System.out.println("🔍 Loading available shows for testing...");
            Iterable<Show> availableShows = controller.listTestableShows();
            
            List<Show> showList = new ArrayList<>();
            availableShows.forEach(showList::add);
            
            if (showList.isEmpty()) {
                System.out.println("❌ No shows available for testing.");
                System.out.println("💡 Shows must be from ACCEPTED proposals and have generated DSL.");
                return false;
            }
            
            // 2. Display and select show
            Show selectedShow = selectShow(showList);
            if (selectedShow == null) {
                System.out.println("No show selected. Operation cancelled.");
                return false;
            }
            
            // 3. Display show details for confirmation
            displayShowDetails(selectedShow);
            
            boolean confirm = Console.readBoolean("🚀 Start simulation for this show? (y/n): ");
            if (!confirm) {
                System.out.println("Simulation cancelled.");
                return false;
            }
            
            // 4. Convert show to CSV format
            System.out.println("\n🔄 Converting show data to simulation format...");
            String csvData = csvConverter.convertShowToCSV(selectedShow);
            
            // 5. Connect to C simulation and run test
            System.out.println("🔗 Connecting to simulation engine...");
            SimulationResult result = simulationClient.runSimulation(csvData, selectedShow.getTotalDroneCount());
            
            // 6. Display results
            displaySimulationResults(result, selectedShow);
            
            return true;
            
        } catch (Exception e) {
            System.out.println("❌ Error during simulation: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    private Show selectShow(List<Show> shows) {
        System.out.println("\n" + "=".repeat(100));
        System.out.println("🎪 AVAILABLE SHOWS FOR TESTING");
        System.out.println("=".repeat(100));
        ShowPrinter printer = new ShowPrinter();

        final SelectWidget<Show> selector = new SelectWidget<>(
            "Select a show to test:",
            shows,
            printer::print
        );
        
        selector.show();
        return selector.selectedElement();
    }
    
    private void displayShowDetails(Show show) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🎭 SHOW DETAILS");
        System.out.println("=".repeat(60));
        System.out.println("Show ID: " + show.identity());
        System.out.println("Description: " + show.getShowDescription().toString());
        System.out.println("Location: " + show.location());
        System.out.println("Date & Time: " + show.getShowTime().dateTime());
        System.out.println("Duration: " + show.getDuration().minutes() + " minutes");
        System.out.println("Total Drones: " + show.getTotalDroneCount());
        System.out.println("Originating Proposal ID: " + show.getOriginatingProposal().identity());
        
        // Display figures from the originating proposal
        if (show.getOriginatingProposal().getFigures().isEmpty()) {
            System.out.println("⚠️  No figures found in proposal!");
        } else {
            System.out.println("\nFigures to simulate:");
            show.getOriginatingProposal().getFigures().stream()
                .sorted((f1, f2) -> Integer.compare(f1.getPosition(), f2.getPosition()))
                .forEach(figure -> {
                    System.out.printf("  %d. %s (%s)%n", 
                        figure.getPosition(),
                        figure.getFigure().code(),
                        figure.getFigure().description());
                });
        }
        System.out.println("=".repeat(60));
    }
    
    private void displaySimulationResults(SimulationResult result, Show show) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🎯 SIMULATION RESULTS");
        System.out.println("=".repeat(80));
        
        if (result.isSuccess()) {
            System.out.println("✅ Simulation completed successfully!");
            System.out.println("📊 Statistics:");
            System.out.println("   • Show ID: " + show.identity());
            System.out.println("   • Simulation Duration: " + result.getExecutionTimeMs() + "ms");
            System.out.println("   • Collisions: " + result.getCollisionCount());
            System.out.println("   • Warnings: " + result.getWarningCount());
            System.out.println("   • Drones Simulated: " + result.getDroneCount());
            System.out.println("   • Time Steps: " + result.getTimeSteps());
            
            if (result.getCollisionCount() > 0) {
                System.out.println("\n⚠️  COLLISION WARNINGS:");
                result.getCollisionDetails().forEach(collision ->
                    System.out.println("   • " + collision));
            }
            
            if (result.getWarningCount() > 0) {
                System.out.println("\n⚠️  PROXIMITY WARNINGS:");
                result.getWarningDetails().forEach(warning ->
                    System.out.println("   • " + warning));
            }
            
        } else {
            System.out.println("❌ Simulation failed!");
            System.out.println("Error: " + result.getErrorMessage());
        }
        
        if (result.getReportPath() != null) {
            System.out.println("\n📄 Detailed report saved to: " + result.getReportPath());
        }
        
        System.out.println("=".repeat(80));
    }
    
    @Override
    public String headline() {
        return "Test Show in Simulation (US376)";
    }
    
    /**
     * Printer for Show objects in the selection widget
     */
    private static class ShowPrinter implements DTOPrinter<Show> {
        @Override
        public void print(Show show) {
            System.out.printf("ID: %d | %s | %s | Drones: %d | Duration: %d min | Figures: %d\n",
                show.identity(),
                show.getShowDescription().toString(),
                show.getShowTime().dateTime().toLocalDate(),
                show.getTotalDroneCount(),
                show.getDuration().minutes(),
                show.getOriginatingProposal().getFigures().size());
        }
    }
}