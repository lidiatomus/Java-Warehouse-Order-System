package bll;

import dao.ProductDAO;
import model.Product;
import bll.validators.ProductPriceValidator;
import bll.validators.ProductStockValidator;

import java.util.List;
/**
 * ProductBLL is a business logic layer class that handles operations related to products.
 * It interacts with the ProductDAO for data access and performs validation on product data.
 */
public class ProductBLL {
    private final ProductDAO productDAO;

    private final ProductPriceValidator priceValidator;
    private final ProductStockValidator stockValidator;

    /**
     * Constructor for ProductBLL.
     * Initializes the ProductDAO and validators.
     */
    public ProductBLL() {
        productDAO = new ProductDAO();
        priceValidator = new ProductPriceValidator();
        stockValidator = new ProductStockValidator();
    }

    /**
     * Uses the ProductDAO to find all the products
     * */

    public List<Product> findAllProducts() {
        return productDAO.findAll();
    }

    /**
     * Inserts a new product into the database after validating the product data.
     * @param product The product to be inserted.
     * */

    public Product insertProduct(Product product) {
        priceValidator.validate(product.getPrice());
        stockValidator.validate(product.getStock());

        return productDAO.insert(product);
    }

    /**
     * Finds a product by its ID.
     * @param product the product to be found.
     * @return The found product, or null if not found.
     */

    public Product updateProduct(Product product) {
        priceValidator.validate(product.getPrice());
        stockValidator.validate(product.getStock());

        return productDAO.update(product);
    }

    /**
     * Deletes a product from the database by its ID.
     * @param id The ID of the product to be deleted.
     * */

    public void deleteProduct(int id) {
        productDAO.delete(id);
    }
}
