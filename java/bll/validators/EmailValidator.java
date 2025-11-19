package bll.validators;

import java.util.regex.Pattern;
/**
 * Validator for Email addresses.
 * Validates that the email address follows a standard format.
 */
public class EmailValidator implements Validator<String> {
    private static final String EMAIL_PATTERN = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

    /**
     * Validates the email address.
     * @param email the email address to validate
     * @throws IllegalArgumentException if the email address is not valid
     */
    @Override
    public void validate(String email) {
        if (email == null || !Pattern.matches(EMAIL_PATTERN, email)) {
            throw new IllegalArgumentException("Email is not valid!");
        }
    }
}
