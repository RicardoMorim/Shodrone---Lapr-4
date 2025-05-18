package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Name;
import eapli.framework.infrastructure.authz.domain.model.Password;
import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Calendar;

/**
 * A factory for Signup Requests.
 * <p>
 * This class demonstrates the use of the factory (DDD) pattern using a fluent
 * interface. it acts as a Builder (GoF).
 *
 * @author Jorge Santos ajs@isep.ipp.pt 02/04/2016
 */
@SuppressWarnings("squid:S106")
public class SignupRequestBuilder implements DomainFactory<SignupRequest> {

	private final PasswordPolicy policy;
	private final PasswordEncoder encoder;

	private String username;
	private Password password;
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
	private Calendar createdOn;

    /**
     * Instantiates a new Signup request builder.
     *
     * @param policy  the policy
     * @param encoder the encoder
     */
    public SignupRequestBuilder(final PasswordPolicy policy, final PasswordEncoder encoder) {
		this.policy = policy;
		this.encoder = encoder;
	}

    /**
     * With data signup request builder.
     *
     * @param username    the username
     * @param rawPassword the raw password
     * @param email       the email
     * @param number      the number
     * @return the signup request builder
     */
    public SignupRequestBuilder withData(final String username, final String rawPassword, final String email,
			final String number) {
		withUsername(username);
		withPassword(rawPassword);
		withEmail(email);
		withPhoneNumber(number);
		return this;
	}

    /**
     * With username signup request builder.
     *
     * @param username the username
     * @return the signup request builder
     */
    public SignupRequestBuilder withUsername(final String username) {
		this.username = username;
		return this;
	}

    /**
     * With password signup request builder.
     *
     * @param rawPassword the raw password
     * @return the signup request builder
     */
    public SignupRequestBuilder withPassword(final String rawPassword) {
		password = Password.encodedAndValid(rawPassword, policy, encoder).orElseThrow(IllegalArgumentException::new);
		return this;
	}

    /**
     * With name signup request builder.
     *
     * @param firstName the first name
     * @param lastName  the last name
     * @return the signup request builder
     */
    public SignupRequestBuilder withName(final String firstName, final String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
		return this;
	}

    /**
     * With email signup request builder.
     *
     * @param email the email
     * @return the signup request builder
     */
    public SignupRequestBuilder withEmail(final String email) {
		this.email = email;
		return this;
	}

    /**
     * With phone number signup request builder.
     *
     * @param mecanographicNumber the mecanographic number
     * @return the signup request builder
     */
    public SignupRequestBuilder withPhoneNumber(final String mecanographicNumber) {
		this.phoneNumber = mecanographicNumber;
		return this;
	}

    /**
     * Created on signup request builder.
     *
     * @param createdOn the created on
     * @return the signup request builder
     */
    public SignupRequestBuilder createdOn(final Calendar createdOn) {
		this.createdOn = createdOn;
		return this;
	}

	@Override
	public SignupRequest build() {
		// since the factory knows that all the parts are needed it could throw
		// an exception. however, we will leave that to the constructor
		if (createdOn != null) {
			createdOn = CurrentTimeCalendars.now();
		}
		return new SignupRequest(Username.valueOf(username), password, Name.valueOf(firstName, lastName),
				EmailAddress.valueOf(email), PhoneNumber.valueOf(phoneNumber), createdOn);
	}
}
