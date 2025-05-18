package eapli.shodrone.usermanagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.regex.Pattern;

/**
 * The type Phone number.
 */
@Embeddable
@EqualsAndHashCode
public class PhoneNumber implements ValueObject, Serializable {
    private static final long serialVersionUID = 1L;

    // Basic regex for international phone numbers (e.g., +351912345678, 912345678)
    // This can be adjusted for more specific national formats if needed.
    private static final Pattern VALID_PHONE_PATTERN = Pattern.compile("^(\\+?\\d{1,3})?(\\s|-)?(\\d{1,14})$");

    private String number;

    /**
     * Instantiates a new Phone number.
     */
    protected PhoneNumber() {
        // for JPA
    }

    private PhoneNumber(final String number) {
        Preconditions.nonEmpty(number, "Phone number cannot be empty.");
        Preconditions.matches(VALID_PHONE_PATTERN, number, "Invalid phone number format. Example: +351912345678 or 912345678.");
        this.number = number;
    }

    /**
     * Value of phone number.
     *
     * @param number the number
     * @return the phone number
     */
    public static PhoneNumber valueOf(final String number) {
        if (number == null || number.trim().isEmpty() || StringPredicates.isNullOrWhiteSpace(number)) {
            throw new IllegalArgumentException("Phone number cannot be null or empty.");
        }
        return new PhoneNumber(number);
    }

    @Override
    public String toString() {
        return this.number;
    }

    /**
     * Number string.
     *
     * @return the string
     */
    public String number() {
        return this.number;
    }
}