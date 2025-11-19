package bll;

import dao.BillDAO;
import dao.OrdersDAO;
import dao.ProductDAO;
import dao.ClientDAO;
import model.Bill;
import model.Client;
import model.Orders;
import model.Product;
import bll.validators.OrderQuantityValidator;
import bll.validators.OrderStatusValidator;
import bll.validators.OrderPaymentMethodValidator;
import bll.validators.OrderDateValidator;

import java.util.List;
/**
 * OrdersBLL is a business logic layer class that handles operations related to orders.
 * It interacts with the OrdersDAO, ProductDAO, and ClientDAO for data access and performs validation on order data.
 */

public class OrdersBLL {
    private final OrdersDAO ordersDAO;
    private final ProductDAO productDAO;
    private final ClientDAO clientDAO;

    private final OrderQuantityValidator quantityValidator;
    private final OrderStatusValidator statusValidator;
    private final OrderPaymentMethodValidator paymentValidator;
    private final OrderDateValidator dateValidator;

    /**
     * Constructor for OrdersBLL.
     * Initializes the OrdersDAO, ProductDAO, ClientDAO, and validators.
     */

    public OrdersBLL() {
        ordersDAO = new OrdersDAO();
        productDAO = new ProductDAO();
        clientDAO = new ClientDAO();

        quantityValidator = new OrderQuantityValidator();
        statusValidator = new OrderStatusValidator();
        paymentValidator = new OrderPaymentMethodValidator();
        dateValidator = new OrderDateValidator();
    }

    /**
     * Places an order after validating the order data and checking product stock.
     * It also generates a bill for the order.
     * @param order The order to be placed.
     * @return The inserted order.
     */
    public Orders placeOrder(Orders order) {
        quantityValidator.validate(order.getQuantity());
        statusValidator.validate(order.getStatus());
        paymentValidator.validate(order.getPaymentMethod());
        dateValidator.validate(order.getOrderDate());

        // Check stock
        Product product = productDAO.findById(order.getProductId());
        if (product == null) {
            throw new IllegalArgumentException("Selected product does not exist.");
        }
        if (product.getStock() < order.getQuantity()) {
            throw new IllegalArgumentException("Not enough stock available.");
        }

        // Update stock
        product.setStock(product.getStock() - order.getQuantity());
        productDAO.update(product);

        // Insert order and get real ID
        Orders insertedOrder = ordersDAO.insert(order);

        // Get client (product is already fetched above)
        Client client = clientDAO.findById(insertedOrder.getClientId());

        // Create and insert bill
        double total = product.getPrice() * insertedOrder.getQuantity();
        Bill bill = new Bill(insertedOrder.getId(), client.getName(), product.getName(), insertedOrder.getQuantity(), total);
        new BillDAO().insert(bill);

        return insertedOrder;
    }

}
