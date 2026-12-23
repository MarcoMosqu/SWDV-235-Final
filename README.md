# QuickOrder – Online Ordering System

A full-stack online ordering application built with **Java, Javalin, MyBatis, and MySQL**. This project demonstrates backend development skills, including authentication, role-based authorization, database integration, password security, and CRUD operations.

## Overview

QuickOrder is a web-based application that allows users to create accounts, manage their profiles, and manage online orders through an organized ordering system.

The application follows a controller-based architecture, separating HTTP request handling, business logic, and database operations to keep the code organized and maintainable.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming language |
| Javalin 7.2.3 | Web framework and REST endpoints |
| MySQL | Relational database |
| MyBatis | Database persistence and SQL mapping |
| HikariCP | Database connection pooling |
| JTE | Server-side HTML rendering |
| Bootstrap 5.3.8 | Frontend styling and responsive design |
| JavaScript | Client-side interactions |
| BCrypt | Password hashing |
| Maven | Dependency and project management |

## Key Features

### 1. Authentication and User Management
- User registration and login.
- Password hashing using BCrypt.
- Session-related authentication using cookies.
- User profile management.
- Account information updates.
- Logout functionality.

### 2. Role-Based Authorization
- Role-based access control for protected routes.
- Separate access permissions for different user roles.
- Route protection using Javalin's route configuration.
- Authentication checks before accessing protected resources.

### 3. Database Integration
- MySQL relational database integration.
- MyBatis mappers for database operations.
- HikariCP connection pooling.
- SQL queries using MyBatis annotations.
- Database operations organized through dedicated mapper interfaces.

### 4. Order Management
- Create new orders.
- Retrieve orders associated with the logged-in customer.
- View individual order details.
- Update existing orders.
- Cancel orders.
- Calculate order totals based on selected items.

### 5. Order Item Management
- Add items to an order.
- Remove items from an order.
- Update item quantities.
- Calculate individual item subtotals.
- Update the overall order total.
- Save order changes together.

### 6. User Interface
- Responsive interface using Bootstrap 5.3.8.
- Server-side rendering with JTE templates.
- Interactive order management.
- Account management pages.
- Order history and order detail views.
- Consistent navigation and styling.

## Project Architecture

The application uses a layered, controller-based structure to separate responsibilities.

```text
QuickOrder/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── edu/cwi/
│       │       ├── controllers/
│       │       │   ├── AuthController.java
│       │       │   ├── UsersController.java
│       │       │   ├── OrderController.java
│       │       │   └── OrderItemController.java
│       │       │
│       │       ├── data/
│       │       │   ├── UserMapper.java
│       │       │   ├── OrderMapper.java
│       │       │   └── OrderItemMapper.java
│       │       │
│       │       ├── models/
│       │       │
│       │       ├── config/
│       │       │
│       │       └── Main.java
│       │
│       └── jte/
│           └── jte/
│               ├── index.jte
│               ├── register.jte
│               ├── account.jte
│               ├── editAccount.jte
│               ├── myOrders.jte
│               └── orderDetails.jte
│
├── pom.xml
└── README.md
```

*Note: The directory structure above illustrates the main application components. Adjust folder names to match the actual repository structure.*

## Database Structure

The application uses a MySQL database with relational tables to manage users and orders.

Main database tables:

- **users:** Stores user account information and authentication details.
- **orders:** Stores order information, including customer association, order date, and total amount.
- **order_items:** Stores individual products associated with each order, including descriptions, prices, quantities, and subtotals.

## Installation and Setup

### Prerequisites

Make sure you have installed:

- Java JDK 17 or later.
- Apache Maven.
- MySQL Server.
- A MySQL database management tool (MySQL Workbench recommended).

### 1. Clone the repository

```bash
git clone https://github.com/MarcoMosqu/SWDV-235-Final/tree/final-project/swdv235
```

Navigate to the project directory:

```bash
cd SWDV-235-Final
```

### 2. Configure the database

Create a MySQL database for the application:

```sql
CREATE DATABASE online_orders;
```

Configure your database connection settings with your MySQL credentials.

Make sure your database configuration is not committed with real credentials.

### 3. Build the project

```bash
mvn clean install
```

### 4. Run the application

```bash
mvn exec:java
```

Alternatively, run the application's main class through your IDE.

### 5. Access the application

Open your browser and navigate to:

```text
http://localhost:7070
```

*Note: The database name, connection settings, and startup command should be adjusted to match your actual project configuration.*

## Skills Demonstrated

This project demonstrates practical experience with:

- Object-Oriented Programming (OOP) using Java.
- MVC-inspired and controller-based application architecture.
- RESTful HTTP methods and route handling.
- Authentication and authorization.
- Role-Based Access Control (RBAC).
- Secure password hashing with BCrypt.
- Relational database design and SQL.
- MyBatis ORM and database persistence.
- CRUD operations.
- Database connection pooling.
- Server-side rendering with JTE.
- Frontend integration using Bootstrap and JavaScript.
- Maven dependency management.
- Application debugging and error handling.

## Future Improvements

Potential enhancements for future versions:

- Automated unit and integration testing.
- Improved session management and cookie security.
- Centralized exception handling.
- Order status tracking.
- Payment gateway integration.
- Docker deployment.
- Cloud hosting and CI/CD integration.

## Author

**Marco Mosquera**

Software Development Student | Java Backend Development

This project was developed as part of my software development studies, focusing on practical backend development, database integration, application architecture, and secure web application design.

---

*QuickOrder – Building practical software solutions through Java and modern web technologies.*
