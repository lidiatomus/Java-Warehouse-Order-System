package model;
/**
 * Represents an immutable bill generated for an order.
 * A bill records the client, product, quantity ordered, and total price.
 * It is stored in the Log table and cannot be modified once created.
 *
 * @param orderId ID of the associated order
 * @param clientName name of the client who placed the order
 * @param productName name of the product ordered
 * @param quantity number of units ordered
 * @param totalPrice total price of the order (quantity × unit price)
 */
public record Bill(int orderId, String clientName, String productName, int quantity, double totalPrice) { }
