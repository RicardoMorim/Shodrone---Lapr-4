package eapli.backoffice.shodrone.app.backoffice.console.presentation.figureanalysisdslplugin;


import eapli.framework.actions.Action;

/**
 * The type Test dsl plugin action.
 */
public class TestDSLPluginAction implements Action {

    @Override
    public boolean execute() {
        return new TestDSLPluginUI().show();
    }
}
