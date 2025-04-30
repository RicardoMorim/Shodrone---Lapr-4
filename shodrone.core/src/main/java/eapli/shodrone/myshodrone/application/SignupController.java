package eapli.shodrone.myshodrone.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.SignupRequest;
import eapli.shodrone.shodroneusermanagement.domain.SignupRequestBuilder;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;

import java.util.Calendar;

@UseCaseController
public class SignupController {

    private final SignupRequestRepository signupRequestRepository = PersistenceContext.repositories().signupRequests();

    public SignupRequest signup(final String username, final String password, final String firstName,
                                final String lastName, final String email, final String mecanographicNumber, final Calendar createdOn) {

        // there is no need for authorisation check in this method as even
        // unauthenticated users may request a signup

        final SignupRequestBuilder signupRequestBuilder = new SignupRequestBuilder(new ShodronePasswordPolicy(),
                new PlainTextEncoder());

        signupRequestBuilder.withUsername(username).withPassword(password).withName(firstName, lastName)
                .withEmail(email).createdOn(createdOn).withMecanographicNumber(mecanographicNumber);

        final SignupRequest newSignupRequest = signupRequestBuilder.build();
        return this.signupRequestRepository.save(newSignupRequest);
    }

    public SignupRequest signup(final String username, final String password, final String firstName,
                                final String lastName, final String email, final String mecanographicNumber) {

        return signup(username, password, firstName, lastName, email, mecanographicNumber, CurrentTimeCalendars.now());
    }
}
