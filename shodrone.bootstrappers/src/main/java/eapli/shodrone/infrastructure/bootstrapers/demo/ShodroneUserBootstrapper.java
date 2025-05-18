package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.infrastructure.bootstrapers.TestDataConstants;
import eapli.shodrone.myshodrone.application.SignupController;
import eapli.shodrone.shodroneusermanagement.application.AcceptRefuseSignupFactory;
import eapli.shodrone.shodroneusermanagement.application.AcceptRefuseSignupRequestController;
import eapli.shodrone.shodroneusermanagement.domain.SignupRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


/**
 * The type Shodrone user bootstrapper.
 */
public class ShodroneUserBootstrapper implements Action {
	private static final Logger LOGGER = LogManager.getLogger(ShodroneUserBootstrapper.class);

	private final SignupController signupController = new SignupController();
	private final AcceptRefuseSignupRequestController acceptController = AcceptRefuseSignupFactory.build();

	@Override
	public boolean execute() {
		// signup a couple of users and accept them so they can be used imediately in
		// the User app
		signupAndApprove(TestDataConstants.USER_TEST1, TestDataConstants.PASSWORD1, "John", "Smith", "john@smith.com",
				TestDataConstants.DEFAULT_PHONE);
		signupAndApprove(TestDataConstants.USER_TEST2, TestDataConstants.PASSWORD1, "Mary", "Smith", "mary@smith.com",
				TestDataConstants.DEFAULT_PHONE);
		// make a bunch of signups but leave them for approval so the backoffice user
		// will aprove them
		signup("isep111", TestDataConstants.PASSWORD1, "John", "Smith One", "john1@smith.com", "+351912345678");
		signup("isep222", TestDataConstants.PASSWORD1, "Mary", "Smith Two", "mary2@smith.com", "+351912341234");
		signup("isep333", TestDataConstants.PASSWORD1, "Mary", "Smith Three", "mary3@smith.com", "+351923429876");

		return true;
	}

	private SignupRequest signup(final String username, final String password, final String firstName,
								 final String lastName, final String email, final String phone) {
		return doSignupAndApprove(username, password, firstName, lastName, email, phone, false);
	}

	private SignupRequest signupAndApprove(final String username, final String password, final String firstName,
			final String lastName, final String email, final String phone) {
		return doSignupAndApprove(username, password, firstName, lastName, email, phone, true);
	}

	private SignupRequest doSignupAndApprove(final String username, final String password, final String firstName,
			final String lastName, final String email, final String phone, boolean approve) {
		SignupRequest request = null;
		try {
			request = signupController.signup(username, password, firstName, lastName, email, phone);
			if (approve) {
				acceptController.acceptSignupRequest(request);
			}
		} catch (final ConcurrencyException | IntegrityViolationException e) {
			// ignoring exception. assuming it is just a primary key violation
			// due to the tentative of inserting a duplicated user
			LOGGER.warn("Assuming {} already exists (activate trace log for details)", username);
			LOGGER.trace("Assuming existing record", e);
		}
		return request;
	}
}
