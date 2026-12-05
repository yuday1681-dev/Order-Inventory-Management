# Order and Inventory Management System

A Java-based Order and Inventory Management application developed using **Spring Boot, Spring Data JPA, and Hibernate**. The application manages product information, processes customer orders, tracks product stock, and maintains order records in a relational database.

The project demonstrates a layered Spring Boot application structure, database persistence using JPA, entity relationships, transaction management, and service-layer business logic.

## Overview

The Order and Inventory Management System is designed to handle basic order-processing and inventory operations.

When an order is placed, the application:

1. Retrieves the requested product using its ID.
2. Checks whether the product exists.
3. Verifies whether sufficient stock is available.
4. Decreases the available stock according to the requested quantity.
5. Creates a new order with the current date and time.
6. Creates an order item containing the requested quantity.
7. Associates the order item with the order.
8. Saves the order through the repository layer.

The order-processing logic is implemented in the service layer to keep business operations separate from HTTP request handling and database access.

## Features

- **Product Management:** Maintains product details such as product ID, name, price, quantity, and available stock.
- **Order Processing:** Creates order records using the requested product ID and quantity.
- **Stock Availability Validation:** Checks whether sufficient inventory is available before processing an order.
- **Automatic Stock Deduction:** Updates the available product stock after a successful stock validation.
- **Order Creation:** Generates an order record with its creation date and time.
- **Order Item Management:** Creates order items and associates them with their corresponding orders.
- **Transaction Management:** Uses Spring's `@Transactional` annotation to manage the order-placement operation.
- **Exception Handling:** Includes a dedicated exception-handling package for handling application exceptions.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Spring Boot | Application framework |
| Spring Data JPA | Database access and repository abstraction |
| Hibernate | ORM implementation |
| Jakarta Persistence | Entity mapping and persistence annotations |
| Maven | Project build and dependency management |
| REST Controller | HTTP request handling |
| Relational Database | Persistent storage |

## Project Architecture

The application follows a layered architecture in which responsibilities are separated across controllers, services, repositories, and entity classes.

```text
Client Request
      |
      v
OrderController
      |
      v
OrderService
      |
      +----------------------+
      |                      |
      v                      v
ProductRepository     OrdersRepository
      |                      |
      v                      v
  Product Entity        Orders Entity
                             |
                             v
                       OrderItems Entity
```

### 1. Controller Layer

**Package:** `springboot.Controllers`

The controller layer handles incoming HTTP requests and communicates with the service layer.

**OrderController**

- Handles order-related requests.
- Uses the `/Orders` class-level request mapping.
- Accepts a product ID and requested quantity as method parameters.
- Invokes the `PlaceOrders()` method of `OrderService`.
- Returns the resulting order using `ResponseEntity<Orders>`.

### 2. Service Layer

**Package:** `springboot.OrderService`

The service layer contains the application's core order-processing logic.

**OrderService**

The `PlaceOrders(int id, int Qty)` method performs the following operations:

1. Retrieves the product using `ProductRepository.findById()`.
2. Throws a runtime exception if the requested product does not exist.
3. Compares available stock with the requested quantity.
4. Throws `InsufficientStockException` if the available stock is insufficient.
5. Deducts the requested quantity from the product's available stock.
6. Creates a new `Orders` object.
7. Assigns the current date and time using `LocalDateTime.now()`.
8. Creates an `OrderItems` object and assigns the requested quantity.
9. Associates the order item with the newly created order.
10. Adds the order item to the order's item list.
11. Saves the order using `OrdersRepository`.

The method uses `@Transactional` to execute the order-placement operation within a transaction.

### 3. Repository Layer

**Package:** `springboot.repository`

The repository layer handles database operations using Spring Data JPA.

The project contains three repository interfaces:

| Repository | Entity | ID Type |
|---|---|---|
| ProductRepository | Product | Integer |
| OrdersRepository | Orders | Integer |
| OrderItemRepository | OrderItems | Integer |

Each repository extends `JpaRepository`, providing standard persistence operations such as:

- `save()`
- `findById()`
- `findAll()`
- `deleteById()`
- `existsById()`

These methods are inherited from Spring Data JPA, so there is no need to implement basic database operations manually.

### 4. Entity Layer

**Package:** `springboot.Entity`

The entity layer represents the application's database structure.

#### Product Entity

The `Product` class represents products maintained in the inventory.

**Attributes:**

| Field | Data Type | Description |
|---|---|---|
| id | int | Unique product identifier |
| name | String | Product name |
| price | double | Product price |
| Qty | int | Product quantity |
| Stock | int | Available stock |

The entity uses `@Entity` to indicate that it is a persistent JPA entity.

Its primary key is generated using `GenerationType.IDENTITY`.

#### Orders Entity

The `Orders` class represents an order placed in the application.

**Attributes:**

