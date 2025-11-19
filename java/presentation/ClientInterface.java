package presentation;

import bll.ClientBLL;
import model.Client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * ClientInterface class to manage client data.
 * It provides functionalities to add, modify, delete, and view clients in a table format.
 * The table is built using reflection to dynamically create columns based on the Client class properties.
 */

public class ClientInterface extends JFrame {
    private final ClientBLL clientBLL = new ClientBLL();
    private JTable clientTable;
    private JScrollPane scrollPane;

    private JTextField nameField, addressField, emailField, phoneField, cnpField, cifField;
    private JButton addButton, deleteButton, modifyButton;

    /**
     * Constructor to initialize the ClientInterface.
     * It sets up the JFrame properties and loads the clients from the database.
     */

    public ClientInterface() {
        setTitle("Client Management");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Form fields
        JPanel formPanel = new JPanel(new GridLayout(2, 6, 10, 10));
        nameField = new JTextField();
        addressField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        cnpField = new JTextField();
        cifField = new JTextField();

        formPanel.add(new JLabel("Name"));
        formPanel.add(new JLabel("Address"));
        formPanel.add(new JLabel("Email"));
        formPanel.add(new JLabel("Phone"));
        formPanel.add(new JLabel("CNP"));
        formPanel.add(new JLabel("CIF"));

        formPanel.add(nameField);
        formPanel.add(addressField);
        formPanel.add(emailField);
        formPanel.add(phoneField);
        formPanel.add(cnpField);
        formPanel.add(cifField);

        add(formPanel, BorderLayout.NORTH);

        // Table display
        refreshTable();
        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        addButton = new JButton("Add Client");
        modifyButton = new JButton("Modify Client");
        deleteButton = new JButton("Delete Client");

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addClient();
            }
        });

        modifyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modifyClient();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteClient();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(modifyButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Refreshes the client table by fetching the latest data from the database.
     * It removes the old table and adds a new one with updated data.
     */
    private void refreshTable() {
        List<Client> clients = clientBLL.findAllClients();
        clientTable = TableBuilder.buildTable(clients);
        scrollPane = new JScrollPane(clientTable);
    }

    /**
     * Adds a new client to the database.
     * Validates the input fields and shows a message dialog on success or failure.
     */
    private void addClient() {
        try {
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String cnp = cnpField.getText().trim();
            String cif = cifField.getText().trim();

            Client newClient = new Client(name, address, email, phone,
                    cnp.isEmpty() ? null : cnp,
                    cif.isEmpty() ? null : cif);

            clientBLL.insertClient(newClient);
            JOptionPane.showMessageDialog(this, "Client added successfully!");

            clearFields();
            refreshAndReloadTable();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Modifies an existing client in the database.
     * Validates the input fields and shows a message dialog on success or failure.
     * It retrieves the selected client ID from the table and updates the client details.
     */
    private void modifyClient() {
        int selectedRow = clientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to modify.");
            return;
        }

        try {
            int clientId = Integer.parseInt(clientTable.getValueAt(selectedRow, 0).toString());

            // trim is a method from String class that cuts the empty spaces
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String cnp = cnpField.getText().trim();
            String cif = cifField.getText().trim();

            Client updatedClient = new Client(clientId, name, address, email, phone,
                    cnp.isEmpty() ? null : cnp,
                    cif.isEmpty() ? null : cif);

            clientBLL.updateClient(updatedClient);
            JOptionPane.showMessageDialog(this, "Client updated.");

            clearFields();
            refreshAndReloadTable();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Deletes a selected client from the database.
     * It retrieves the selected client ID from the table and shows a message dialog on success or failure.
     */
    private void deleteClient() {
        int selectedRow = clientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            return;
        }

        int clientId = Integer.parseInt(clientTable.getValueAt(selectedRow, 0).toString());
        try {
            clientBLL.deleteClient(clientId);
            JOptionPane.showMessageDialog(this, "Client deleted.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Cannot delete client. It is referenced in Orders!", "Error", JOptionPane.ERROR_MESSAGE);
        }


        clearFields();
        refreshAndReloadTable();
    }

    /**
     * Refreshes the table and reloads it into the JFrame.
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
     * It sets all text fields to empty strings.
     */
    private void clearFields() {
        nameField.setText("");
        addressField.setText("");
        emailField.setText("");
        phoneField.setText("");
        cnpField.setText("");
        cifField.setText("");
    }
}
