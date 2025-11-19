package bll.validators;

/**
 * This class validates the date format of an order.
 * The expected format is YYYY-MM-DD.
 */

public class OrderDateValidator implements Validator<String> {
    private static final String DATE_PATTERN = "^\\d{4}-\\d{2}-\\d{2}$";

    /**
     * Validates the date format of an order.
     * @param date the date to validate
     * @throws IllegalArgumentException if the date is not in the expected format
     */
    @Override
    public void validate(String date) {
        if (!date.matches(DATE_PATTERN)) {
            throw new IllegalArgumentException("Date is not valid!");
        }
    }
}
