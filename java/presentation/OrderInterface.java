package presentation;

import bll.ClientBLL;
import bll.OrdersBLL;
import bll.ProductBLL;
import model.Client;
import model.Orders;
import model.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

/**
 * OrderInterface class to create and manage orders.
 * It provides functionalities to select a client, product, and quantity,
 * and place an order. The interface is built using Swing components.
 */
public class OrderInterface extends JFrame {
    private final OrdersBLL orderBLL = new OrdersBLL();
    private final ClientBLL clientBLL = new ClientBLL();
    private final ProductBLL productBLL = new ProductBLL();

    private JComboBox<Client> clientComboBox;
    private JComboBox<Product> productComboBox;
    private JTextField quantityField;
    private JButton orderButton;

    /**
     * Constructor to initialize the OrderInterface.
     * It sets up the JFrame properties and loads the clients and products from the database.
     */
    public OrderInterface() {
        setTitle("Create Order");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Dropdowns and fields
        add(new JLabel("Select Client:"));
        clientComboBox = new JComboBox<>();
        for (Client client : clientBLL.findAllClients()) {
            clientComboBox.addItem(client);
        }
        add(clientComboBox);

        add(new JLabel("Select Product:"));
        productComboBox = new JComboBox<>();
        for (Product product : productBLL.findAllProducts()) {
            productComboBox.addItem(product);
        }
        add(productComboBox);

        add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        add(quantityField);

        addButtonRow();

        setVisible(true);
    }

    /**
     * Main method to run the OrderInterface.
     * It creates an instance of the OrderInterface class.
     */

    private void addButtonRow() {
        orderButton = new JButton("Place Order");

        orderButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                placeOrder();
            }
        });

        add(new JLabel()); // empty label for spacing
        add(orderButton);
    }

    /**
     * Method to place an order.
     * It validates the input fields and creates a new order if valid.
     */

    private void placeOrder() {
        try {
            Client selectedClient = (Client) clientComboBox.getSelectedItem();
            Product selectedProduct = (Product) productComboBox.getSelectedItem();
            int quantity = Integer.parseInt(quantityField.getText().trim());

            if (selectedClient == null || selectedProduct == null) {
                throw new IllegalArgumentException("Client and Product must be selected.");
            }

            if (selectedProduct.getStock() < quantity) {
                JOptionPane.showMessageDialog(this, "Not enough stock available!", "Stock Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create Order
            Orders newOrder = new Orders(
                    LocalDate.now().toString(),
                    LocalDate.now().plusDays(2).toString(),
                    "Pending",
                    "Card",
                    selectedClient.getAddress(),
                    selectedClient.getId(),
                    selectedProduct.getId(),
                    quantity
            );
            // i forgot to add a field for the payment method so the payment method is default

            orderBLL.placeOrder(newOrder);
            JOptionPane.showMessageDialog(this, "Order placed successfully!");

            quantityField.setText("");

            // Refresh product dropdown in case stock changed
            productComboBox.removeAllItems();
            for (Product product : productBLL.findAllProducts()) {
                productComboBox.addItem(product);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Order Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
