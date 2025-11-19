package bll.validators;

/**
 * Validator for Client CNP (Personal Identification Number).
 * Validates that the CNP is a numeric string of length 13.
 */

public class ClientCnpValidator implements Validator<String> {
    private static final String CNP_PATTERN = "^[0-9]{13}$";

    /**
     * Validates the CNP.
     * @param cnp the CNP to validate
     * @throws IllegalArgumentException if the CNP is not valid
     */

    @Override
    public void validate(String cnp) {
        if (!cnp.matches(CNP_PATTERN)) {
            throw new IllegalArgumentException("CNP is not valid!");
        }
    }
}
