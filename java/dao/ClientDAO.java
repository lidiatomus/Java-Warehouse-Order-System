package dao;

import model.Client;
/**
 * Data Access Object (DAO) for the Client entity.
 * */
public class ClientDAO extends AbstractDAO<Client> {
    public ClientDAO() {
        super();
    }

    /**
     * Deletes a client from the database.
     * @param id client to be deleted
     */
    @Override
    public void delete(int id) {
        deleteById(id);
    }
}
