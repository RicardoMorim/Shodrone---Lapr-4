package console.presentation.tests;

import eapli.framework.presentation.console.AbstractUI;

import java.util.Scanner;

/**
 * The type Run test ui.
 */
public class RunTestUI extends AbstractUI {

    @Override
    protected boolean doShow() {
        return false;
    }

    @Override
    public String headline() {
        return "Executar Teste de Drone (US378)";
    }
}