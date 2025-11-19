package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * This class is responsible for creating and managing database connections.
 * It uses the Singleton design pattern to ensure that only one instance of the
 * ConnectionFactory exists.
 * It provides methods to create a connection, close connections, statements,
 * and result sets.
 * It uses MySQL as the database and requires the MySQL JDBC driver.
 * The database URL, username, and password are hardcoded in the class.
 */
public class ConnectionFactory {

	private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String DBURL = "jdbc:mysql://localhost:3306/pt_database?allowPublicKeyRetrieval=true&useSSL=false";
	private static final String USER = "root";
	private static final String PASS = "lidia";

	private static ConnectionFactory singleInstance = new ConnectionFactory();

	/**
	 * Private constructor to prevent instantiation from outside the class.
	 * It loads the MySQL JDBC driver.
	 */

	private ConnectionFactory() {
		try {
			Class.forName(DRIVER);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	/**
	 * This method creates a new connection to the database.
	 * It uses the hardcoded database URL, username, and password.
	 * @return a Connection object
	 */

	private Connection createConnection() {
		Connection connection = null;
		try {
			connection = DriverManager.getConnection(DBURL, USER, PASS);
		} catch (SQLException e) {
			LOGGER.log(Level.WARNING, "An error occured while trying to connect to the database");
			e.printStackTrace();
		}
		return connection;
	}

	/**
	 * This method returns the single instance of the ConnectionFactory.
	 * @return the single instance of the ConnectionFactory
	 */

	public static Connection getConnection() {
		return singleInstance.createConnection();
	}

	/**
	 * This method closes the given connection.
	 * @param connection the connection to close
	 */

	public static void close(Connection connection) {
		if (connection != null) {
			try {
				connection.close();
			} catch (SQLException e) {
				LOGGER.log(Level.WARNING, "An error occured while trying to close the connection");
			}
		}
	}

	/**
	 * This method closes the given statement.
	 * @param statement the statement to close
	 */

	public static void close(Statement statement) {
		if (statement != null) {
			try {
				statement.close();
			} catch (SQLException e) {
				LOGGER.log(Level.WARNING, "An error occured while trying to close the statement");
			}
		}
	}

	public static void close(ResultSet resultSet) {
		if (resultSet != null) {
			try {
				resultSet.close();
			} catch (SQLException e) {
				LOGGER.log(Level.WARNING, "An error occured while trying to close the ResultSet");
			}
		}
	}
}
