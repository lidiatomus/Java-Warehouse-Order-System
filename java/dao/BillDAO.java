package dao;

import connection.ConnectionFactory;
import model.Bill;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Data Access Object (DAO) for the Bill entity.
 * This class provides methods to insert a new bill into the database
 * and to retrieve all bills.
 * */
public class BillDAO {

    /**
     * Inserts a new bill into the database.
     * */
    public void insert(Bill bill) {
        String query = "INSERT INTO Log (orderId, clientName, productName, quantity, totalPrice) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, bill.orderId());
            stmt.setString(2, bill.clientName());
            stmt.setString(3, bill.productName());
            stmt.setInt(4, bill.quantity());
            stmt.setDouble(5, bill.totalPrice());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves all bills from the database.
     * @return a list of all bills
     */
    public List<Bill> findAll() {
        List<Bill> bills = new ArrayList<>();
        String query = "SELECT * FROM Log";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Bill bill = new Bill(
                        rs.getInt("orderId"),
                        rs.getString("clientName"),
                        rs.getString("productName"),
                        rs.getInt("quantity"),
                        rs.getDouble("totalPrice")
                );
                bills.add(bill);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bills;
    }
}
