package presentation;

import dao.BillDAO;
import model.Bill;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * BillInterface class to display bills in a table format.
 * It uses reflection to dynamically create the table columns based on the Bill class properties.
 */

public class BillInterface extends JFrame {

    private JTable billTable;
    private JScrollPane scrollPane;

    /**
     * Constructor to initialize the BillInterface.
     * It sets up the JFrame properties and loads the bills from the database.
     */

    public BillInterface() {
        setTitle("View Bills");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Load bills from DB
        List<Bill> bills = new BillDAO().findAll();

        // Use reflection table builder
        billTable = TableBuilder.buildTable(bills);
        scrollPane = new JScrollPane(billTable);

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}
