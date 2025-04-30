package eapli.shodrone.infrastructure.bootstrapers.demo;

import java.util.HashSet;
import java.util.Set;

import eapli.shodrone.infrastructure.bootstrapers.UsersBootstrapperBase;
import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * @author Paulo Gandra Sousa
 */
public class BackofficeUsersBootstrapper extends UsersBootstrapperBase implements Action {

    @SuppressWarnings("squid:S2068")
    private static final String PASSWORD1 = "Password1";

    @Override
    public boolean execute() {
//        registerCashier("cashier", PASSWORD1, "Johny", "Cash", "johny.doe@emai.l.com");
//        registerKitchenManager("kitchen", PASSWORD1, "Oven", "Stove", "Oven.and.stove@emai.l.com");
//        registerMenuManager("chef", PASSWORD1, "Master", "Chef", "master.chef@emai.l.com");

        registerPowerManager("power" , "power", "Ricardo", "Morim", "ric@gmail.com");
        registerAdmin("admin", "admin", "Gonca", "Fernandes", "gonc@gmail.com");
        return true;
    }


    private void registerAdmin(final String username, final String password,
                                      final String firstName, final String lastName, final String email) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.ADMIN);

        registerUser(username, password, firstName, lastName, email, roles);
    }

    private void registerPowerManager(final String username, final String password,
            final String firstName, final String lastName, final String email) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.POWER_USER);

        registerUser(username, password, firstName, lastName, email, roles);
    }
}
