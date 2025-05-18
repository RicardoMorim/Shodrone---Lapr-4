
package eapli.backoffice.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.visitor.Visitor;

/**
 * The type System user printer.
 *
 * @author Paulo Gandra de Sousa
 */
@SuppressWarnings({ "squid:S106" })
public class SystemUserPrinter implements Visitor<SystemUser> {

    @Override
    public void visit(final SystemUser visitee) {
        System.out.printf("%-10s%-30s%-30s", visitee.username(), visitee.name().firstName(),
                visitee.name().lastName());
    }
}
