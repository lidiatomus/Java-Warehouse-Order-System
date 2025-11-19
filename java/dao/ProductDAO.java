package dao;

import model.Product;

/**
 * Data Access Object (DAO) for the Product entity.
 */
public class ProductDAO extends AbstractDAO<Product> {
    public ProductDAO() {
        super();
    }

    @Override
    public void delete(int id) {
        deleteById(id);
    }
}
