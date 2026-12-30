# 🎮 Video Game Store API

**A Java Spring Boot capstone project focused on improving the backend of an online video game store.**

![Java](https://img.shields.io/badge/Java-Backend-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-REST_API-green)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue)
![Status](https://img.shields.io/badge/Status-In_Development-yellow)

## 📖 Project Overview

The **Video Game Store API** is a backend application built cation supports an online video game store where customers can
browse games, search for products, filter by categories, and interact
with the store through a frontend application.

This capstone focuses on improving an existing application by fixing
bugs, implementing new features, and testing API functionality.

## 🎯 Project Purpose

The purpose of this project is to strengthen my understanding of Java
backend development while gaining hands-on experience working with
an existing application.

Rather than developing everything from scratch, I am learning how to
identify problems, improve existing code, and implement new features.

Through this project, I am practicing:

- Java programming and object-oriented design
- Spring Boot REST API development
- MySQL database management
- Spring Data JPA
- Debugging existing applications
- Unit testing with JUnit and Mockito
- API testing with Insomnia
- GitHub version control and project management

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Backend programming |
| Spring Boot | REST API development |
| Spring Data JPA | Database operations |
| MySQL | Database management |
| Maven | Dependency management |
| JUnit | Unit testing |
| Mockito | Mocking dependencies |
| Insomnia | API testing |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## ✨ Application Features

### 🎮 Product Management

- View available video games and gaming products
- Retrieve products by ID
- Search for products
- Filter products by category
- Filter products by minimum and maximum price
- Filter products by subcategory
- Allow administrators to add products
- Allow administrators to update products
- Allow administrators to delete products

### 📂 Category Management

- View all product categories
- Retrieve individual categories
- View products belonging to specific categories
- Allow administrators to create categories
- Allow administrators to update categories
- Allow administrators to delete categories

### 🔐 User Authentication

- Register new users
- Log in to existing accounts
- Authenticate requests using JWT tokens
- Restrict certain operations to administrators

### 🐛 Bug Fixes

The project focuses on identifying and resolving bugs involving:

- Incorrect product search results
- Products missing from filtered searches
- Product stock updates not saving correctly

## 🏗️ Project Architecture

The application follows a layered Spring Boot architecture.

```text
Video-Game-Store
│
├── controllers
│   ├── AuthenticationController.java
│   ├── CategoriesController.java
│   └── ProductsController.java
│
├── models
│   ├── Category.java
│   ├── Product.java
│   ├── User.java
│   ├── Profile.java
│   └── CartItem.java
│
├── repository
│   ├── CategoryRepository.java
│   └── ProductRepository.java
│
├── service
│   ├── CategoryService.java
│   └── ProductService.java
│
└── resources
    └── application.properties
```

### How the Application Works

The application separates responsibilities into four layers:

1. **Controllers:** Handle HTTP requests and responses.
2. **Services:** Contain the application's business logic.
3. **Repositories:** Communicate with the database.
4. **Models:** Represent data stored in the database.

The application follows this process:

**Controller → Service → Repository → Database**

## 🌐 API Endpoints

### Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products` | Retrieve products |
| GET | `/products/{id}` | Retrieve a product |
| POST | `/products` | Add a product (Admin) |
| PUT | `/products/{id}` | Update a product (Admin) |
| DELETE | `/products/{id}` | Delete a product (Admin) |

### Categories

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/categories` | Retrieve categories |
| GET | `/categories/{id}` | Retrieve a category |
| GET | `/categories/{id}/products` | Retrieve products by category |
| POST | `/categories` | Create a category (Admin) |
| PUT | `/categories/{id}` | Update a category (Admin) |
| DELETE | `/categories/{id}` | Delete a category (Admin) |

### Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/register` | Register a user |
| POST | `/login` | Log in |

## 🚀 Getting Started

### Prerequisites

Before running the application, install:

- Java JDK
- IntelliJ IDEA
- MySQL Server
- MySQL Workbench
- Maven
- Insomnia

### Installation

**1. Clone the repository**

```bash
git clone <your-repository-url>
```

**2. Open the project**

Open the project in IntelliJ IDEA.

**3. Set up the database**

Locate the video game store SQL script inside the database folder.

Execute the script using MySQL Workbench.

**4. Configure the database**

Update your database connection in:

```text
src/main/resources/application.properties
```

**5. Run the application**

Start the Spring Boot application.

**6. Test the API**

Open Insomnia and send requests to:

```text
http://localhost:8080
```

## 🧪 Testing

The application is tested using:

- JUnit
- Mockito
- Insomnia
- MySQL Workbench

Testing focuses on:

- Product search functionality
- Product filtering
- Product stock updates
- Category management
- Administrator permissions
- Database operations

## 📚 What I Am Learning

This project is helping me become more confident in my understanding
of Java and backend development.

Some of the biggest areas I am improving include:

- Understanding how Spring Boot applications are structured
- Working with controllers, services, and repositories
- Writing cleaner and more organized Java code
- Debugging existing applications
- Understanding REST APIs
- Connecting Java applications to databases
- Writing unit tests
- Becoming more comfortable solving programming problems

## 🔮 Future Improvements

Potential features I would like to explore include:

- Game reviews and ratings
- Wishlists for favorite games
- Personalized game recommendations
- Improved product search
- Additional shopping cart features
- Improved user experience

## 👨‍💻 Developer

**Sincere Henderson**

Aspiring Software Developer | Java Developer | Future Game Developer

I'm passionate about technology, programming, and video games.

My long-term goal is to become a video game developer, and this
project is another step toward improving my programming skills
and gaining real-world development experience.
