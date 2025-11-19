package bll.validators;

/**
 * AddressValidator is a class that implements the Validator interface for validating addresses.
 * It checks if the address contains only valid characters (letters, numbers, spaces, commas, periods, and hyphens).
 * */

public class AdressValidator implements Validator<String> {
    private static final String ADDRESS_PATTERN = "^[A-Za-z0-9\\s,.-]+$";

    /**
     * Validates the given address.
     * @param address The address to be validated.
     * @throws IllegalArgumentException if the address is not valid.
     */

    @Override
    public void validate(String address) {
        if (!address.matches(ADDRESS_PATTERN)) {
            throw new IllegalArgumentException("Address is not valid!");
        }
    }
}
