<div align="center">

# 📚 Library Management System

**A Java desktop application that puts five creational design patterns to work**


</div>

---

## ✨ Features

- 📖 Manage **books, magazines and DVDs**
- 👥 Register **Student, Faculty and Public** members
- 🔄 Borrow and return items, with due dates and late fines
- 🔍 Search the catalogue by keyword
- 🧬 Add multiple copies of an existing item
- 🧾 Audit log of additions, loans and returns
- 🖥️ Three modes: **GUI**, **console** and **demo**

## 🧩 Design Patterns

| Pattern | Where | What it does |
|---|---|---|
| **Singleton** | `Library`, `AuditLogger` | One shared data store and one audit log |
| **Factory Method** | `ItemFactory` and subclasses | Creates books, magazines and DVDs |
| **Abstract Factory** | `MembershipFactory` | Creates a member with matching borrowing and fee policies |
| **Builder** | `Book.Builder` | Builds and validates books with optional fields |
| **Prototype** | `LibraryItem.clone()`, `ItemRegistry` | Clones items to add copies |

```mermaid
classDiagram
    LibraryItem <|-- Book
    LibraryItem <|-- Magazine
    LibraryItem <|-- Dvd
    Member <|-- StudentMember
    Member <|-- FacultyMember
    Member <|-- PublicMember
    Member --> BorrowingPolicy
    Member --> FeePolicy
    Loan --> LibraryItem
    Loan --> Member
    LibraryService --> Library
    Library o-- LibraryItem
    Library o-- Member
    Library o-- Loan
```

## 🎫 Membership Rules

| Membership | Max items | Loan period | Fine per day | Maximum fine |
|---|:---:|:---:|:---:|:---:|
| Student | 3 | 14 days | 0.50 | 10.00 |
| Faculty | 10 | 30 days | 0.25 | 5.00 |
| Public | 2 | 7 days | 1.00 | 20.00 |

## 🚀 Getting Started

**Requirements:** JDK 17+ and Maven.

```bash
git clone https://github.com/MohamedAtefShehata3/Library-Management-System.git
cd Library-Management-System
mvn compile

# GUI (default)
java -cp target/classes com.mycompany.library_management_syatem.Library_Management_Syatem

# Console menu
java -cp target/classes com.mycompany.library_management_syatem.Library_Management_Syatem console

# Design patterns demo
java -cp target/classes com.mycompany.library_management_syatem.Library_Management_Syatem demo
```

> 💡 In the GUI, choose **File → Load sample data** to try it right away.

## 📁 Project Structure

```
src/main/java/com/mycompany/library_management_syatem/
├── app/          # Scripted demo
├── core/         # Data store, business rules, audit log
├── factory/      # Item factories
├── gui/          # Swing interface
├── membership/   # Member types and policies
├── model/        # Items, members, loans
├── prototype/    # Item registry
└── Library_Management_Syatem.java   # Entry point
```

## 🛣️ Future Improvements

- [ ] Persist data in a database
- [ ] Add unit tests
- [ ] Make borrow and return thread-safe
- [ ] Improve input validation

## 👤 Author

**Mohamed Atef Shehata** · [@MohamedAtefShehata3](https://github.com/MohamedAtefShehata3)
