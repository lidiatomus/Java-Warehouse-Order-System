# Java-Warehouse-Order-System (E-commerce Backend)

A complete, object-oriented application built in Java to manage **Client**, **Product**, and **Sales Order** operations. This system implements a robust **Three-Tier Architecture** and uses **Java Reflection** to dynamically handle all database interactions, eliminating the need for boilerplate DAO code.

---

## ✨ Features

### **Architectural Excellence**

* **Three-Tier Architecture:** Ensures maintainability and scalability through strict separation:
    1.  **Model Layer:** Core data objects (`Client`, `Product`, `Orders`, `Bill`).
    2.  **Business Logic Layer (BLL):** Handles transactional integrity and validation.
    3.  **Data Access Layer (DAO):** Isolates the application from the database technology.
    * 
* **Reflection-Based Generic DAO:** The core `AbstractDAO<T>` dynamically constructs and executes all standard **CRUD (Create, Read, Update, Delete) SQL queries** for any entity class using Java Reflection. This is a powerful demonstration of eliminating repetitive code.
* **Database Connectivity:** Uses the **Singleton pattern** in `ConnectionFactory` to manage a reliable, thread-safe connection to a **MySQL** database via JDBC.

### **Core Business & Validation Logic**

* **Transactional Order Processing:** The `OrdersBLL` enforces strict rules before placing an order: validates data, checks for **sufficient product stock**, atomically **updates (decrements)** product stock, and generates a final **Bill** record.
* **Comprehensive Data Validation:** Implements the **Validator Pattern** with specific validation classes (e.g., `EmailValidator`, `ProductPriceValidator`) to guarantee data integrity, including customized checks for Romanian IDs (`CNP`, `CIF`).

### **Graphical User Interface (GUI) & Java 8 Features**

* **Java Swing GUI:** Provides a complete desktop interface managed by the **`View.java`** dashboard, with separate CRUD windows (`ClientInterface`, `ProductInterface`, etc.).
* **Dynamic Table Generation:** The **`TableBuilder.java`** class uses **Reflection** to read the fields of any model object (Client, Product, Bill) at runtime and automatically generate the column headers and rows for all `JTable` components.
* **Functional Programming with Lambdas:** The `LamdaInterface` demonstrates the use of **Java 8 Streams and Lambda Expressions** for advanced data manipulation, such as sorting clients by name and products by price directly from the database result set.

---

## 🛠️ Technologies Used

* **Language:** Java
* **GUI:** **Java Swing**
* **Database:** **MySQL** (via JDBC)
* **Core Concepts:** Three-Tier Architecture, **Reflection**, Generics, DAO Pattern, Validator Pattern, **Java 8 Lambdas & Streams**, OOP.

---


## 📂 Project Structure

| Package | Role | Key Files/Components |
| :--- | :--- | :--- |
| `model` | **Domain Layer** (POJOs) | `Client.java`, `Product.java`, `Orders.java`, `Bill.java` |
| `bll` | **Business Logic Layer** | `ClientBLL.java`, `ProductBLL.java`, `OrdersBLL.java` |
| `bll.validators` | **Data Validation** rules | `Validator.java`, `EmailValidator.java`, `ClientCnpValidator.java`, etc. |
| `dao` | **Data Access Layer** | `AbstractDAO.java` (Reflection), `ClientDAO.java`, `ProductDAO.java`, etc. |
| `connection` | **Database Configuration** | `ConnectionFactory.java` (Singleton JDBC) |
| `presentation` | **Presentation Layer (GUI)** | `View.java` (Main Dashboard), `TableBuilder.java` (Reflection-based table gen), `*Interface.java` (CRUD forms) |
| `start` | **Application Entry** | `Start.java` (Launches the application) |
