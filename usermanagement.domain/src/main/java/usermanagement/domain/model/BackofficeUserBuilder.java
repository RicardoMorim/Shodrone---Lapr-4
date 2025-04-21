package usermanagement.domain.model;


import eapli.framework.domain.model.DomainFactory;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;


public class BackofficeUserBuilder implements DomainFactory<CafeteriaUser> {

    private SystemUser systemUser;
    private MecanographicNumber mecanographicNumber;

    public BackofficeUserBuilder() {
        // empty
    }

    public BackofficeUserBuilder withSystemUser(final SystemUser systemUser) {
        this.systemUser = systemUser;
        return this;
    }


    public BackofficeUserBuilder withMecanographicNumber(
            final MecanographicNumber mecanographicNumber) {
        this.mecanographicNumber = mecanographicNumber;
        return this;
    }

    public BackofficeUserBuilder withMecanographicNumber(final String mecanographicNumber) {
        this.mecanographicNumber = MecanographicNumber.valueOf(mecanographicNumber);
        return this;
    }

    @Override
    public CafeteriaUser build() {
        // since the factory knows that all the parts are needed it could throw
        // an exception. however, we will leave that to the constructor
        return new CafeteriaUser(systemUser, mecanographicNumber);
    }
}
