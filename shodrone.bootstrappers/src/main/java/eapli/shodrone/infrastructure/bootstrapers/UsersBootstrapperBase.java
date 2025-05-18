/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and
 * associated documentation files (the "Software"), to deal in the Software
 * without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish,
 * distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom
 * the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR
 * PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE
 * FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 * OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package eapli.shodrone.infrastructure.bootstrapers;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.shodrone.usermanagement.application.AddUserController;
import eapli.shodrone.usermanagement.application.ListUsersController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Calendar;
import java.util.Set;

/**
 * The type Users bootstrapper base.
 */
public class UsersBootstrapperBase {
    private static final Logger LOGGER = LogManager.getLogger(UsersBootstrapperBase.class);

    private final AddUserController userController = new AddUserController();
    private final ListUsersController listUserController = new ListUsersController();

    /**
     * Instantiates a new Users bootstrapper base.
     */
    public UsersBootstrapperBase() {
        super();
    }

    /**
     * Registers a "normal" user who will have both a SystemUser and a ShodroneUser.
     *
     * @param username       the username
     * @param password       the password
     * @param firstName      the first name
     * @param lastName       the last name
     * @param email          the email
     * @param roles          the roles
     * @param phoneNumberStr The phone number for the ShodroneUser
     * @return the system user
     */
    protected SystemUser registerUser(final String username, final String password, final String firstName,
                                      final String lastName, final String email, final Set<Role> roles, final String phoneNumberStr) { // Added phoneNumberStr
        SystemUser u = null;
        try {
            Calendar createdOn = CurrentTimeCalendars.now();
            // Call the version of addUser that includes phone number and creates ShodroneUser
            u = userController.addUser(username, password, firstName, lastName, email, roles, phoneNumberStr, createdOn);
            LOGGER.debug("»»» {} (SystemUser and ShodroneUser with phone {})", username, phoneNumberStr);
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            // assuming it is just a primary key violation due to the tentative
            // of inserting a duplicated user. let's just lookup that user
            u = listUserController.find(Username.valueOf(username)).orElseThrow(() -> e);
        } catch (final RuntimeException e) {
            // Catch potential failure during ShodroneUser creation part
            LOGGER.error("Error registering user {} fully (SystemUser might be created, ShodroneUser part failed): {}", username, e.getMessage());
            // Attempt to find if SystemUser was created anyway
            u = listUserController.find(Username.valueOf(username)).orElse(null);
            if (u == null) {
                // If SystemUser also not found or error is critical, re-throw or handle as per policy
                throw e;
            }
        }
        return u;
    }

    /**
     * Registers a SystemUser only, typically for customer representatives who don't have a ShodroneUser.
     *
     * @param username  the username
     * @param password  the password
     * @param firstName the first name
     * @param lastName  the last name
     * @param email     the email
     * @param roles     the roles
     * @return the system user
     */
    protected SystemUser registerSystemUserOnly(final String username, final String password, final String firstName,
                                                final String lastName, final String email, final Set<Role> roles) {
        SystemUser u = null;
        try {
            // Call a version of addUser that ONLY creates SystemUser.
            // This might be one of the @Deprecated methods in AddUserController,
            // or you might need to ensure such a method exists or call userSvc.registerNewUser directly.
            // For now, assuming a deprecated method is acceptable for this specific case.
            u = userController.addUser(username, password, firstName, lastName, email, roles);
            LOGGER.debug("»»» {} (SystemUser only)", username);
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            u = listUserController.find(Username.valueOf(username)).orElseThrow(() -> e);
        }
        return u;
    }
}
