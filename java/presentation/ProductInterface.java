package presentation;

import bll.ProductBLL;
import model.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * ProductInterface class to manage product data.
 * It provides functionalities to add, modify, delete, and view products in a table format.
 * The table is built using reflection to dynamically create columns based on the Product class properties.
 */
public class ProductInterface extends JFrame {
    private final ProductBLL productBLL = new ProductBLL();
    private JTable productTable;
    private JScrollPane scrollPane;

    private JTextField nameField, descriptionField, priceField, stockField, categoryField;
    private JButton addButton, modifyButton, deleteButton;

    /**
     * Constructor to initialize the ProductInterface.
     * It sets up the JFrame properties and loads the products from the database.
     */
    public ProductInterface() {
        setTitle("Product Management");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(2, 5, 10, 10));
        nameField = new JTextField();
        descriptionField = new JTextField();
        priceField = new JTextField();
        stockField = new JTextField();
        categoryField = new JTextField();

        formPanel.add(new JLabel("Name"));
        formPanel.add(new JLabel("Description"));
        formPanel.add(new JLabel("Price"));
        formPanel.add(new JLabel("Stock"));
        formPanel.add(new JLabel("Category"));

        formPanel.add(nameField);
        formPanel.add(descriptionField);
        formPanel.add(priceField);
        formPanel.add(stockField);
        formPanel.add(categoryField);

        add(formPanel, BorderLayout.NORTH);

        // Table
        refreshTable();
        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        addButton = new JButton("Add Product");
        modifyButton = new JButton("Modify Product");
        deleteButton = new JButton("Delete Product");

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addProduct();
            }
        });

        modifyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modifyProduct();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteProduct();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(modifyButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);

        JButton refreshButton = new JButton("Refresh Table");
        refreshButton.addActionListener(e -> {
            getContentPane().remove(scrollPane);
            refreshTable();
            add(scrollPane, BorderLayout.CENTER);
            revalidate();
            repaint();
        });
        buttonPanel.add(refreshButton);

    }

    /**
     * Main method to run the ProductInterface.
     * It creates an instance of the ProductInterface class.
     */
    private void refreshTable() {
        List<Product> products = productBLL.findAllProducts();
        productTable = TableBuilder.buildTable(products);
        scrollPane = new JScrollPane(productTable);
    }
    /**
     * Refreshes the product table by fetching the latest data from the database.
     * It removes the old table and adds a new one with updated data.
     */
    private void refreshAndReloadTable() {
        getContentPane().remove(scrollPane);
        refreshTable();
        add(scrollPane, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    /**
     * Clears the input fields in the form.
     */
    private void clearFields() {
        nameField.setText("");
        descriptionField.setText("");
        priceField.setText("");
        stockField.setText("");
        categoryField.setText("");
    }

    /**
     * Adds a new product to the database.
     * Validates the input fields and shows a message dialog on success or failure.
     */
    private void addProduct() {
        try {
            String name = nameField.getText().trim();
            String description = descriptionField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());
            String category = categoryField.getText().trim();

            Product product = new Product(name, description, price, stock, category);
            productBLL.insertProduct(product);

            JOptionPane.showMessageDialog(this, "Product added successfully!");
            clearFields();
            refreshAndReloadTable();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Modifies an existing product in the database.
     * Validates the input fields and shows a message dialog on success or failure.
     * It retrieves the selected product ID from the table and updates the product details.
     */
    private void modifyProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to modify.");
            return;
        }

        try {
            int productId = Integer.parseInt(productTable.getValueAt(selectedRow, 0).toString());

            String name = nameField.getText().trim();
            String description = descriptionField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());
            String category = categoryField.getText().trim();

            Product updated = new Product(productId, name, description, price, stock, category);
            productBLL.updateProduct(updated);

            JOptionPane.showMessageDialog(this, "Product updated successfully!");
            clearFields();
            refreshAndReloadTable();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Deletes a selected product from the database.
     * It retrieves the selected product ID from the table and shows a message dialog on success or failure.
     */
    private void deleteProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            return;
        }

        try {
            int productId = Integer.parseInt(productTable.getValueAt(selectedRow, 0).toString());
            productBLL.deleteProduct(productId);

            JOptionPane.showMessageDialog(this, "Product deleted.");
            refreshAndReloadTable();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Cannot delete product. It may be used in an order.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
