package bll.validators;
/**
 * Validator for Client Phone Number.
 * Validates that the phone number is a numeric string of length between 10 and 15,
 * optionally starting with a '+' sign.
 */
public class ClientPhoneValidator implements Validator<String> {
    private static final String PHONE_PATTERN = "^\\+?[0-9]{10,15}$";

    /**
     * Validates the phone number.
     * @param phoneNumber the phone number to validate
     * @throws IllegalArgumentException if the phone number is not valid
     */
    @Override
    public void validate(String phoneNumber) {
        if (!phoneNumber.matches(PHONE_PATTERN)) {
            throw new IllegalArgumentException("Phone number is not valid!");
        }
    }
}
