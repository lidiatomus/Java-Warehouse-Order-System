package dao;

import connection.ConnectionFactory;
import model.Orders;

import java.sql.*;

/**
 * Data Access Object (DAO) for the Orders entity.
 * Provides database access methods specific to Orders,
 * including a custom insert to retrieve generated order ID.
 */
public class OrdersDAO extends AbstractDAO<Orders> {

    public OrdersDAO() {
        super();
    }

    @Override
    public void delete(int id) {
        deleteById(id);
    }

    /**
     * Inserts a new Order into the database and retrieves the generated ID.
     *
     * @param order the order to insert
     * @return the same order object with the generated ID set
     */
    public Orders insert(Orders order) {
        String query = "INSERT INTO Orders (orderDate, deliveryDate, status, paymentMethod, deliveryAddress, clientId, productId, quantity) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, order.getOrderDate());
            stmt.setString(2, order.getDeliveryDate());
            stmt.setString(3, order.getStatus());
            stmt.setString(4, order.getPaymentMethod());
            stmt.setString(5, order.getDeliveryAddress());
            stmt.setInt(6, order.getClientId());
            stmt.setInt(7, order.getProductId());
            stmt.setInt(8, order.getQuantity());

            stmt.executeUpdate();

            // Retrieve the generated ID
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    order.setId(rs.getInt(1));
                }
            }

            return order;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
