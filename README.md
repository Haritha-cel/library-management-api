# 📚 Library Management API

A RESTful Library Management System developed using **Java 17, Spring Boot, and MySQL**. This application provides APIs to manage books, library members, and borrowing transactions, with automated book availability tracking and data validation.

---

## ✨ Features

### 📖 Book Management
- Add, update, retrieve, and delete books.
- Search books by title, author, and category.
- Track total and available book copies.
- Prevent duplicate ISBN registration.
- Prevent reducing total copies below the number of currently borrowed copies.

### 👥 Member Management
- Register and update library members.
- Retrieve and delete member records.
- Search members by name.
- Prevent duplicate email registration.
- Validate member email addresses.

### 🔄 Borrowing Management
- Borrow available books.
- Return borrowed books.
- Automatically update book availability.
- Set borrowing dates and due dates.
- Track borrowing status (`BORROWED`, `RETURNED`).
- View borrowing records by member, book, or active status.
- Prevent borrowing when no copies are available.

### 🛡️ Additional Features
- RESTful API architecture.
- Spring Data JPA and Hibernate integration.
- MySQL database integration.
- Request validation using Jakarta Validation.
- Centralized exception handling.
- Swagger UI / OpenAPI documentation.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| ☕ Java 17 | Programming language |
| 🌱 Spring Boot 4.2.0 | Backend framework |
| 🌐 Spring WebMVC | REST API development |
| 🗄️ Spring Data JPA | Database operations |
| 🔄 Hibernate | ORM |
| 🐬 MySQL 8 | Relational database |
| 📦 Maven | Dependency management and build |
| 🛡️ Jakarta Validation | Request validation |
| 📖 Springdoc OpenAPI 3.0.1 | API documentation |
| 🧪 Postman | API testing |

---

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
src/main/java/com/haritha/library_management_api/
│
├── controller/       # REST API endpoints
│   ├── BookController.java
│   ├── MemberController.java
│   └── BorrowingController.java
│
├── entity/           # Database entities
│   ├── Book.java
│   ├── Member.java
│   ├── Borrowing.java
│   └── BorrowingStatus.java
│
├── repository/       # Database access layer
│   ├── BookRepository.java
│   ├── MemberRepository.java
│   └── BorrowingRepository.java
│
├── service/          # Business logic
│   ├── BookService.java
│   ├── MemberService.java
│   └── BorrowingService.java
│
├── exception/        # Global exception handling
│   └── GlobalExceptionHandler.java
│
└── LibraryManagementApiApplication.java
```

### 🔍 Architecture Responsibilities

- **Controller Layer:** Handles HTTP requests and API responses.
- **Service Layer:** Implements business logic and validation.
- **Repository Layer:** Performs database operations using Spring Data JPA.
- **Entity Layer:** Defines database entities and relationships.
- **Exception Layer:** Handles application exceptions centrally.

---

## 🗄️ Database Design

The application uses three main entities:

### 📖 Book
Stores book information, including:
- Title
- Author
- ISBN
- Category
- Total copies
- Available copies

### 👤 Member
Stores library member information, including:
- Name
- Email
- Phone number
- Registration date

### 🔄 Borrowing
Stores borrowing transactions and connects books with members. It includes:
- Book reference
- Member reference
- Borrowing date
- Due date
- Return date
- Borrowing status

### 🔗 Entity Relationships

- One book can have multiple borrowing records.
- One member can have multiple borrowing records.
- Each borrowing record belongs to one book and one member.

---

## 🔗 API Endpoints

Base URL: `http://localhost:8080`

### 📖 Book APIs — `/api/books`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/books` | Add a book |
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get a book by ID |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |
| GET | `/api/books/search/title?title={title}` | Search by title |
| GET | `/api/books/search/author?author={author}` | Search by author |
| GET | `/api/books/search/category?category={category}` | Search by category |

### 👥 Member APIs — `/api/members`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/members` | Register a member |
| GET | `/api/members` | Get all members |
| GET | `/api/members/{id}` | Get a member by ID |
| PUT | `/api/members/{id}` | Update a member |
| DELETE | `/api/members/{id}` | Delete a member |
| GET | `/api/members/search?name={name}` | Search members by name |

### 🔄 Borrowing APIs — `/api/borrowings`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/borrowings/borrow?bookId={bookId}&memberId={memberId}` | Borrow a book |
| PUT | `/api/borrowings/return/{borrowingId}` | Return a book |
| GET | `/api/borrowings` | Get all borrowing records |
| GET | `/api/borrowings/member/{memberId}` | Get borrowings by member |
| GET | `/api/borrowings/book/{bookId}` | Get borrowings by book |
| GET | `/api/borrowings/active` | Get active borrowings |

---

## ⚙️ Installation & Setup

### 📌 Prerequisites

Make sure you have installed:

- Java 17 or later
- MySQL 8 or later
- Git

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/Haritha-cel/library-management-api.git

cd library-management-api
```

### 2️⃣ Create the MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE library_management;
```

### 3️⃣ Configure Database Connection

Open:

`src/main/resources/application.properties`

Configure the following properties:

```properties
spring.application.name=library-management-api

spring.datasource.url=jdbc:mysql://localhost:3306/library_management
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

Set your MySQL password as an environment variable.

**Windows PowerShell:**

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

### 4️⃣ Run the Application

Execute:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

---

## 📖 API Documentation

This project uses **Swagger UI / OpenAPI** for interactive API documentation.

After starting the application, open:

🔗 Swagger UI:

http://localhost:8080/swagger-ui/index.html

🔗 OpenAPI JSON:

http://localhost:8080/v3/api-docs

You can explore endpoints, provide request data, and execute API operations directly through Swagger UI.

---

## 🧪 Testing

Run automated tests using Maven:

```powershell
.\mvnw.cmd clean test
```

The API has also been manually tested using Swagger UI and Postman.

### ✅ Verified Test Results

| Test Scenario | Expected HTTP Status | Result |
|---|---:|---|
| Create a book | 201 | ✅ Passed |
| Retrieve books | 200 | ✅ Passed |
| Register a member | 201 | ✅ Passed |
| Duplicate email registration | 400 | ✅ Passed |
| Duplicate email during update | 400 | ✅ Passed |
| Valid member update | 200 | ✅ Passed |
| Duplicate ISBN registration | 400 | ✅ Passed |
| Duplicate ISBN during update | 400 | ✅ Passed |
| Invalid book data | 400 | ✅ Passed |
| Retrieve non-existing book | 404 | ✅ Passed |
| Borrow an available book | 201 | ✅ Passed |
| Return a borrowed book | 200 | ✅ Passed |
| Borrowing unavailable book | 400 | ✅ Passed |
| Invalid book stock update | 400 | ✅ Passed |

### 📊 Latest Automated Test Result

```text
Tests run: 1
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

---

## 🚧 Future Enhancements

- 🔐 Implement authentication and role-based authorization.
- 📄 Add pagination and sorting.
- 🔔 Implement overdue borrowing notifications.
- 📦 Introduce dedicated DTOs for API requests and responses.
- 🧪 Expand automated unit and integration test coverage.

---

## 👨‍💻 Author

**Haritha Perera**

🎓 Computer Science Undergraduate

🔗 GitHub: [Haritha-cel](https://github.com/Haritha-cel)

---

⭐ If you find this project useful, consider giving the repository a star!

**Developed using Java, Spring Boot, and MySQL.**
