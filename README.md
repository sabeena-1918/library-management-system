# 📚 Library Management System

A RESTful Library Management System built using **Spring Boot**, **Spring Data JPA**, and **MySQL**. This project allows users to manage authors and books through CRUD operations, search books, and borrow/return books.

---

## 🚀 Features

- Add, update, delete, and view authors
- Add, update, delete, and view books
- Search books by title
- Borrow a book
- Return a book
- Input validation
- Global exception handling
- MySQL database integration
- RESTful APIs tested using Postman

---

## 🛠️ Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman
- Visual Studio Code
- Git & GitHub

---


## 🗄️ Database Setup

Create a MySQL database:

```sql
CREATE DATABASE librarydb;
```

Update your `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/librarydb
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_MYSQL_PASSWORD` with your MySQL root password.

---

## 📌 API Endpoints

### Author APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/authors` | Add Author |
| GET | `/api/authors` | Get All Authors |
| PUT | `/api/authors/{id}` | Update Author |
| DELETE | `/api/authors/{id}` | Delete Author |

### Book APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/books` | Add Book |
| GET | `/api/books` | Get All Books |
| PUT | `/api/books/{id}` | Update Book |
| DELETE | `/api/books/{id}` | Delete Book |
| GET | `/api/books/search?title=BookName` | Search Books |
| PUT | `/api/books/{id}/borrow` | Borrow Book |
| PUT | `/api/books/{id}/return` | Return Book |

---

## 🧪 Testing

All APIs were tested successfully using **Postman**.

---

## 📄 Sample Request

### Add Author

```json
{
  "name": "J. K. Rowling"
}
```

### Add Book

```json
{
  "title": "Harry Potter",
  "isbn": "9780439708180",
  "authorId": 1
}
```

---

## 📖 Learning Outcomes

Through this project, I learned:

- Spring Boot fundamentals
- REST API development
- CRUD operations
- Spring Data JPA
- Entity relationships (`@ManyToOne`)
- Request validation
- Exception handling
- MySQL integration
- Maven project management
- API testing with Postman
- Git and GitHub

---

## 👩‍💻 Author

**Sabeena**

This project was developed as part of my Java Full Stack Internship to practice backend development using Spring Boot, Spring Data JPA, and MySQL.
