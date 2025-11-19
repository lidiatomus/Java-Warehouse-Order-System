package bll.validators;
/**
 * Validator for Client CIF (Tax Identification Number).
 * Validates that the CIF is a numeric string of length between 2 and 10.
 */
public class ClientCifValidator implements Validator<String> {
    private static final String CIF_PATTERN = "^[0-9]{2,10}$";

    /**
     * Validates the CIF.
     * @param cif the CIF to validate
     * @throws IllegalArgumentException if the CIF is not valid
     */

    @Override
    public void validate(String cif) {
        if (!cif.matches(CIF_PATTERN)) {
            throw new IllegalArgumentException("CIF is not valid!");
        }
    }
}
