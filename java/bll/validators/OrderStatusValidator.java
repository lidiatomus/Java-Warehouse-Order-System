package bll.validators;

/**
 * This class validates the status of an order.
 * The expected statuses are "Pending", "Shipped", "Delivered", or "Cancelled".
 */

public class OrderStatusValidator implements Validator<String> {
    private static final String[] VALID_STATUSES = {"Pending", "Shipped", "Delivered", "Cancelled"};

    /**
     * Validates the status of an order.
     * @param status the status to validate
     * @throws IllegalArgumentException if the status is not valid
     */
    @Override
    public void validate(String status) {
        for (String validStatus : VALID_STATUSES) {
            if (validStatus.equalsIgnoreCase(status)) {
                return;
            }
        }
        throw new IllegalArgumentException("Order status is not valid!");
    }
}
