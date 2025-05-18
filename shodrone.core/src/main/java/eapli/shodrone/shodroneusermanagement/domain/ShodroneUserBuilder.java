package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.usermanagement.domain.PhoneNumber;

/**
 * A factory for User entities.
 * <p>
 * This class demonstrates the use of the factory (DDD) pattern using a fluent
 * interface. It acts as a Builder (GoF).
 *
 * @author Jorge Santos ajs@isep.ipp.pt 02/04/2016
 */
public class ShodroneUserBuilder implements DomainFactory<ShodroneUser> {

	private SystemUser systemUser;
	private PhoneNumber phoneNumber;

    /**
     * With system user shodrone user builder.
     *
     * @param systemUser the system user
     * @return the shodrone user builder
     */
    public ShodroneUserBuilder withSystemUser(final SystemUser systemUser) {
		this.systemUser = systemUser;
		return this;
	}


    /**
     * With phone number shodrone user builder.
     *
     * @param phoneNumber the phone number
     * @return the shodrone user builder
     */
    public ShodroneUserBuilder withPhoneNumber(final PhoneNumber phoneNumber) {
		this.phoneNumber = phoneNumber;
		return this;
	}

    /**
     * With phone number shodrone user builder.
     *
     * @param phoneNumberString the phone number string
     * @return the shodrone user builder
     */
    public ShodroneUserBuilder withPhoneNumber(final String phoneNumberString) {
		this.phoneNumber = PhoneNumber.valueOf(phoneNumberString);
		return this;
	}

	@Override
	public ShodroneUser build() {
		// The ShodroneUser constructor will handle Preconditions.noneNull for systemUser and mecanographicNumber
		return new ShodroneUser(this.systemUser, this.phoneNumber);
	}
}
