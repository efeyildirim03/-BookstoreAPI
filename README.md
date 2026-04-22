# Bookstore API 📚

A RESTful API for a bookstore management system built with Java and JAX-RS.

---

## 📋 Features

- Full CRUD operations for Books, Authors, Customers, Cart and Orders
- Input validation and error handling
- JSON request and response format
- Custom exception handling

---

## 🛠 Tech Stack

| Technology | Usage |
|------------|-------|
| Java | Primary language |
| JAX-RS | REST API framework |
| Maven | Build tool |
| JSON | Data format |

---

## 📡 API Endpoints

### Books `/books`
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /books | Get all books |
| GET | /books/{id} | Get book by ID |
| POST | /books | Create a new book |
| PUT | /books/{id} | Update book |
| DELETE | /books/{id} | Delete book |

### Authors `/authors`
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /authors | Get all authors |
| GET | /authors/{id} | Get author by ID |
| POST | /authors | Create a new author |
| PUT | /authors/{id} | Update author |
| DELETE | /authors/{id} | Delete author |

### Customers `/customers`
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /customers | Get all customers |
| GET | /customers/{id} | Get customer by ID |
| POST | /customers | Create a new customer |
| PUT | /customers/{id} | Update customer |
| DELETE | /customers/{id} | Delete customer |

### Cart `/cart`
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /cart/{customerId} | Get cart items |
| POST | /cart/{customerId} | Add item to cart |
| DELETE | /cart/{customerId}/{bookId} | Remove item |

### Orders `/orders`
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /orders | Get all orders |
| GET | /orders/{id} | Get order by ID |
| POST | /orders | Place a new order |

---

## ⚠️ Error Handling

| Exception | HTTP Status |
|-----------|-------------|
| BookNotFoundException | 404 Not Found |
| AuthorNotFoundException | 404 Not Found |
| CustomerNotFoundException | 404 Not Found |
| CartNotFoundException | 404 Not Found |
| OutOfStockException | 400 Bad Request |
| InvalidInputException | 400 Bad Request |

---

## 🔧 Setup

1. Clone the repository
2. Build with Maven: `mvn clean install`
3. Deploy WAR file to Apache Tomcat
4. API available at: `http://localhost:8080/BookstoreAPI/api/`
