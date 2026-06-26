A RESTful backend API for an e-commerce platform built with Java and Spring Boot.

---

## 🚀 Tech Stack

- **Java** – Core language
- **Spring Boot** – Backend framework
- **Maven** – Dependency management
- **Spring Data JPA** – Database access
- **Spring Security** – Authentication & authorization

---

## 📁 Project Structure

```
src/main/java/org/yearup/
├── controllers/        # API endpoints (routes)
│   ├── AuthenticationController
│   ├── CategoriesController
│   ├── ProductsController
│   └── ShoppingCartController
├── models/             # Data models
├── repository/         # Database access layer
├── security/           # Auth & security config
└── service/            # Business logic
    ├── CategoryService
    ├── ProductService
    ├── ProfileService
    ├── ShoppingCartService
    └── UserService
```

---

## ✨ Features

- User authentication (register & login)
- Browse products by category or subcategory
- Filter products by price range
- Shopping cart management
- Full product CRUD (create, read, update, delete)

---

## ⚙️ Getting Started

### Prerequisites

- Java 17+
- Maven
- A running database (MySQL recommended)

### Setup

1. **Clone the repo**
   ```bash
   git clone https://github.com/your-username/capstone-api-starter.git
   cd capstone-api-starter
   ```

2. **Configure your database**  
   Update `src/main/resources/application.properties` with your DB credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/your_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the app**
   ```bash
   ./mvnw spring-boot:run
   ```

4. The API will be available at `http://localhost:8080`

---

## 📬 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Log in and get a token |
| GET | `/products` | Get all products |
| GET | `/products?categoryId=1` | Filter by category |
| GET | `/products?minPrice=10&maxPrice=50` | Filter by price |
| POST | `/products` | Create a product |
| PUT | `/products/{id}` | Update a product |
| DELETE | `/products/{id}` | Delete a product |
| GET | `/cart` | View shopping cart |

---