| Field | Data Type | Description |
|---|---|---|
| id | Integer | Unique order identifier |
| DateTime | LocalDateTime | Order creation date and time |
| items | List<OrderItems> | Items associated with the order |

**Entity relationship:**

The `Orders` entity uses `@OneToMany` with `OrderItems`.

```java
@OneToMany(
    mappedBy = "orders",
    cascade = CascadeType.ALL
)
private List<OrderItems> items;
```

This represents a one-to-many relationship: one order can contain multiple order items.

The `mappedBy` attribute indicates that the relationship is owned by the `orders` field in the `OrderItems` entity.

`CascadeType.ALL` allows applicable persistence operations on an order to cascade to its associated items.

#### OrderItems Entity

The `OrderItems` class represents an item entry associated with an order.

**Attributes:**

| Field | Data Type | Description |
|---|---|---|
| id | Integer | Unique order-item identifier |
| Qty | Integer | Quantity associated with the order item |
| orders | Orders | Associated order |

**Entity relationship:**

```java
@ManyToOne
private Orders orders;
```

Multiple order items can be associated with one order.

The `@ManyToOne` relationship connects each order item to its parent order.

## Database Interaction

The application uses Spring Data JPA repositories to interact with persistent storage.

The entity classes define the data model, while repository interfaces provide database operations.

During order placement, the service retrieves a product, modifies its stock, creates an order, associates an order item, and persists the order.

## Order Processing Workflow

```text
Start
  |
  v
Receive Product ID and Quantity
  |
  v
Find Product by ID
  |
  v
Does Product Exist?
  |
  +---- No ----> Product Unavailable Exception
  |
  Yes
  |
  v
Check Available Stock
  |
  v
Is Stock Sufficient?
  |
  +---- No ----> InsufficientStockException
  |
  Yes
  |
  v
Deduct Product Stock
  |
  v
Create Order
  |
  v
Set Current Date and Time
  |
  v
Create Order Item
  |
  v
Associate Item with Order
  |
  v
Save Order
  |
  v
Return Order
```

## Project Structure

```text
OrderInventoryManagement/
|
+-- src/
|   |
|   +-- main/
|       |
|       +-- java/
|       |   |
|       |   +-- springboot/
|       |       |
|       |       +-- Controllers/
|       |       |   |
|       |       |   +-- OrderController.java
|       |       |
|       |       +-- Entity/
|       |       |   |
|       |       |   +-- Product.java
|       |       |   +-- Orders.java
|       |       |   +-- OrderItems.java
|       |       |
|       |       +-- OrderService/
|       |       |   |
|       |       |   +-- OrderService.java
|       |       |
|       |       +-- repository/
|       |       |   |
|       |       |   +-- ProductRepository.java
|       |       |   +-- OrdersRepository.java
|       |       |   +-- OrderItemRepository.java
|       |       |
|       |       +-- Exception_Handling/
|       |
|       +-- resources/
|           |
|           +-- application.properties
|           +-- static/
|           +-- templates/
|
+-- .gitignore
+-- mvnw
+-- mvnw.cmd
+-- pom.xml
```

## Running the Application

### Prerequisites

- Java Development Kit (JDK)
- Maven
- A relational database configured for the application
- An IDE such as Spring Tool Suite (STS)

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/yuday1681-dev/Order-Inventory-Management.git
```

**2. Open the project**

Import the project into Spring Tool Suite as an existing Maven project.

**3. Configure the database**

Update `application.properties` with the appropriate database connection details and credentials.

**4. Build the project**

```bash
mvn clean install
```

Alternatively, use the included Maven wrapper:

```bash
mvnw.cmd clean install
```

**5. Run the application**

```bash
mvn spring-boot:run
```

Alternatively, run the main Spring Boot application class directly from STS.

## Concepts Demonstrated

This project provides practical experience with:

- Spring Boot application development
- Layered application architecture
- REST controller development
- Dependency Injection using `@Autowired`
- Spring Data JPA
- Repository pattern
- Entity mapping using Jakarta Persistence
- One-to-Many and Many-to-One relationships
- Primary key generation strategies
- Transaction management using `@Transactional`
- Stock validation and inventory updates
- Exception handling
- Object creation and association
- Date and time management using `LocalDateTime`

## Future Enhancements

The following features can be considered for future development:

- Product creation, update, retrieval, and deletion APIs.
- Dedicated order retrieval and order history endpoints.
- Support for multiple products in a single order.
- Explicit product-to-order-item association.
- Order cancellation and stock restoration.
- Request validation using Jakarta Bean Validation.
- Standardized exception responses.
- DTO-based request and response handling.
- Unit and integration testing.
- Authentication and authorization.
- Pagination and sorting for product and order records.


**Uday Kumar**

GitHub: [yuday1681-dev](https://github.com/yuday1681-dev)

---

*This project was developed to gain practical experience in building backend applications using Java, Spring Boot, Spring Data JPA, and relational database persistence.*
