# 🏨 Hotel Management System (Java OOP)

A menu-driven **Hotel Management System** built using **Core Java**, demonstrating strong **Object-Oriented Programming (OOP)** principles, **multithreading**, and **file handling**.  
The application supports room booking, food ordering, billing, checkout, and persistent data storage.

---

## 📌 Features
- Book Single and Double rooms
- Display room availability and room details
- Order food during the stay
- Generate final bill at checkout
- Prevent double booking using custom exceptions
- Multithreaded background backup
- Restore application state on restart

---

## 🧠 OOP Concepts Used
- **Abstraction** – Abstract `Room` class  
- **Inheritance** – `SingleRoom` and `DoubleRoom` extend `Room`  
- **Polymorphism** – Dynamic billing based on room type  
- **Encapsulation** – Controlled access to class fields  
- **Composition** – Room contains food orders  
- **Exception Handling** – Custom business logic exceptions  

---

## 🏗️ Project Structure
```
hotel-management-system/
│
├── model/
│   ├── Room.java
│   ├── SingleRoom.java
│   ├── DoubleRoom.java
│   ├── Customer.java
│   ├── FoodItem.java
│   └── FoodOrder.java
│
├── service/
│   ├── HotelService.java
│   └── BillingService.java
│
├── exception/
│   └── RoomNotAvailableException.java
│
├── util/
│   └── FileUtil.java
│
└── Main.java
```

---

## ⚙️ Technologies Used
- **Language:** Java (Core Java)
- **Concepts:** OOP, Multithreading, Serialization
- **Collections:** HashMap, ArrayList
- **Concurrency:** Thread, Runnable
- **Persistence:** ObjectInputStream, ObjectOutputStream

---

## 🚀 How to Run
```bash
javac Main.java
java Main
```
> Requires Java 8 or higher.

---

## 🧾 Application Flow
1. Book a room by entering customer details  
2. Order food during the stay  
3. Checkout to generate final bill  
4. Hotel data is saved asynchronously  
5. Data is restored on next launch  

---

## 🧵 Multithreading & Persistence
- Uses a separate thread to persist hotel data
- Ensures non-blocking execution during backup
- Data is restored using Java Serialization

---

## 🔒 Error Handling
- Prevents booking of occupied rooms
- Handles invalid room numbers gracefully
- Uses custom exceptions for invalid operations

---

## 📈 Future Enhancements
- Database integration (MySQL / PostgreSQL)
- REST APIs using Spring Boot
- Authentication and role-based access
- GUI using JavaFX

---