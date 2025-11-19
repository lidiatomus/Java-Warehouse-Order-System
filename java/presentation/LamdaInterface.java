package presentation;

import bll.ClientBLL;
import bll.ProductBLL;
import model.Client;
import model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * LamdaInterface class to display sorted clients and products in a table format.
 * It uses lambda expressions to sort the data based on specific criteria.
 */

public class LamdaInterface extends JFrame {

    /**
     * Constructor to initialize the LamdaInterface.
     * It sets up the JFrame properties and loads the sorted clients and products from the database.
     */

    public LamdaInterface() {
        setTitle("Sorted Clients & Products");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 1, 10, 10));

        // Sorted Clients by name
        List<Client> sortedClients = new ClientBLL().findAllClients().stream()
                .sorted((c1, c2) -> c1.getName().compareToIgnoreCase(c2.getName()))
                .collect(Collectors.toList());

        JTable clientTable = TableBuilder.buildTable(sortedClients);
        JScrollPane clientScrollPane = new JScrollPane(clientTable);
        clientScrollPane.setBorder(BorderFactory.createTitledBorder("Clients Sorted by Name"));

        // Sorted Products by price
        List<Product> sortedProducts = new ProductBLL().findAllProducts().stream()
                .sorted((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .collect(Collectors.toList());

        JTable productTable = TableBuilder.buildTable(sortedProducts);
        JScrollPane productScrollPane = new JScrollPane(productTable);
        productScrollPane.setBorder(BorderFactory.createTitledBorder("Products Sorted by Price"));

        add(clientScrollPane);
        add(productScrollPane);

        setVisible(true);
    }
}
