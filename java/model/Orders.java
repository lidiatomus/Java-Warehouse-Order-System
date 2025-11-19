package model;
/**
 * Represents a customer's product order.
 * An order contains delivery information, client/product references, and status details.
 */
public class Orders {
    private int id;
    private String orderDate;
    private String deliveryDate;
    private String status;
    private String paymentMethod;
    private String deliveryAddress;
    private int clientId;
    private int productId;
    private int quantity;

    /**
     * Default constructor for the Orders class for reflection
     * */
    public Orders() {}
    /**
     * Constructs an Orders object
     *
     * @param id unique order ID
     * @param orderDate date the order was placed
     * @param deliveryDate expected delivery date
     * @param status current status of the order
     * @param paymentMethod method of payment
     * @param deliveryAddress address where the order will be delivered
     * @param clientId ID of the client who placed the order
     * @param productId ID of the product being ordered
     * @param quantity number of product units ordered
     */

    public Orders(int id, String orderDate, String deliveryDate, String status, String paymentMethod,
                  String deliveryAddress, int clientId, int productId, int quantity) {
        this.id = id;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.deliveryAddress = deliveryAddress;
        this.clientId = clientId;
        this.productId = productId;
        this.quantity = quantity;
    }

    /**
     * Constructs an Orders object, used in PlaceOrder*/
    public Orders(String orderDate, String deliveryDate, String status, String paymentMethod,
                  String deliveryAddress, int clientId, int productId, int quantity) {
        this(0, orderDate, deliveryDate, status, paymentMethod, deliveryAddress, clientId, productId, quantity);
    }

    /**Setter and getters for the attributes*/

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Returns a string representation of the order for debugging/logging.
     * @return string with all order fields
     */
    @Override
    public String toString() {
        return "Orders [id=" + id + ", orderDate=" + orderDate + ", deliveryDate=" + deliveryDate
                + ", status=" + status + ", paymentMethod=" + paymentMethod + ", deliveryAddress=" + deliveryAddress
                + ", clientId=" + clientId + ", productId=" + productId + ", quantity=" + quantity + "]";
    }
}
