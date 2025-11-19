package model;

/**
 * Represents a client in the system.
 * A client can either be a private individual (with CNP) or a company (with CIF).
 */

public class Client {
    private int id;
    private String name;
    private String address;
    private String email;
    private String phoneNumber;
    private String cnp; // For private clients (null for companies)
    private String cif; // For company clients (null for individuals)

    /**
     * Default constructor for the Client class for reflection
     * */
    public Client() {}

    /**
     * Constructs a client with all fields (used when loading from the database).
     *
     * @param id unique client ID
     * @param name full name of the client
     * @param address address of the client
     * @param email email of the client
     * @param phoneNumber contact phone number
     * @param cnp CNP for private clients (can be null)
     * @param cif CIF for company clients (can be null)
     */

    public Client(int id, String name, String address, String email, String phoneNumber, String cnp, String cif) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.cnp = cnp;
        this.cif = cif;
    }


    /**
     * Constructs a client without ID (used when inserting new clients).
     */

    public Client(String name, String address, String email, String phoneNumber, String cnp, String cif) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.cnp = cnp;
        this.cif = cif;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCnp() {
        return cnp;
    }

    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    /**
     * Returns a string representation of the client.
     * @return client information as a string
     */
    @Override
    public String toString() {
        return "Client [id=" + id + ", name=" + name + ", address=" + address + ", email=" + email
                + ", phoneNumber=" + phoneNumber + ", cnp=" + cnp + ", cif=" + cif + "]";
    }
}
