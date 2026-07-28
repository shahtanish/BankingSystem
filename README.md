# 🏦 Banking System — Console Application

# 🏦 Banking System — Console Application

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![OOP](https://img.shields.io/badge/OOP-Concepts-blueviolet?style=for-the-badge)
![Collections](https://img.shields.io/badge/Collections-Framework-green?style=for-the-badge)
![Threads](https://img.shields.io/badge/Multithreading-Concurrency-red?style=for-the-badge)
![File I/O](https://img.shields.io/badge/File_I/O-Persistence-blue?style=for-the-badge)
![Exception](https://img.shields.io/badge/Custom-Exceptions-critical?style=for-the-badge)

**A console-based Banking System built using Core Java, demonstrating OOP, Collections Framework, Multithreading, File I/O, Custom Exceptions, and Layered Architecture.**

</div>

---

## 📖 Overview

This is a **console-based Banking Application** built entirely in **Core Java** (no frameworks, no databases). It simulates real-world banking operations — account creation, deposits, withdrawals, fund transfers, and transaction history — using only Java fundamentals.

The project demonstrates how core Java concepts work together in a real application:

- **OOP** — Encapsulation, Abstraction, Constructors, `toString()`
- **Collections Framework** — `HashMap`, `ArrayList`, `LinkedList (Queue)`
- **Multithreading** — `Thread`, `Runnable`, `synchronized`, `join()`
- **Exception Handling** — Custom checked exceptions with `try-catch`
- **File I/O** — Persistent transaction logging with `FileWriter`
- **Utility Classes** — Static methods, helper classes, validation

---

## 🚀 Features

✅ Create Customer Account (Auto-generated Account Numbers)

✅ Deposit Money (with Validation)

✅ Withdraw Money (with Balance Check)

✅ Transfer Money Between Accounts (Thread-Safe)

✅ View Account Balance

✅ Transaction History (In-Memory + File Persistence)

✅ Concurrent Transfers using Multithreading

✅ Custom Exception Handling

✅ File-Based Transaction Logging (`transactions.txt`)

✅ Input Validation (Amount, Phone Number)

---

## 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming Language |
| OOP | Encapsulation, Constructors, Abstraction |
| Collections Framework | `HashMap`, `ArrayList`, `Queue (LinkedList)` |
| Multithreading | `Thread`, `Runnable`, `synchronized`, `join()` |
| Exception Handling | Custom Checked Exceptions |
| File I/O | `FileWriter` for persistent logging |
| Scanner | Console-based user input |
| `java.time` | `LocalDateTime` for timestamps |

---

## 🏗 Project Architecture

```
                  User (Console)
                       │
                       ▼
               BankApplication.java
              (main method + menu loop)
                       │
                       ▼
               BankService.java
            (Business Logic Layer)
           ┌───────────┼───────────┐
           │           │           │
           ▼           ▼           ▼
     Account.java  Transaction.java  Customer.java
      (Model)        (Model)         (Model)
           │
           ▼
  ┌────────┴────────┐
  │                 │
  ▼                 ▼
FileManager    AccountGenerator
(File I/O)     (Utility)
```

---

## 📂 Project Structure

```
BankingSystem
│
├── BankApplication.java          ← Entry point (main method + menu)
│
├── model/
│      ├── Account.java           ← Account entity (synchronized methods)
│      ├── Customer.java          ← Customer entity
│      └── Transaction.java       ← Transaction record
│
├── service/
│      ├── BankService.java       ← Core business logic (deposit, withdraw, transfer)
│      └── TransactionService.java ← Transaction history management
│
├── exception/
│      ├── InsufficientBalanceException.java  ← Custom checked exception
│      └── InvalidAmountException.java        ← Custom checked exception
│
├── threading/
│      ├── TransferThread.java    ← Runnable for concurrent transfers
│      └── TransferTask.java      ← Alternative Runnable implementation
│
├── util/
│      ├── AccountGenerator.java  ← Auto-increment account number generator
│      ├── FileManager.java       ← File I/O (write transactions to file)
│      └── Validation.java        ← Input validation helpers
│
└── transactions.txt              ← Persistent transaction log
```

---

## 🗄 Data Model

### Customer

| Field | Type | Description |
|-------|------|-------------|
| customerId | `int` | Unique customer ID |
| name | `String` | Customer name |
| phone | `String` | 10-digit phone number |

### Account

| Field | Type | Description |
|-------|------|-------------|
| accountNumber | `int` | Auto-generated (starts at 1001) |
| customer | `Customer` | Linked customer object |
| balance | `double` | Current account balance |

### Transaction

| Field | Type | Description |
|-------|------|-------------|
| type | `String` | "Deposit" / "Withdraw" / "Transfer" |
| amount | `double` | Transaction amount |
| dateTime | `LocalDateTime` | Timestamp of transaction |

### Relationships

```
Customer (1) ──────── Account (1)
                         │
                         │ generates
                         ▼
                   Transaction (Many)
                         │
                         │ persisted to
                         ▼
                   transactions.txt
```

---

## 📡 Menu Operations

| Option | Operation | Method Called |
|--------|-----------|--------------|
| 1 | Deposit | `BankService.deposit()` |
| 2 | Withdraw | `BankService.withdraw()` |
| 3 | Transfer | `BankService.transfer()` |
| 4 | Check Balance | `BankService.showBalance()` |
| 5 | Transaction History | `BankService.showTransactions()` |
| 6 | Thread Demo | Creates 2 threads → concurrent transfers |
| 7 | Exit | `System.exit(0)` |

---

## 🔥 Core Java Concepts Demonstrated

| Concept | Where Used |
|---------|------------|
| **OOP — Encapsulation** | All model classes (private fields + public getters) |
| **OOP — Constructors** | `Account`, `Customer`, `Transaction` |
| **OOP — `toString()`** | All model classes override `toString()` |
| **HashMap** | `BankService.accounts` — stores accounts by account number |
| **ArrayList** | `BankService.transactions` — stores transaction history |
| **Queue (LinkedList)** | `BankService.pendingTransfers` — tracks pending transfers |
| **Custom Exceptions** | `InvalidAmountException`, `InsufficientBalanceException` |
| **Checked Exceptions** | Both extend `Exception` (must be caught or declared) |
| **try-catch** | `BankApplication` catches exceptions from service layer |
| **Multi-catch** | `catch (InvalidAmountException \| InsufficientBalanceException e)` |
| **throws clause** | `deposit()`, `withdraw()`, `transfer()` declare exceptions |
| **Multithreading** | `TransferThread` implements `Runnable` |
| **synchronized** | `Account.deposit()`, `Account.withdraw()`, `BankService.transfer()` |
| **Thread.join()** | Main thread waits for transfer threads to complete |
| **File I/O** | `FileManager.save()` writes to `transactions.txt` |
| **FileWriter (append)** | `new FileWriter("transactions.txt", true)` |
| **Static methods** | `AccountGenerator.generateAccountNumber()`, `Validation` methods |
| **Static variable** | `AccountGenerator.accountNumber` (shared counter) |
| **LocalDateTime** | Timestamps in `Transaction` |
| **Scanner** | Console input in `BankApplication` |
| **String.matches()** | Regex validation in `Validation.isValidPhone()` |

---

## 📷 Screenshots

### Console Menu

```
(Add Screenshot Here)
```

### Transaction History

```
(Add Screenshot Here)
```

### Transactions File

```
(Add Screenshot Here)
```

---

## ⚙️ Installation

**Clone Repository**

```bash
git clone https://github.com/shahtanish/BankingSystem.git
```

**Move to Project**

```bash
cd BankingSystem
```

**Compile**

```bash
javac -d out BankApplication.java model/*.java service/*.java exception/*.java threading/*.java util/*.java
```

**Run**

```bash
java -cp out BankApplication
```

---

## 💡 Future Improvements

- Interface-based Service layer
- Enum for Transaction types
- Try-with-resources for FileManager
- BufferedReader for reading transaction history from file
- `ExecutorService` instead of raw threads
- Generics-based repository
- Unit Testing with JUnit 5
- Logging with `java.util.logging`

---

## 👨‍💻 Author

**Tanish Shah**

💼 LinkedIn: [linkedin.com/in/shah-tanish](https://linkedin.com/in/shah-tanish)

🐙 GitHub: [github.com/shahtanish](https://github.com/shahtanish)

---

## ⭐ If you found this project useful

Please consider giving it a **Star ⭐** on GitHub.

---
---
---

# 🎯 Banking System — Complete Interview Preparation Guide

---

## 📋 Project Overview (One-Liner for Interview)

> *"I built a console-based Banking System using Core Java. It manages customer accounts, deposits, withdrawals, and fund transfers using OOP, Collections Framework (HashMap, ArrayList, Queue), Multithreading with synchronized methods for thread-safe transfers, Custom Checked Exceptions for validation, and File I/O for persistent transaction logging."*

---

## 🗂️ Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming Language |
| OOP (Encapsulation) | Private fields, public getters, constructors |
| `HashMap<Integer, Account>` | Account storage (key = account number) |
| `ArrayList<Transaction>` | Transaction history |
| `Queue<String>` (LinkedList) | Pending transfer tracking |
| `Thread` + `Runnable` | Concurrent fund transfers |
| `synchronized` | Thread safety on shared resources |
| Custom Exceptions | `InvalidAmountException`, `InsufficientBalanceException` |
| `FileWriter` | Persistent transaction logging |
| `Scanner` | Console input |
| `LocalDateTime` | Transaction timestamps |
| Regex (`String.matches()`) | Phone number validation |

---

## 🏗️ Project Architecture (Layered Pattern)

```
┌─────────────────────────────────────────────────────────────┐
│                    USER (Console Terminal)                    │
│             Types menu choice + enters amounts               │
└─────────────────────────┬───────────────────────────────────┘
                          │ Scanner reads input
                          ▼
┌─────────────────────────────────────────────────────────────┐
│              APPLICATION Layer (BankApplication.java)         │
│                                                              │
│  • main() method — entry point                               │
│  • Creates Customer, Account objects                         │
│  • Infinite while(true) loop — displays menu                 │
│  • switch(choice) — routes to correct operation              │
│  • try-catch — handles custom exceptions                     │
│  • Thread creation for concurrent transfer demo              │
└─────────────────────────┬───────────────────────────────────┘
                          │ Method calls
                          ▼
┌─────────────────────────────────────────────────────────────┐
│              SERVICE Layer (BankService.java)                 │
│                                                              │
│  • Contains ALL business logic                               │
│  • HashMap<Integer, Account> accounts → account storage      │
│  • ArrayList<Transaction> transactions → history             │
│  • Queue<String> pendingTransfers → transfer queue           │
│  • deposit() → validates amount, updates balance, logs       │
│  • withdraw() → validates amount + balance, logs             │
│  • transfer() → synchronized, withdraw + deposit atomically  │
│  • showBalance(), showTransactions()                         │
└─────────────────────────┬───────────────────────────────────┘
                          │ Uses model objects
                          ▼
┌─────────────────────────────────────────────────────────────┐
│               MODEL Layer (model/ package)                    │
│                                                              │
│  Account.java                                                │
│  • accountNumber, customer, balance                          │
│  • synchronized deposit(), withdraw(), getBalance()          │
│                                                              │
│  Customer.java                                               │
│  • customerId, name, phone                                   │
│                                                              │
│  Transaction.java                                            │
│  • type, amount, dateTime (LocalDateTime.now())              │
└─────────────────────────┬───────────────────────────────────┘
                          │ Persists via
                          ▼
┌─────────────────────────────────────────────────────────────┐
│              UTILITY Layer (util/ package)                    │
│                                                              │
│  FileManager.java                                            │
│  • save(String text) → FileWriter appends to transactions.txt│
│                                                              │
│  AccountGenerator.java                                       │
│  • static int counter starting at 1001                       │
│  • generateAccountNumber() → returns counter++               │
│                                                              │
│  Validation.java                                             │
│  • isValidAmount(double) → amount > 0                        │
│  • isValidPhone(String) → regex \\d{10}                      │
└─────────────────────────────────────────────────────────────┘
```

---

## 🚀 COMPLETE EXECUTION FLOW — From Start to Finish

### PHASE 1: Application Startup (What happens when you run `java BankApplication`?)

```
Step 1: JVM loads BankApplication.class
         ↓
Step 2: JVM calls main(String[] args)
         ↓
Step 3: Scanner sc = new Scanner(System.in)
         → Scanner wraps System.in to read console input
         ↓
Step 4: BankService bank = new BankService()
         → Creates:
           ├─ HashMap<Integer, Account> accounts = new HashMap<>()
           ├─ ArrayList<Transaction> transactions = new ArrayList<>()
           └─ Queue<String> pendingTransfers = new LinkedList<>()
         ↓
Step 5: Customer c1 = new Customer(1, "Tanish", "9876543210")
         → Constructor sets customerId=1, name="Tanish", phone="9876543210"
         ↓
Step 6: Customer c2 = new Customer(2, "Rahul", "9999999999")
         ↓
Step 7: Account a1 = bank.createAccount(c1)
         → AccountGenerator.generateAccountNumber() returns 1001
         → new Account(1001, c1) created with balance = 0
         → accounts.put(1001, a1) → stored in HashMap
         ↓
Step 8: Account a2 = bank.createAccount(c2)
         → AccountGenerator.generateAccountNumber() returns 1002
         → accounts.put(1002, a2) → stored in HashMap
         ↓
Step 9: bank.deposit(a1.getAccountNumber(), 10000)
         → amount > 0 ✓ → a1.balance becomes 10000
         → Transaction("Deposit", 10000) added to ArrayList
         → FileManager.save() writes "Deposit | ₹10000.0 | 2026-..." to transactions.txt
         ↓
Step 10: while(true) loop starts → Menu displayed
         ↓
✅ Application is ready. Waiting for user input.
```

---

### PHASE 2: Handling Deposit (User selects option 1)

```
Step 1: User types: 1
         → switch(choice) matches case 1
         ↓
Step 2: sc.nextDouble() reads amount from console (e.g., 5000)
         ↓
Step 3: bank.deposit(a1.getAccountNumber(), 5000)
         ↓
Step 4: Inside deposit():
         ├─ if (amount <= 0) → NO → amount is 5000, valid
         ├─ accounts.get(1001) → returns Account a1
         ├─ a1.deposit(5000) → synchronized method
         │    └─ balance += 5000 → balance is now 15000
         ├─ new Transaction("Deposit", 5000) → dateTime = LocalDateTime.now()
         ├─ transactions.add(t) → added to ArrayList
         └─ FileManager.save("Deposit | ₹5000.0 | 2026-07-28T...") 
              └─ FileWriter opens transactions.txt in APPEND mode
              └─ Writes line + "\n"
              └─ FileWriter closed
         ↓
Step 5: Control returns to menu loop
```

---

### PHASE 3: Handling Withdrawal with Insufficient Balance (Error Flow)

```
Step 1: User types: 2, then enters 50000
         ↓
Step 2: bank.withdraw(1001, 50000)
         ↓
Step 3: Inside withdraw():
         ├─ if (amount <= 0) → NO (50000 > 0)
         ├─ accounts.get(1001) → returns Account a1
         ├─ a1.withdraw(50000) → synchronized method
         │    └─ if (balance >= amount) → 15000 >= 50000? → NO
         │    └─ returns false
         ├─ success = false
         └─ throws InsufficientBalanceException("Insufficient Balance")
         ↓
Step 4: Exception propagates to BankApplication.main()
         ↓
Step 5: BUT... main() doesn't have try-catch for case 2!
         → throws clause on main() → "throws Exception"
         → Exception would terminate the program
         ↓
⚠️ This is actually a bug — case 2 should have try-catch like case 1
```

---

### PHASE 4: Transfer with Multithreading (User selects option 6)

```
Step 1: User types: 6
         ↓
Step 2: Two Runnable tasks created:
         ├─ task1 = new TransferThread(bank, 1001, 1002, 1000)
         └─ task2 = new TransferThread(bank, 1001, 1002, 1500)
         ↓
Step 3: Two Thread objects created:
         ├─ t1 = new Thread(task1)  → Thread state: NEW
         └─ t2 = new Thread(task2)  → Thread state: NEW
         ↓
Step 4: t1.start() → Thread state: RUNNABLE
         └─ JVM creates OS-level thread
         └─ JVM calls task1.run() on new thread
         ↓
Step 5: t2.start() → Thread state: RUNNABLE
         └─ JVM creates OS-level thread
         └─ JVM calls task2.run() on new thread
         ↓
Step 6: t1.join() → Main thread BLOCKS until t1 finishes
         t2.join() → Main thread BLOCKS until t2 finishes
         ↓

INSIDE THREAD t1 (runs concurrently):
  ├─ bankService.transfer(1001, 1002, 1000)
  ├─ transfer() is SYNCHRONIZED → t1 acquires lock on BankService object
  │    ├─ pendingTransfers.offer("Transfer Started") → added to Queue
  │    ├─ withdraw(1001, 1000) → a1.balance: 15000 → 14000
  │    ├─ deposit(1002, 1000) → a2.balance: 0 → 1000
  │    ├─ new Transaction("Transfer", 1000) → logged
  │    └─ pendingTransfers.poll() → removed from Queue
  ├─ t1 RELEASES lock
  └─ prints "Thread-0 Transfer Successful"

INSIDE THREAD t2 (waits for t1's lock, then runs):
  ├─ bankService.transfer(1001, 1002, 1500)
  ├─ transfer() is SYNCHRONIZED → t2 acquires lock (after t1 releases)
  │    ├─ pendingTransfers.offer("Transfer Started")
  │    ├─ withdraw(1001, 1500) → a1.balance: 14000 → 12500
  │    ├─ deposit(1002, 1500) → a2.balance: 1000 → 2500
  │    ├─ new Transaction("Transfer", 1500) → logged
  │    └─ pendingTransfers.poll()
  ├─ t2 RELEASES lock
  └─ prints "Thread-1 Transfer Successful"

Step 7: Both threads finished → main thread unblocks
         ↓
Step 8: Control returns to menu loop
```

---

### PHASE 5: What Happens Without `synchronized`?

```
WITHOUT synchronized on transfer():

  Thread t1                        Thread t2
  ─────────                        ─────────
  withdraw(1001, 1000)             
  balance = 15000 - 1000 = 14000   withdraw(1001, 1500)
                                   balance = 14000 - 1500 = 12500
  deposit(1002, 1000)              
  a2.balance = 0 + 1000 = 1000     deposit(1002, 1500)
                                   a2.balance = 1000 + 1500 = 2500

  ✅ This seems OK... but what if timing is worse:

  Thread t1                        Thread t2
  ─────────                        ─────────
  reads balance = 15000            reads balance = 15000
  balance = 15000 - 1000 = 14000   balance = 15000 - 1500 = 13500
  writes balance = 14000           writes balance = 13500 ← OVERWRITES!

  ❌ RACE CONDITION! ₹1000 withdrawal is LOST!
  Expected: 15000 - 1000 - 1500 = 12500
  Actual:   13500 (wrong!)

WITH synchronized:
  → Only ONE thread can execute transfer() at a time
  → No race condition possible
  → Data remains consistent
```

---

## 📁 File-by-File Explanation

### 1. BankApplication.java

**Purpose:** Entry point — contains `main()` method + interactive menu.

```
What it does:
• Creates Scanner for console input
• Creates BankService (the "brain" of the app)
• Creates 2 Customers and 2 Accounts
• Initial deposit of ₹10000 to Account 1
• while(true) infinite loop → displays menu
• switch(choice) → routes to correct BankService method
• try-catch for custom exceptions (case 1)
• Thread creation and join() for concurrent transfer demo (case 6)
• System.exit(0) to terminate (case 7)
```

**Core Java concepts used:**
- `main()` method — JVM entry point
- `Scanner` — reading console input
- `switch` statement — menu routing
- `try-catch` — exception handling
- `Thread`, `Runnable`, `start()`, `join()` — multithreading
- `while(true)` — infinite loop pattern
- `System.exit(0)` — JVM termination

---

### 2. Account.java (model/)

**Purpose:** Represents a bank account — the core entity.

```java
private int accountNumber;    // Auto-generated by AccountGenerator
private Customer customer;    // Composition — Account HAS-A Customer
private double balance;       // Initialized to 0

synchronized deposit(amount)  // Thread-safe — only one thread at a time
synchronized withdraw(amount) // Thread-safe — checks balance before deducting
synchronized getBalance()     // Thread-safe — reads consistent value
```

**Core Java concepts used:**
- **Encapsulation** — private fields, public getters
- **Composition** — Account contains Customer object (HAS-A relationship)
- **Constructor** — initializes accountNumber, customer, balance=0
- **`synchronized` methods** — thread safety (monitor lock on `this` object)
- **`toString()` override** — custom string representation
- **Return type `boolean`** — withdraw returns true/false for success/failure

---

### 3. Customer.java (model/)

**Purpose:** Represents a bank customer.

```java
private int customerId;
private String name;
private String phone;
```

**Core Java concepts used:**
- **Encapsulation** — private fields, public getters (no setters = immutable after construction)
- **Constructor** — parameterized constructor
- **`toString()` override** — `"1 | Tanish | 9876543210"`

---

### 4. Transaction.java (model/)

**Purpose:** Represents a single transaction record.

```java
private String type;           // "Deposit", "Withdraw", "Transfer"
private double amount;
private LocalDateTime dateTime; // Set to LocalDateTime.now() in constructor
```

**Core Java concepts used:**
- **`java.time.LocalDateTime`** — modern date/time API (Java 8+)
- **`LocalDateTime.now()`** — captures current timestamp
- **Constructor** — sets type, amount, and auto-generates dateTime
- **`toString()` override** — `"Deposit | ₹5000.0 | 2026-07-28T18:30:00"`

---

### 5. BankService.java (service/)

**Purpose:** Core business logic — the most important class.

```java
HashMap<Integer, Account> accounts       // Key = accountNumber, Value = Account
ArrayList<Transaction> transactions      // All transaction records
Queue<String> pendingTransfers           // Tracks pending transfers (LinkedList)
```

**Methods:**

| Method | What It Does |
|--------|-------------|
| `createAccount(Customer)` | Generates account number, creates Account, stores in HashMap |
| `getAccount(int)` | Retrieves account from HashMap by key |
| `deposit(int, double)` | Validates amount → updates balance → logs transaction |
| `withdraw(int, double)` | Validates amount → checks balance → deducts → logs |
| `transfer(int, int, double)` | **synchronized** — withdraw from A → deposit to B → logs |
| `showBalance(int)` | Prints account details |
| `showTransactions()` | Iterates ArrayList → prints all transactions |

**Core Java concepts used:**
- **HashMap** — O(1) account lookup by account number
- **ArrayList** — ordered transaction history
- **Queue (LinkedList)** — FIFO for pending transfers (`offer()` / `poll()`)
- **`synchronized` method** — `transfer()` is thread-safe
- **Custom exceptions** — throws `InvalidAmountException`, `InsufficientBalanceException`
- **`throws` clause** — declares checked exceptions in method signature
- **Composition** — BankService HAS-A HashMap, ArrayList, Queue

---

### 6. TransactionService.java (service/)

**Purpose:** Separate transaction history manager (alternative design).

```java
ArrayList<Transaction> history

add(Transaction)    → history.add()
showHistory()       → iterates and prints, handles empty case
```

**Core Java concepts used:**
- **ArrayList** — dynamic array for storing history
- **`isEmpty()` check** — graceful handling of empty list
- **Enhanced for loop** — `for(Transaction t : history)`

---

### 7. InsufficientBalanceException.java (exception/)

**Purpose:** Custom checked exception thrown when withdrawal exceeds balance.

```java
public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);  // Passes message to Exception constructor
    }
}
```

**Why `extends Exception` (checked) and not `extends RuntimeException` (unchecked)?**
- Checked exception → compiler FORCES caller to handle it (`try-catch` or `throws`)
- This is intentional — insufficient balance is a **recoverable, expected** scenario
- The caller can show the error message and let the user try again

---

### 8. InvalidAmountException.java (exception/)

**Purpose:** Custom checked exception thrown when amount ≤ 0.

Same pattern as InsufficientBalanceException. Checked exception to force validation at compile time.

---

### 9. TransferThread.java (threading/)

**Purpose:** Implements `Runnable` to execute fund transfers on a separate thread.

```java
public class TransferThread implements Runnable {
    private BankService bankService;
    private int fromAccount, toAccount;
    private double amount;

    @Override
    public void run() {
        try {
            bankService.transfer(fromAccount, toAccount, amount);
            System.out.println(Thread.currentThread().getName() + " Transfer Successful");
        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

**Core Java concepts used:**
- **`Runnable` interface** — defines task to run on a thread
- **`run()` method** — the code that executes on the new thread
- **`Thread.currentThread().getName()`** — gets the name of the running thread
- **Multi-catch** — `catch (ExceptionA | ExceptionB e)` — Java 7+ feature

---

### 10. TransferTask.java (threading/)

**Purpose:** Alternative Runnable implementation (identical to TransferThread).

This demonstrates that you can have **multiple Runnable implementations** for different use cases (even if currently identical). In a real project, TransferTask could use `ExecutorService` instead of raw threads.

---

### 11. AccountGenerator.java (util/)

**Purpose:** Auto-generates unique account numbers.

```java
private static int accountNumber = 1001;

public static int generateAccountNumber() {
    return accountNumber++;  // Returns current value, THEN increments
}
```

**Core Java concepts used:**
- **`static` variable** — shared across ALL calls (class-level, not instance-level)
- **`static` method** — called via `AccountGenerator.generateAccountNumber()` (no object needed)
- **Post-increment (`++`)** — returns 1001 first, then becomes 1002

---

### 12. FileManager.java (util/)

**Purpose:** Writes transaction records to `transactions.txt`.

```java
public static void save(String text) {
    try {
        FileWriter writer = new FileWriter("transactions.txt", true); // true = APPEND mode
        writer.write(text + "\n");
        writer.close();
    } catch (IOException e) {
        System.out.println("Unable to save file.");
    }
}
```

**Core Java concepts used:**
- **File I/O** — `java.io.FileWriter`
- **Append mode** — `new FileWriter("file.txt", true)` → appends instead of overwriting
- **`IOException`** — checked exception from file operations
- **`try-catch`** — handles file write failures gracefully

---

### 13. Validation.java (util/)

**Purpose:** Input validation utility methods.

```java
public static boolean isValidAmount(double amount) {
    return amount > 0;
}

public static boolean isValidPhone(String phone) {
    return phone.matches("\\d{10}"); // Exactly 10 digits
}
```

**Core Java concepts used:**
- **Static utility methods** — no object needed, called as `Validation.isValidAmount()`
- **`String.matches(regex)`** — regex pattern matching
- **`\\d{10}`** — regex: exactly 10 digits (0-9)

---

### 14. transactions.txt

**Purpose:** Persistent transaction log file (written by FileManager).

```
Deposit | ₹10000.0 | 2026-07-19T19:06:14.298230
Withdraw | ₹1000.0 | 2026-07-19T19:06:28.946103
Transfer | ₹1000.0 | 2026-07-19T19:06:28.946854
```

Each line = one Transaction's `toString()` output.

---

## 🔑 Key Core Java Concepts You MUST Know

### 1. What is OOP? How does this project use it?

**OOP = Object-Oriented Programming.** Everything revolves around objects.

In this project:
- **Encapsulation** — All fields are `private`, accessed via `public` getters. Balance cannot be directly modified from outside.
- **Abstraction** — `BankService` hides the complexity of deposit/withdraw/transfer. The main class just calls `bank.deposit()`.
- **Composition (HAS-A)** — Account HAS-A Customer. BankService HAS-A HashMap of Accounts.
- **Constructors** — Every model class has a parameterized constructor.
- **`toString()` override** — Every model class provides a meaningful string representation.

---

### 2. What is the Collections Framework?

Collections are data structures provided by `java.util`. This project uses three:

| Collection | Implementation | Usage | Why This One? |
|------------|---------------|-------|---------------|
| `Map` | `HashMap<Integer, Account>` | Account storage | O(1) lookup by account number |
| `List` | `ArrayList<Transaction>` | Transaction history | Ordered, index-based access |
| `Queue` | `LinkedList<String>` | Pending transfers | FIFO — first in, first out |

**HashMap internals (interview favorite):**
```
accounts.put(1001, account)

1. hashCode() of key 1001 is calculated
2. Hash → bucket index (array position)
3. Account stored as Entry(key=1001, value=account)
4. accounts.get(1001) → O(1) average time
```

**ArrayList vs LinkedList:**
```
ArrayList  → backed by array → fast get(index) O(1), slow insert/delete middle O(n)
LinkedList → backed by doubly-linked list → slow get(index) O(n), fast insert/delete O(1)
```

---

### 3. What is the difference between Checked and Unchecked Exceptions?

```
                  Throwable
                 /         \
             Exception    Error (OutOfMemoryError — don't catch)
            /         \
    Checked            RuntimeException (Unchecked)
    Exception              │
    │                      ├── NullPointerException
    ├── IOException        ├── ArrayIndexOutOfBoundsException
    ├── SQLException       ├── ArithmeticException
    ├── InsufficientBalanceException (YOUR custom)
    └── InvalidAmountException (YOUR custom)
```

| | Checked | Unchecked |
|--|---------|-----------|
| Extends | `Exception` | `RuntimeException` |
| Compiler forces handling? | ✅ Yes (`try-catch` or `throws`) | ❌ No |
| When to use | Expected, recoverable situations | Programming bugs |
| Your project | `InsufficientBalanceException`, `InvalidAmountException` | — |

---

### 4. What is Multithreading? How does `synchronized` work?

**Thread = independent path of execution within a program.**

In your project:
```java
Thread t1 = new Thread(new TransferThread(bank, 1001, 1002, 1000));
Thread t2 = new Thread(new TransferThread(bank, 1001, 1002, 1500));
t1.start();  // t1 runs concurrently
t2.start();  // t2 runs concurrently
t1.join();   // main thread waits for t1
t2.join();   // main thread waits for t2
```

**`synchronized` keyword:**
```
When a thread enters a synchronized method:
1. It acquires the MONITOR LOCK on the object (intrinsic lock)
2. No other thread can enter ANY synchronized method on that SAME object
3. When it exits, it releases the lock
4. Waiting thread can now acquire the lock

In your project:
• transfer() is synchronized on BankService object
• deposit(), withdraw(), getBalance() are synchronized on Account object
• This prevents race conditions during concurrent transfers
```

**Thread Lifecycle in your project:**
```
NEW → (start()) → RUNNABLE → (running) → TERMINATED
                      ↑↓
              BLOCKED (waiting for synchronized lock)
              WAITING (join() on another thread)
```

---

### 5. What is File I/O? How does FileWriter work?

```java
FileWriter writer = new FileWriter("transactions.txt", true);
//                                                      ^^^^
//                                              true = APPEND mode
//                                              false = OVERWRITE mode (default)

writer.write("Deposit | ₹5000.0 | 2026-07-28T18:30\n");
writer.close();  // Flushes buffer and releases OS file handle
```

**Why is `writer.close()` important?**
- Without `close()`, data might stay in the buffer and never reach the file
- The OS file handle is not released → resource leak
- **Better practice:** Use try-with-resources:
```java
try (FileWriter writer = new FileWriter("transactions.txt", true)) {
    writer.write(text + "\n");
}  // auto-closed here, even if exception occurs
```

---

### 6. What is `static`? How is it used here?

**`static` = belongs to the CLASS, not to any instance.**

```java
// AccountGenerator.java
private static int accountNumber = 1001;  // Shared across ALL calls
public static int generateAccountNumber() { return accountNumber++; }

// Called WITHOUT creating an object:
int num = AccountGenerator.generateAccountNumber(); // returns 1001
int num2 = AccountGenerator.generateAccountNumber(); // returns 1002
```

**Static variable vs Instance variable:**
```
static variable                     instance variable
─────────────                       ─────────────────
One copy per CLASS                  One copy per OBJECT
Shared by all instances             Unique to each instance
AccountGenerator.accountNumber      account.balance
```

---

### 7. What is the Queue interface? How is LinkedList used as a Queue?

```java
Queue<String> pendingTransfers = new LinkedList<>();

pendingTransfers.offer("Transfer Started");  // Adds to the END (enqueue)
pendingTransfers.poll();                     // Removes from the FRONT (dequeue)
pendingTransfers.peek();                     // Views front without removing
```

**Why Queue for pendingTransfers?**
- FIFO (First In, First Out) — transfers are processed in order
- `offer()` / `poll()` return `null` on failure instead of throwing exceptions
- `add()` / `remove()` throw exceptions on failure — avoid these in production

---

### 8. What is Composition (HAS-A) vs Inheritance (IS-A)?

**Your project uses Composition:**
```
Account HAS-A Customer         (Account contains a Customer object)
BankService HAS-A HashMap      (BankService contains a HashMap)
BankService HAS-A ArrayList    (BankService contains an ArrayList)
BankService HAS-A Queue        (BankService contains a Queue)
```

**Your project uses Inheritance:**
```
InsufficientBalanceException IS-A Exception
InvalidAmountException IS-A Exception
TransferThread IS-A Runnable (implements interface)
```

---

### 9. What is the `Runnable` interface vs extending `Thread`?

| | `implements Runnable` | `extends Thread` |
|--|----------------------|-------------------|
| Your project | ✅ TransferThread, TransferTask | ❌ Not used |
| Can extend another class? | ✅ Yes (Java allows multiple interfaces) | ❌ No (single inheritance) |
| Separation of concerns | ✅ Task logic separate from thread management | ❌ Tightly coupled |
| Sharing | ✅ Same Runnable can be shared across threads | ❌ Each Thread is its own task |
| Best practice | ✅ Preferred | ❌ Avoid |

---

### 10. What is `Thread.join()`?

```java
t1.start();  // t1 starts running
t2.start();  // t2 starts running

t1.join();   // Main thread PAUSES here until t1 finishes
t2.join();   // Main thread PAUSES here until t2 finishes

// Only after both threads finish, main continues
System.out.println("Both transfers done");
```

**Without `join()`:** Main thread might print "Both transfers done" BEFORE the transfers actually complete.

---

## 🔥 Interview Questions & Answers

### Q1: "Explain your project in brief."

> *"I built a console-based Banking System using Core Java. It manages customer accounts with auto-generated account numbers using a static counter. The app supports deposit, withdrawal, and fund transfers. I used HashMap for O(1) account lookup, ArrayList for transaction history, and Queue for tracking pending transfers. Fund transfers are thread-safe using synchronized methods to prevent race conditions during concurrent access. I also implemented custom checked exceptions for input validation and File I/O for persistent transaction logging."*

---

### Q2: "What is the flow when a user deposits money?"

> *"The user selects option 1 from the menu. Scanner reads the amount. The main method calls `bankService.deposit(accountNumber, amount)`. Inside deposit(), it first validates the amount — if it's ≤ 0, it throws InvalidAmountException. Then it retrieves the Account from HashMap using `accounts.get(accountNumber)`. It calls `account.deposit(amount)` which is a synchronized method — it adds the amount to the balance. A new Transaction object is created with the type 'Deposit', the amount, and LocalDateTime.now() as the timestamp. The transaction is added to the ArrayList, and FileManager.save() writes it to transactions.txt using FileWriter in append mode."*

---

### Q3: "Why did you use HashMap instead of ArrayList for accounts?"

> *"Because account lookup needs to be fast. With HashMap, I can find an account by its account number in O(1) average time using `accounts.get(accountNumber)`. If I used ArrayList, I would need to iterate through the entire list to find an account, which is O(n). Since every operation — deposit, withdraw, transfer, check balance — requires finding an account first, O(1) lookup is essential."*

---

### Q4: "What happens if two threads try to transfer money at the same time?"

> *"Without synchronization, we'd get a race condition. Both threads could read the same balance, deduct their amounts independently, and one deduction would be lost. In my project, `transfer()` is a synchronized method on BankService, so only one thread can execute it at a time. When Thread-1 enters transfer(), it acquires the monitor lock. Thread-2 tries to enter but gets blocked. Only after Thread-1 releases the lock can Thread-2 proceed. Additionally, `deposit()` and `withdraw()` methods on Account are also synchronized for extra safety at the object level."*

---

### Q5: "What is the difference between `Thread` class and `Runnable` interface?"

> *"I used Runnable interface in my project. The key differences are: First, Java supports single inheritance, so if I extend Thread, my class can't extend anything else. With Runnable, I can implement the interface and still extend another class. Second, Runnable separates the task (what to do) from the thread (how to run it) — this is better design. Third, the same Runnable object can be passed to multiple Thread objects. I created TransferThread implementing Runnable, then passed it to new Thread(task)."*

---

### Q6: "Why did you make your exceptions checked (extending Exception) instead of unchecked (extending RuntimeException)?"

> *"I made them checked intentionally. Insufficient balance and invalid amount are expected, recoverable business scenarios — the user can try again with a different amount. Checked exceptions force the caller to handle them at compile time, which means no developer can accidentally ignore these validations. If they were unchecked, someone could call withdraw() without any error handling, and the app would crash at runtime instead of showing a friendly error message."*

---

### Q7: "What is the problem with your FileManager? How would you improve it?"

> *"The current FileManager doesn't use try-with-resources, so if an exception occurs between opening and closing the FileWriter, the resource might not be closed — causing a resource leak. Also, I'm creating a new FileWriter for every single transaction, which is expensive for I/O. I would improve it by: (1) using try-with-resources: `try (FileWriter writer = new FileWriter(...))` for automatic closing, (2) using BufferedWriter for better performance, and (3) potentially keeping the writer open and flushing periodically instead of opening/closing every time."*

---

### Q8: "What is the difference between `offer()/poll()` and `add()/remove()` in Queue?"

> *"`offer()` and `poll()` are the safer versions. `offer()` returns false if it can't add (for bounded queues), while `add()` throws IllegalStateException. `poll()` returns null if the queue is empty, while `remove()` throws NoSuchElementException. In my project, I used offer() and poll() because I don't want the transfer to crash if the queue has an issue — I want graceful handling."*

---

### Q9: "What is `Thread.join()`? Why did you use it?"

> *"join() makes the calling thread wait until the target thread finishes. In my project, after starting both transfer threads, I call t1.join() and t2.join() in the main thread. This ensures the main thread doesn't continue (show the menu again) until both transfers are complete. Without join(), the menu might display immediately while transfers are still happening in the background, which would confuse the user."*

---

### Q10: "What is a race condition? Where could it happen in your project?"

> *"A race condition occurs when two threads access shared data simultaneously and the outcome depends on the timing of execution. In my project, without synchronized: if both threads read Account balance as ₹10000 simultaneously, Thread-1 deducts ₹1000 → writes ₹9000, Thread-2 deducts ₹1500 → writes ₹8500. The ₹1000 deduction is lost! Expected balance: ₹7500. Actual: ₹8500. I prevent this using synchronized on transfer(), deposit(), and withdraw()."*

---

### Q11: "What is the difference between `synchronized` method and `synchronized` block?"

> *"A synchronized method locks the entire method on the `this` object. A synchronized block lets you lock only a specific section of code and choose which object to lock on. Synchronized methods are simpler but coarser — other threads can't access ANY synchronized method on that object while one thread is inside. Synchronized blocks give finer control: `synchronized(account) { account.deposit(amount); }` only locks that specific account, not the entire BankService."*

---

### Q12: "What is the static keyword? Explain with your project."

> *"Static means it belongs to the class, not to any instance. In AccountGenerator, `accountNumber` is static — it's shared across all calls to generateAccountNumber(). If it were an instance variable, each new AccountGenerator object would start from 1001 again. The static method `generateAccountNumber()` is called as `AccountGenerator.generateAccountNumber()` without creating an object. Same with `FileManager.save()` and `Validation.isValidAmount()` — they're utility methods that don't need instance state."*

---

### Q13: "What design patterns do you see in your project?"

> *"Although I didn't explicitly implement named patterns: (1) **Layered Architecture** — Application → Service → Model, with clear separation of concerns. (2) **Utility Class pattern** — AccountGenerator, FileManager, Validation have only static methods, no state (except the counter). (3) **Composition** — Account HAS-A Customer, BankService HAS-A collections. (4) **Command pattern** (loosely) — TransferThread encapsulates a transfer operation as an object that can be executed on a thread."*

---

### Q14: "What are the weaknesses in your project?"

> *"Several things I would improve: (1) Case 2 (withdraw) in main doesn't have try-catch — it will crash on insufficient balance. (2) FileManager should use try-with-resources for safe resource management. (3) TransferThread and TransferTask are identical — one should be removed or differentiated. (4) AccountGenerator is not thread-safe — if two threads call it simultaneously, they might get the same account number. I'd use AtomicInteger instead. (5) Validation class is defined but not used in BankService — deposit() manually checks `amount <= 0` instead of calling `Validation.isValidAmount()`. (6) No way to read back transactions from the file — only writes."*

---

## ⚠️ Weaknesses / What's Missing (They might ask!)

| Issue | What to Say |
|-------|------------|
| Case 2 has no try-catch | *"The withdraw case should have try-catch like deposit. Without it, InsufficientBalanceException crashes the program."* |
| FileManager doesn't use try-with-resources | *"I should use `try (FileWriter w = ...) {}` for automatic resource cleanup."* |
| TransferThread and TransferTask are identical | *"I would differentiate them — TransferTask could use ExecutorService while TransferThread uses raw Thread."* |
| AccountGenerator is not thread-safe | *"Two threads could get the same account number. I'd use `AtomicInteger` or `synchronized`."* |
| Validation class is unused | *"BankService.deposit() manually checks `amount <= 0` instead of calling `Validation.isValidAmount()`. I should refactor to use the utility."* |
| No read from file | *"FileManager only writes. I should add a `readAll()` method using BufferedReader."* |
| No interface for BankService | *"BankService should implement an interface (e.g., IBankService) for loose coupling."* |
| No logging | *"I should use `java.util.logging` instead of `System.out.println`."* |

---

## 💡 Improvements You Can Mention

> *"I plan to add..."*

- **Try-with-resources** for FileManager → safe resource management
- **AtomicInteger** for AccountGenerator → thread-safe account generation
- **Interface for BankService** → loose coupling, testability
- **Enum for Transaction types** → `TransactionType.DEPOSIT` instead of raw strings
- **BufferedReader** → read transaction history from file
- **ExecutorService** → thread pool instead of raw threads
- **Generics** → generic Repository pattern
- **Lambda expressions** → replace Runnable anonymous classes
- **Stream API** → filter/map transactions
- **JUnit 5** → unit testing
- **`java.util.logging`** → proper logging

---

## 🧠 Quick Revision Cheat Sheet

```
HashMap<K,V>             → O(1) get/put, key-value pairs, no duplicates
ArrayList<E>             → O(1) get by index, O(n) insert/delete
LinkedList<E>            → O(1) insert/delete, O(n) get by index, also Queue
Queue.offer()            → add to end (returns false on failure)
Queue.poll()             → remove from front (returns null if empty)

synchronized method      → locks on 'this' object
synchronized block       → locks on specified object
Thread.start()           → creates new OS thread, calls run()
Thread.join()            → calling thread waits until this thread finishes
Runnable                 → interface with run() method (preferred over extending Thread)

static variable          → one copy per class (shared)
static method            → called without object (ClassName.method())
final variable           → cannot be reassigned
this keyword             → reference to current object

Checked Exception        → extends Exception → compiler forces handling
Unchecked Exception      → extends RuntimeException → no compile-time check
throws                   → declares exceptions in method signature
throw                    → actually throws an exception object

FileWriter(file, true)   → append mode
FileWriter(file, false)  → overwrite mode
try-with-resources       → auto-closes resources in try(...)

Encapsulation            → private fields + public getters/setters
Composition              → HAS-A (Account HAS-A Customer)
Inheritance              → IS-A (InvalidAmountException IS-A Exception)
Polymorphism             → same method, different behavior (toString() override)
Abstraction              → hiding complexity (bank.deposit() hides all internal logic)
```

---

## ⭐ Collections Framework Summary (For Interview)

```
                     Collection
                    /          \
                List            Set
               /    \          /    \
         ArrayList  LinkedList  HashSet  TreeSet
                        |
                      Queue
                     /     \
              LinkedList   PriorityQueue

                      Map (separate hierarchy)
                     /       \
                HashMap     TreeMap

YOUR PROJECT USES:
├── HashMap<Integer, Account>    → account storage (O(1) lookup)
├── ArrayList<Transaction>       → transaction history (ordered)
└── Queue<String> (LinkedList)   → pending transfers (FIFO)
```

---

## ⭐ Exception Hierarchy (For Interview)

```
                    Throwable
                   /         \
              Exception       Error
             /         \        (OutOfMemoryError, StackOverflowError)
        Checked     RuntimeException (Unchecked)
        │              │
        ├── IOException  ├── NullPointerException
        ├── SQLException ├── ArrayIndexOutOfBoundsException
        │                ├── ArithmeticException
        │                └── ClassCastException
        │
        YOUR CUSTOM EXCEPTIONS:
        ├── InsufficientBalanceException
        └── InvalidAmountException
```

---

## ⭐ Thread States (For Interview)

```
         ┌──────┐
         │ NEW  │ ← Thread created but not started
         └──┬───┘
            │ start()
            ▼
       ┌──────────┐
       │ RUNNABLE │ ← Eligible to run (may be running or waiting for CPU)
       └──┬───┬───┘
          │   │
          │   │ synchronized (lock not available)
          │   ▼
          │  ┌─────────┐
          │  │ BLOCKED │ ← Waiting for monitor lock
          │  └────┬────┘
          │       │ lock acquired
          │       ▼
          │  (back to RUNNABLE)
          │
          │ join() / wait()
          ▼
     ┌──────────┐
     │ WAITING  │ ← Waiting for another thread
     └────┬─────┘
          │ notify() / thread finishes
          ▼
     (back to RUNNABLE)
          │
          │ run() completes
          ▼
     ┌────────────┐
     │ TERMINATED │ ← Thread finished execution
     └────────────┘
```


