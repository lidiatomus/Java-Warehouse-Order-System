package model;
/**
 * Represents a product that can be ordered.
 * Each product has a name, description, price, available stock, and category.
 */
public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private int stock;
    private String category;

    /**
     * Default constructor for the Product class for reflection
     * */
    public Product() {}
    /**
     * Constructs a new Product with all fields.
     * Used when loading from the database.
     *
     * @param id unique product ID
     * @param name product name
     * @param description product description
     * @param price product price
     * @param stock quantity in stock
     * @param category product category
     */

    public Product(int id, String name, String description, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    /**
     * Constructs a new Product without ID.
     * Used when inserting new products into the database.
     */

    public Product(String name, String description, double price, int stock, String category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }
    /**Setter and getters for the attributes*/

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Returns a string representation of the product for debugging/logging.
     * @return string with all product fields
     */
    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", description=" + description + ", price=" + price
                + ", stock=" + stock + ", category=" + category + "]";
    }
}
