package eapli.backoffice.shodrone.app.backoffice.console.presentation.dronealaysisdslplugin;

import eapli.framework.actions.Action;

/**
 * Action class responsible for initiating the Test Drone DSL Plugin UI.
 * This class is typically invoked from a menu item.
 */
public class TestDroneDSLPluginAction implements Action {

    /**
     * Executes the action by creating and showing the TestDroneDSLPluginUI.
     *
     * @return true if the UI's show method returns true (typically indicating success or continuation), false otherwise.
     */
    @Override
    public boolean execute() {
        return new TestDroneDSLPluginUI().show();
    }
}