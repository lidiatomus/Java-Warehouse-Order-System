package bll.validators;

/**
 * This class validates the price of a product.
 * The price must be greater than 0.
 */

public class ProductPriceValidator implements Validator<Double> {

    /**
     * Validates the price of a product.
     * @param price the price to validate
     * @throws IllegalArgumentException if the price is less than or equal to 0
     */

    @Override
    public void validate(Double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
    }
}
