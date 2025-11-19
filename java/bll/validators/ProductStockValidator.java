package bll.validators;

/**
 * This class validates the stock of a product.
 * The stock must be a non-negative integer.
 */

public class ProductStockValidator implements Validator<Integer> {
    /**
     * Validates the stock of a product.
     * @param stock the stock to validate
     * @throws IllegalArgumentException if the stock is negative
     */
    @Override
    public void validate(Integer stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
    }
}

