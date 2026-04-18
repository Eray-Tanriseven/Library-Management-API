# 📚 Library Management API

A simple and clean REST API built with Spring Boot to manage books in a library.

---

## 🚀 Features

- Create a new book
- Get all books
- Get a book by ID
- Update a book
- Delete a book
- Search books by author
- Search books by title
- Input validation
- Global exception handling
- Book status (AVAILABLE / BORROWED)

---

## 🛠 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- H2 Database
- Lombok
- Maven
- Swagger / OpenAPI

---

## 📌 API Endpoints

| Method | Endpoint | Description |
|--------|--------|------------|
| POST | `/api/books` | Create a new book |
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get book by ID |
| PUT | `/api/books/{id}` | Update book |
| DELETE | `/api/books/{id}` | Delete book |
| GET | `/api/books/search/author?author=value` | Search by author |
| GET | `/api/books/search/title?title=value` | Search by title |

---

## 🔍 Swagger UI

You can test all API endpoints using Swagger UI: http://localhost:8080/swagger-ui.html


Project Structure

controller  → Handles HTTP requests  
service     → Business logic  
repository  → Database access  
entity      → Data model  
exception   → Error handling  
