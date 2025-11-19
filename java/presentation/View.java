package presentation;

import javax.swing.*;
import java.awt.*;

/**
 * View class to create the main dashboard of the application.
 * It provides buttons for different functionalities like client management,
 * product management, order creation, bill viewing, and lambda expression usage.
 */
public class View extends JFrame {

    private JButton clientButton, productButton, orderButton, billButton, lamdaButton;

    /**
     * Constructor to initialize the main dashboard view.
     * It sets up the JFrame properties and adds buttons for different functionalities.
     */
    public View() {
        setTitle("Main Dashboard");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        clientButton = new JButton("Client Management");
        productButton = new JButton("Product Management");
        orderButton = new JButton("Create Order");
        billButton = new JButton("View Bills");
        lamdaButton = new JButton("View Sorted Clients & Products");

        clientButton.addActionListener(e -> new ClientInterface());
        productButton.addActionListener(e -> new ProductInterface());
        orderButton.addActionListener(e -> new OrderInterface());
        billButton.addActionListener(e -> new BillInterface());
        lamdaButton.addActionListener(e -> new LamdaInterface());

        add(clientButton);
        add(productButton);
        add(orderButton);
        add(billButton);
        add(lamdaButton);

        setVisible(true);
    }
}
