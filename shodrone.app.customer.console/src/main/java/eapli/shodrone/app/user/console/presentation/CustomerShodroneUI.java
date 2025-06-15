package eapli.shodrone.app.user.console.presentation;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.AbstractUI;


/**
 * The type Customer shodrone ui.
 *
 * @author mcn
 */
@SuppressWarnings("squid:S106")
public abstract class CustomerShodroneUI extends AbstractUI {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    @Override
    public String headline() {

        return authz.session().map(s -> "Base [ @" + s.authenticatedUser().identity() + " ] ")
                .orElse("Base [ ==Customer== ]");
    }

    @Override
    protected void drawFormTitle(final String title) {
        final String titleBorder = BORDER.substring(0, 2) + " " + title;
        System.out.println(titleBorder);
        drawFormBorder();
    }
}

