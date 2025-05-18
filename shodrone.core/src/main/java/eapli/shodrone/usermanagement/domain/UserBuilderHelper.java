package eapli.shodrone.usermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import eapli.framework.util.Utility;

/**
 * The type User builder helper.
 *
 * @author Paulo Gandra de Sousa 27/05/2019
 */
@Utility
public class UserBuilderHelper {
	private UserBuilderHelper() {
		// ensure utility
	}

    /**
     * Builder system user builder.
     *
     * @return the system user builder
     */
    public static SystemUserBuilder builder() {
		return new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder());
	}

}
