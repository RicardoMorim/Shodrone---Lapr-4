package eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;

/**
 * A factory for User entities.
 *
 * This class demonstrates the use of the factory (DDD) pattern using a fluent
 * interface. It acts as a Builder (GoF).
 *
 * @author Jorge Santos ajs@isep.ipp.pt 02/04/2016
 */
public class ShodroneUserBuilder implements DomainFactory<ShodroneUser> {

	private SystemUser systemUser;
	private MecanographicNumber mecanographicNumber;

	public ShodroneUserBuilder withSystemUser(final SystemUser systemUser) {
		this.systemUser = systemUser;
		return this;
	}

	public ShodroneUserBuilder withMecanographicNumber(final MecanographicNumber mecanographicNumber) {
		this.mecanographicNumber = mecanographicNumber;
		return this;
	}

	public ShodroneUserBuilder withMecanographicNumber(final String mecanographicNumber) {
		this.mecanographicNumber = new MecanographicNumber(mecanographicNumber);
		return this;
	}

	@Override
	public ShodroneUser build() {
		// since the factory knows that all the parts are needed it could throw
		// an exception. however, we will leave that to the constructor
		return new ShodroneUser(this.systemUser, this.mecanographicNumber);
	}
}
