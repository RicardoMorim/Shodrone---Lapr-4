package eapli.shodrone.usermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.Role;

/**
 * The type Shodrone roles.
 *
 * @author Paulo Gandra Sousa
 */
public class ShodroneRoles {

    /**
     * The constant ADMIN.
     */
    public static final Role ADMIN = Role.valueOf("ADMIN");

    /**
     * The constant POWER_USER.
     */
    public static final Role POWER_USER = Role.valueOf("POWER USER");

    /**
     * The constant CRM_MANAGER.
     */
    public static final Role CRM_MANAGER = Role.valueOf("CRM MANAGER");

    /**
     * The constant CRM_COLLABORATOR.
     */
    public static final Role CRM_COLLABORATOR = Role.valueOf("CRM COLLABORATOR");

    /**
     * The constant SHOW_DESIGNER.
     */
    public static final Role SHOW_DESIGNER = Role.valueOf("SHOW DESIGNER");

    /**
     * The constant DRONE_TECH.
     */
    public static final Role DRONE_TECH = Role.valueOf("DRONE TECH");

    /**
     * The constant Customer.
     */
    public static final Role Customer = Role.valueOf("CUSTOMER");

    /**
     * Non user values role [ ].
     *
     * @return the role [ ]
     */
    public static Role[] nonUserValues() {
        return new Role[]{ADMIN, CRM_MANAGER, CRM_COLLABORATOR, SHOW_DESIGNER, DRONE_TECH};
    }

    /**
     * Is customer boolean.
     *
     * @param role the role
     * @return the boolean
     */
    public boolean isCustomer(Role role) {
        return role.equals(Customer);
    }
}