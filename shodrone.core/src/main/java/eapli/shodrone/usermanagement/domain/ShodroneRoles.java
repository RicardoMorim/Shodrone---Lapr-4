package eapli.shodrone.usermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.Role;

/**
 * @author Paulo Gandra Sousa
 *
 */

public class ShodroneRoles {

    public static final Role ADMIN = Role.valueOf("ADMIN");

    public static final Role POWER_USER = Role.valueOf("POWER USER");

    public static final Role CRM_MANAGER = Role.valueOf("CRM MANAGER");

    public static final Role CRM_COLLABORATOR = Role.valueOf("CRM COLLABORATOR");

    public static final Role SHOW_DESIGNER = Role.valueOf("SHOW DESIGNER");

    public static final Role DRONE_TECH = Role.valueOf("DRONE TECH");

    public static final Role Customer = Role.valueOf("CUSTOMER");

    public static Role[] nonUserValues() {
        return new Role[]{ADMIN, CRM_MANAGER, CRM_COLLABORATOR, SHOW_DESIGNER, DRONE_TECH};
    }

    public boolean isCustomer(Role role) {
        return role.equals(Customer);
    }
}