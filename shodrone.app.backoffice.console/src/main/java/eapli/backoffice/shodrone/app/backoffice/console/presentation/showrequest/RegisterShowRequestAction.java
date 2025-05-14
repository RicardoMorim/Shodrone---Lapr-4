package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;


import eapli.framework.actions.Action;

/**
 * Action class responsible for initiating the Register Show Request UI.
 * This class is typically invoked from a menu item.
 */
public class RegisterShowRequestAction implements Action {

    /**
     * Executes the action by creating and showing the RegisterShowRequestUI.
     *
     * @return true if the UI's show method returns true (typically indicating success or continuation), false otherwise.
     */
    @Override
    public boolean execute() {
        // Creates a new instance of the UI and calls its show() method to start the interaction.
        return new RegisterShowRequestUI().show();
    }
}