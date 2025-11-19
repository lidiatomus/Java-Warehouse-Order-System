package bll;

import dao.ClientDAO;
import model.Client;
import bll.validators.EmailValidator;
import bll.validators.ClientCnpValidator;
import bll.validators.ClientCifValidator;
import bll.validators.ClientPhoneValidator;
import bll.validators.AdressValidator;

import java.util.List;
/**
 * ClientBLL is a business logic layer class that handles operations related to clients.
 * It interacts with the ClientDAO for data access and performs validation on client data.
 */
public class ClientBLL {
    private final ClientDAO clientDAO;

    private final EmailValidator emailValidator;
    private final ClientCnpValidator cnpValidator;
    private final ClientCifValidator cifValidator;
    private final ClientPhoneValidator phoneValidator;
    private final AdressValidator addressValidator;

    /**
     * Constructor for ClientBLL.
     * Initializes the ClientDAO and validators.
     */

    public ClientBLL() {
        clientDAO = new ClientDAO();
        emailValidator = new EmailValidator();
        cnpValidator = new ClientCnpValidator();
        cifValidator = new ClientCifValidator();
        phoneValidator = new ClientPhoneValidator();
        addressValidator = new AdressValidator();
    }

    /**
     * Uses the ClientDAO to find all the clients
     * */

    public List<Client> findAllClients() {
        return clientDAO.findAll();
    }

    /**
     *  Inserts a new client into the database after validating the client data.
     * @param client The client to be inserted.
     * */

    public Client insertClient(Client client) {

        emailValidator.validate(client.getEmail());
        addressValidator.validate(client.getAddress());
        phoneValidator.validate(client.getPhoneNumber());

        if (client.getCnp() != null && !client.getCnp().isEmpty()) {
            cnpValidator.validate(client.getCnp());
        }

        if (client.getCif() != null && !client.getCif().isEmpty()) {
            cifValidator.validate(client.getCif());
        }

        return clientDAO.insert(client);
    }

    /**
     *  Updates an existing client in the database after validating the client data.
     * @param client The client to be updated.
     * */

    public Client updateClient(Client client) {
        emailValidator.validate(client.getEmail());
        addressValidator.validate(client.getAddress());
        phoneValidator.validate(client.getPhoneNumber());

        if (client.getCnp() != null && !client.getCnp().isEmpty()) {
            cnpValidator.validate(client.getCnp());
        }

        if (client.getCif() != null && !client.getCif().isEmpty()) {
            cifValidator.validate(client.getCif());
        }

        return clientDAO.update(client);
    }

    /**
     *  Deletes a client from the database.
     * @param id The ID of the client to be deleted.
     * */

    public void deleteClient(int id) {
        clientDAO.delete(id);
    }
}
