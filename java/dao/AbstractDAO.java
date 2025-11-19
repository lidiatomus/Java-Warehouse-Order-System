package dao;

import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import connection.ConnectionFactory;

/**
 * A generic Data Access Object (DAO) that uses Java reflection to provide
 * operations (create, read, update, delete) for any entity class.
 *
 * This class dynamically builds SQL queries for insert, update, select, and delete
 * operations using metadata from the specified type T.
 * This way we do not need to manually write SQL for each model class.
 *
 * @param <T> the type of the entity class for which this DAO is used
 */

public abstract class AbstractDAO<T> {
	protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());
	private final Class<T> type;

	//gets the class type using reflection, this way we determine the table name and the fields for the sql queries
	@SuppressWarnings("unchecked")
	public AbstractDAO() {
		this.type = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
	}

	/**
	 * Creates a SQL SELECT query string for the specified field.
	 * @return a SQL SELECT query string
	 * */
	private String createSelectQuery(String field) {
		return "SELECT * FROM " + type.getSimpleName() + " WHERE " + field + " = ?"; // gets the class name then the field
	}

	/**
	 * Finds a single record from the database by its primary key (ID).
	 *
	 * @param id the unique identifier of the record
	 * @return the object if found, or  null if no matching record exists
	 */

	public T findById(int id) {
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		String query = createSelectQuery("id"); // select by id
		try {
			connection = ConnectionFactory.getConnection();
			statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			resultSet = statement.executeQuery();
			List<T> results = createObjects(resultSet); // this has the result after doing the sql query
			return results.isEmpty() ? null : results.get(0);
		} catch (SQLException e) {
			LOGGER.log(Level.WARNING, type.getName() + "DAO:findById " + e.getMessage());
		} finally {
			ConnectionFactory.close(resultSet);
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
		return null;
	}

	/**
	 * Retrieves all records from the table corresponding to type T.
	 * The SQL SELECT * FROM query is executed, and results are mapped to a list of
	 * objects using reflection.
	 * @return a list of all objects in the table, or null if an error occurs
	 */

	public List<T> findAll() {
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		String query = "SELECT * FROM " + type.getSimpleName();
		try {
			connection = ConnectionFactory.getConnection();
			statement = connection.prepareStatement(query);
			resultSet = statement.executeQuery();
			return createObjects(resultSet);
		} catch (SQLException e) {
			LOGGER.log(Level.WARNING, type.getName() + "DAO:findAll " + e.getMessage());
		} finally {
			ConnectionFactory.close(resultSet);
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
		return null;
	}

	/**
	 * Inserts the given object into the corresponding database table.
	 * The SQL INSERT statement is dynamically generated using the object's fields
	 * through reflection. It assumes the table name matches the class name, and
	 * each field corresponds to a column in the table.
	 * @param t the object to insert into the database
	 * @return the same object that was passed (after insertion)
	 */

	public T insert(T t) {
		Connection connection = null;
		PreparedStatement statement = null;
		StringBuilder sb = new StringBuilder();
		StringBuilder placeholders = new StringBuilder();
		sb.append("INSERT INTO ").append(type.getSimpleName()).append(" (");

		// use reflection to get the fields
		Field[] fields = type.getDeclaredFields();
		for (Field field : fields) {
			sb.append(field.getName()).append(",");
			placeholders.append("?,");
		}
		sb.setLength(sb.length() - 1);
		placeholders.setLength(placeholders.length() - 1);
		sb.append(") VALUES (").append(placeholders).append(")");

		try {
			connection = ConnectionFactory.getConnection();
			statement = connection.prepareStatement(sb.toString());
			int index = 1;
			for (Field field : fields) {
				PropertyDescriptor pd = new PropertyDescriptor(field.getName(), type);
				Method getter = pd.getReadMethod();
				Object value = getter.invoke(t);
				statement.setObject(index++, value);
			}
			statement.executeUpdate();
		} catch (Exception e) {
			LOGGER.log(Level.WARNING, type.getName() + "DAO:insert " + e.getMessage());
		} finally {
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
		return t;
	}

	/**
	 * Updates the existing database record that matches the ID of the given object.
	 * The SQL UPDATE query is constructed dynamically based on the object's fields.
	 * It sets all fields except the ID and uses the ID in the WHERE clause.
	 * @param t the object containing updated values
	 * @return the updated object
	 */

	public T update(T t) {
		Connection connection = null;
		PreparedStatement statement = null;
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE ").append(type.getSimpleName()).append(" SET ");
		Field[] fields = type.getDeclaredFields();
		for (Field field : fields) {
			sb.append(field.getName()).append(" = ?,");
		}
		sb.setLength(sb.length() - 1);
		sb.append(" WHERE id = ?");

		try {
			connection = ConnectionFactory.getConnection();
			statement = connection.prepareStatement(sb.toString());
			int index = 1;
			for (Field field : fields) {
				PropertyDescriptor pd = new PropertyDescriptor(field.getName(), type);
				Method getter = pd.getReadMethod();
				Object value = getter.invoke(t);
				statement.setObject(index++, value);
			}
			PropertyDescriptor pd = new PropertyDescriptor("id", type);
			Method getter = pd.getReadMethod();
			Object idValue = getter.invoke(t);
			statement.setObject(index, idValue);

			statement.executeUpdate();
		} catch (Exception e) {
			LOGGER.log(Level.WARNING, type.getName() + "DAO:update " + e.getMessage());
		} finally {
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
		return t;
	}

	/**
	 * Deletes a record from the database by its ID.
	 * This method is abstract and is implemented by subclasses.
	 * @param id the ID of the record to delete
	 */

	public abstract void delete(int id);

	/**
	 * Deletes a record from the database by its ID
	 * This method is shared by all DAO implementations that wish to use a generic
	 * delete operation instead of writing their own.
	 * @param id the ID of the record to delete
	 */

	public void deleteById(int id) {
		String query = "DELETE FROM " + type.getSimpleName() + " WHERE id = ?";
		try (Connection connection = ConnectionFactory.getConnection();
			 PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			LOGGER.log(Level.WARNING, type.getName() + "DAO:delete " + e.getMessage());
		}
	}

	/**
	 * Constructs a list of objects of type T from the provided ResultSet.
	 * For each row in the result set, a new instance of T is created using its
	 * no-argument constructor. Then, each column value is mapped to its corresponding
	 * field using reflection (matching by field name).
	 * @param resultSet the ResultSet obtained from a SQL query
	 * @return a list of populated objects of type T
	 */

	private List<T> createObjects(ResultSet resultSet) {
		List<T> list = new ArrayList<>();
		try {
			Constructor<T> ctor = type.getDeclaredConstructor();
			while (resultSet.next()) {
				ctor.setAccessible(true);
				T instance = ctor.newInstance();
				for (Field field : type.getDeclaredFields()) {
					Object value = resultSet.getObject(field.getName());
					PropertyDescriptor pd = new PropertyDescriptor(field.getName(), type);
					Method setter = pd.getWriteMethod();
					setter.invoke(instance, value);
				}
				list.add(instance);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
