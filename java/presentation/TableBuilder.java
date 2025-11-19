package presentation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.List;

/**
 * TableBuilder class to create a JTable from a list of objects.
 * It uses reflection to dynamically create columns based on the object's properties.
 */
public class TableBuilder {

    /**
     * Builds a JTable from a list of objects.
     *
     * @param data List of objects to be displayed in the table.
     * @param <T>  Type of the objects in the list.
     * @return A JTable populated with the data from the list.
     */
    public static <T> JTable buildTable(List<T> data) {
       // <t> is a generic type parameter, allowing the method to accept any type of object.
        // This is used for creating a table that can display different types of data.

        if (data == null || data.isEmpty()) {
            return new JTable();
        } // Check if the list is empty or null

        // Extract fields from the first object
        T firstObject = data.get(0);
        Field[] fields = firstObject.getClass().getDeclaredFields(); // Get all fields of the class
        for (Field field : fields) {
            field.setAccessible(true); // ensure accessibility, even if private or protected
        }

        // Extract column names using stream
        String[] columnNames = java.util.Arrays.stream(fields)
                .map(Field::getName)
                .toArray(String[]::new); // Convert field names to string array

        // Build table data rows with stream
        // Each row is created by mapping the fields of each object to their string representation
        String[][] rows = data.stream()
                .map(obj -> java.util.Arrays.stream(fields)
                        .map(field -> {
                            try {
                                Object value = field.get(obj);
                                return value != null ? value.toString() : "";
                            } catch (IllegalAccessException e) {
                                return "ERROR";
                            }
                        })
                        .toArray(String[]::new))
                .toArray(String[][]::new);

        return new JTable(new DefaultTableModel(rows, columnNames));
    }
}
