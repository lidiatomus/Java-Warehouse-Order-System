package bll.validators;

/**
 * This class validates the quantity of an order.
 * The quantity must be greater than or equal to 1.
 */

public class OrderQuantityValidator implements Validator<Integer> {
    private static final int MIN_QUANTITY = 1;

    /**
     * Validates the quantity of an order.
     * @param quantity the quantity to validate
     * @throws IllegalArgumentException if the quantity is less than 1
     */
    @Override
    public void validate(Integer quantity) {
        if (quantity == null || quantity < MIN_QUANTITY) {
            throw new IllegalArgumentException("Quantity must be greater than or equal to " + MIN_QUANTITY);
        }
    }
}
