package lapr4;

import java.util.Scanner;

public class MainMenu {
    private final Scanner scanner;
    private final SocketClient client;
    private final String customerId;

    public MainMenu(SocketClient client, String customerId, Scanner scanner) {
        this.client = client;
        this.customerId = customerId;
        this.scanner = scanner;
    }

    public void mainLoop() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            System.out.print("> ");
            String option = scanner.nextLine().trim();
            switch (option) {
                /*case "1":
                    new ListShowsCommand(client, customerId).execute();
                    break;*/
                case "0":
                    System.out.println("Goodbye.");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n====================");
        System.out.println(" Shodrone Customer ");
        System.out.println("====================");
        System.out.println("1. My Shows");
        System.out.println("0. Exit");
    }
}