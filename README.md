# Hibernate Example Project

A beginner-friendly **Java Hibernate + Maven** project developed using **Eclipse IDE**.  
This project demonstrates basic Hibernate configuration, entity mapping, and database interaction.

---

## 🚀 Features

- Hibernate configuration using XML
- Annotation-based entity mapping
- Maven dependency management
- Clean project structure
- Easy Eclipse import

---

## 🛠 Tech Stack

- Java (JDK 8+)
- Hibernate ORM
- Maven
- Eclipse IDE
- MySQL (or any JDBC-supported DB)

---

## 📁 Project Structure

```
hibernate_example
│── src/main/java
│   ├── com.example.main
│   │   └── MainApp.java
│   ├── com.example.model
│   │   └── Student.java
│   └── com.example.util
│       └── HibernateUtil.java
│
│── src/main/resources
│   └── hibernate.cfg.xml
│
│── pom.xml
│── README.md
│── .gitignore
```

---

## ⚙️ Setup Instructions

### 1️⃣ Import into Eclipse
- Open Eclipse
- File → Import → Existing Maven Projects
- Select project folder
- Click Finish

### 2️⃣ Database Configuration
Edit:
```
src/main/resources/hibernate.cfg.xml
```
Update database URL, username, and password.

### 3️⃣ Run Project
- Right-click `MainApp.java`
- Run As → Java Application

---

## 📌 Notes

- Ensure database service is running
- Tables can be auto-created using Hibernate settings
- Ideal for learning Hibernate basics

---

## 📜 License

This project is open for educational and learning purposes.
