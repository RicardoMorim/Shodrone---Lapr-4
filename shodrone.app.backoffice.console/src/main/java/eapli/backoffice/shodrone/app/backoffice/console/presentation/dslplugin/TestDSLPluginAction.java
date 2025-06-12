package eapli.backoffice.shodrone.app.backoffice.console.presentation.dslplugin;


import eapli.framework.actions.Action;

public class TestDSLPluginAction implements Action {

    @Override
    public boolean execute() {
        return new TestDSLPluginUI().show();
    }
}
