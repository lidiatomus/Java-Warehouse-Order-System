package bll.validators;

/**
 * This class validates the payment method of an order.
 * The expected payment methods are "Cash" or "Card".
 */

public class OrderPaymentMethodValidator implements Validator<String> {
    private static final String PAYMENT_METHOD_PATTERN = "^(Cash|Card)$";

    /**
     * Validates the payment method of an order.
     * @param paymentMethod the payment method to validate
     * @throws IllegalArgumentException if the payment method is not valid
     */

    @Override
    public void validate(String paymentMethod) {
        if (!paymentMethod.matches(PAYMENT_METHOD_PATTERN)) {
            throw new IllegalArgumentException("Payment method is not valid!");
        }
    }
}
