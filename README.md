# 🏦 Banking System

A console-based Banking System developed in **Core Java** that simulates basic banking operations such as account creation, deposits, withdrawals, fund transfers, and transaction history. The project demonstrates object-oriented programming principles, Java Collections Framework, multithreading, exception handling, and file persistence.

---

## 📌 Features

- Create customer accounts with unique account numbers
- Deposit and withdraw money with validation
- Transfer funds between accounts
- View account balance
- Maintain transaction history
- Persist transactions to a file
- Thread-safe fund transfers using synchronization
- Custom exception handling for invalid operations

---

## 🛠️ Tech Stack

- Java 21
- Object-Oriented Programming (OOP)
- Collections Framework (`HashMap`, `ArrayList`, `Queue`)
- Multithreading (`Thread`, `Runnable`, `synchronized`)
- Exception Handling
- File I/O (`FileWriter`)
- Maven *(if used)*

---

## 🏗️ Project Structure

```
BankingSystem
│
├── BankApplication.java
├── model/
├── service/
├── exception/
├── threading/
├── util/
└── transactions.txt
```

---

## 📂 Architecture

```
User
   │
   ▼
BankApplication
   │
   ▼
BankService
   │
   ├── Account
   ├── Customer
   ├── Transaction
   │
   ▼
FileManager
```

---

## ⚙️ How It Works

1. The application starts with a console menu.
2. Users can create accounts and perform banking operations.
3. Business logic is handled in the service layer.
4. Transactions are stored in memory and written to a text file.
5. Concurrent transfers are synchronized to avoid race conditions.


## 🚀 Getting Started

Clone the repository:

```bash
git clone https://github.com/shahtanish/BankingSystem.git
```

Compile:

```bash
javac -d out BankApplication.java model/*.java service/*.java exception/*.java threading/*.java util/*.java
```

Run:

```bash
java -cp out BankApplication
```

---

## 📖 Key Concepts Demonstrated

- Object-Oriented Programming
- Encapsulation and Composition
- Collections Framework
- Multithreading and Synchronization
- Custom Exceptions
- File Handling
- Layered Design

---

## 🔮 Future Improvements

- Database integration (MySQL)
- JDBC implementation
- Spring Boot REST API
- User authentication
- Unit testing with JUnit
- Logging framework
- Docker support

---

## 👤 Author

**Tanish Shah**

- GitHub: https://github.com/shahtanish

---

## 📄 License

This project is intended for learning and demonstration purposes.
