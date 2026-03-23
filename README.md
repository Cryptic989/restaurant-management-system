# 🍽️ Smart Restaurant Management System (SRMS)

A **Java-based Desktop Application** built using **Java Swing, AWT, and MySQL** that simulates a real-world **Restaurant POS (Point of Sale) System**.

This project is designed as a **Final Year Project** with advanced features like billing, inventory management, table reservation, and sales reports.

---

## 🚀 Features

### 🔐 Authentication

* Secure Login System
* Role-based access (Admin / Staff)

### 📋 Dashboard

* Central control panel
* Navigation to all modules
* Clean UI with icons

### 🍔 Menu Management

* Add / Update / Delete food items
* Store item name, price, category
* Image-based UI support

### 🧾 Order System

* Select items dynamically from menu
* Add multiple items to order
* Auto price fetch
* Real-time total calculation
* Sound feedback on actions 🔊

### 💳 Billing System

* Generate total bill
* GST calculation (optional)
* Clean billing UI
* Integrated with order system

### 📦 Inventory Management

* Track stock items
* Add / Update / Delete inventory
* Auto stock deduction (optional)
* Low stock alert ⚠️

### 🪑 Table Reservation

* Reserve tables with date & time
* Update / cancel reservations
* Prevent double booking (optional)

### 📊 Reports Module

* View all orders
* Total revenue calculation
* Daily sales tracking
* JTable-based report UI

---

## 🛠️ Technologies Used

* **Java (JDK 8+)**
* **Java Swing & AWT**
* **MySQL Database**
* **JDBC (Java Database Connectivity)**

---

## 🗄️ Database Tables

```sql
users
menu_items
orders
inventory
table_reservation
customers (optional)
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/restaurant-management-system.git
```

---

### 2️⃣ Setup MySQL Database

* Create a database (e.g., `restaurant_db`)
* Run SQL queries for tables

---

### 3️⃣ Configure Database Connection

Update your `DBConnection.java`:

```java
Connection con = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/restaurant_db",
"root",
"your_password"
);
```

---

### 4️⃣ Add Resources

Create folders:

```
/images
/sound
```

Add:

* Icons (menu, order, billing, etc.)
* Background images
* Sound files (optional)

---

### 5️⃣ Run Project

* Open in IntelliJ / Eclipse / NetBeans
* Run `LoginFrame.java` or `Dashboard.java`

---

## 📂 Project Structure

```
src/
 ├── login/
 ├── dashboard/
 ├── menu/
 ├── order/
 ├── billing/
 ├── inventory/
 ├── table/
 ├── reports/
 └── database/
```

---

## 🎯 Key Highlights

* Real-world POS system simulation
* Modular architecture
* Database-driven operations
* User-friendly UI
* Scalable for future enhancements

---

## 🔥 Future Enhancements

* 📊 Charts & Graphs for reports
* 🧾 PDF bill generation
* 🌐 Online ordering system
* 📱 Mobile app integration
* 🔐 Advanced authentication (encryption)

---

## 👨‍💻 Author

**Ankit Thompson**

---

## 📌 Note

This project is built for **educational purposes** and can be extended into a real-world application with further improvements.

---

## ⭐ If you like this project

Give it a ⭐ on GitHub and share it!

---
