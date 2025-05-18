package eapli.backoffice.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.visitor.Visitor;
import eapli.shodrone.usermanagement.application.ActivateDeactivateUserController;

/**
 * UI for activating or deactivating a user.
 */
public class ActivateDeactivateUserUI extends AbstractUI {

    private final ActivateDeactivateUserController theController = new ActivateDeactivateUserController();


    @Override
    protected boolean doShow() {

        final SelectWidget<SystemUser> selector = new SelectWidget<>("Select a User to Change Status:",
                buildUserOptions(), new SystemUserPrinter());

        selector.show();
        final SystemUser selectedUser = selector.selectedElement();

        if (selectedUser == null) {
            System.out.println("No user selected. Operation cancelled.");
            return false;
        }

        try {
            if (selectedUser.isActive()) {
                if (Console.readBoolean("User is currently ACTIVE. Do you want to DEACTIVATE this user? (y/n)")) {
                    final SystemUser deactivatedUser = theController.deactivateUser(selectedUser);
                    System.out.printf("User '%s' has been DEACTIVATED%n", deactivatedUser.username());
                } else {
                    System.out.println("Operation cancelled.");
                }
            } else {
                if (Console.readBoolean("User is currently INACTIVE. Do you want to ACTIVATE this user? (y/n)")) {
                    final SystemUser activatedUser = theController.activateUser(selectedUser);
                    System.out.printf("User '%s' has been ACTIVATED%n", activatedUser.username());
                } else {
                    System.out.println("Operation cancelled.");
                }
            }
            return true;
        } catch (ConcurrencyException ex) {
            System.out.println(
                    "WARNING: It seems this user has been modified by another user. Please try again.");
        } catch (IllegalStateException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        }
        return false;
    }

    private Iterable<SystemUser> buildUserOptions() {
        // Ask user which type of users to list
        System.out.println("\nView options:");
        System.out.println("1. All users");
        System.out.println("2. Only active users");
        System.out.println("3. Only inactive users");

        final int option = Console.readInteger("Option");

        switch (option) {
            case 1:
                return theController.allUsers();
            case 2:
                return theController.activatedUsers();
            case 3:
                return theController.deactivatedUsers();
            default:
                System.out.println("Invalid option. Showing all users.");
                return theController.allUsers();
        }
    }

    @Override
    public String headline() {
        return "Enable/Disable Back-Office User";
    }

    /**
     * Inner class to format SystemUser for display in the selector widget.
     */
    public class SystemUserPrinter implements Visitor<SystemUser> {
        @Override
        public void visit(final SystemUser user) {
            System.out.printf("%s (%s) - %s%n",
                    user.username(),
                    user.name().toString(),
                    user.isActive() ? "ACTIVE" : "INACTIVE");
        }
    }
}