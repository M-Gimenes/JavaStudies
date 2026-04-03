# Java Studies

A curated collection of Java exercises and mini-projects built during an Object-Oriented Programming II course. The repository progresses from core OOP concepts and design patterns through GUI development with JavaFX and database integration with JDBC, forming a practical record of the knowledge acquired throughout the course.

---

## What This Repository Covers

| Topic | Projects |
|---|---|
| Design Patterns | Chain of Responsibility, Observer, Factory Method |
| OOP & Exceptions | Custom exception hierarchy, user authentication flow |
| JavaFX GUI | Layouts, controls, CSS styling, FXML, MVC integration |
| JDBC | Raw SQL, DAO pattern, Apache Derby, PostgreSQL, MySQL |
| Architecture | MVC (Model-View-Controller), DAO, Domain model |

---

## Project Structure

### `Bank/` — Chain of Responsibility Pattern
A bank withdrawal system that demonstrates the **Chain of Responsibility** design pattern. Each rule governing a withdrawal (account status, identity verification, available balance, transaction fee, daily limit, minimum amount, etc.) is encapsulated as an independent handler. Handlers are linked at runtime and evaluated sequentially — if any handler rejects the request, the chain stops.

**Key concepts:** abstract handler class, handler chaining, single-responsibility validation, behavioral design patterns.

---

### `Login/` — Authentication & Custom Exceptions
A console-based login system that handles user authentication with a clearly defined exception hierarchy. The `UsuarioPersist` class acts as an in-memory data store, validating credentials and user status, while dedicated exceptions (`LoginInvalidoException`, `LoginInativoException`, `AdminInvalidoException`) make error handling expressive and type-safe.

**Key concepts:** custom checked exceptions, in-memory persistence, recursive authentication flow, admin role verification.

---

### `Observer/` — Observer Pattern *(in progress)*
Module placeholder for an Observer pattern implementation.

---

### `POO2/` — JavaFX, JDBC & MVC Exercises

The bulk of the repository. Organized as a sequence of progressively complex exercises from the Object-Oriented Programming II course.

#### JavaFX Interface Exercises (`FX - List1` through `FX - Lista5`)
Hands-on exercises covering the full JavaFX toolkit:
- **List 1–2:** Basic layouts (`AnchorPane`, `VBox`) and FXML-based controllers.
- **List 3:** Multi-view applications with navigation between screens; client registration and sales report views.
- **List 4:** UI controls in depth — `Button`, `TextField`, `ComboBox`, `ListView`, `TableView`; custom CSS styling; `JFoenix` Material Design components.
- **List 5:** Mouse event handling and event-driven programming.

**Key concepts:** FXML, `FXMLLoader`, MVC separation in JavaFX, `ObservableList`, `JavaFX Properties`, CSS theming.

#### JDBC Challenges (`JDBC - Challenge1`, `Challenge3`, `Challenge4`)
Progressive exercises on Java database connectivity:
- **Challenge 1:** Raw JDBC — manual `Connection`, `PreparedStatement`, and `ResultSet` usage for full CRUD on a `Vehicle` entity (Apache Derby).
- **Challenge 3:** Refactored to a `VehicleDAO` class, encapsulating all SQL operations and separating database concerns from business logic.
- **Challenge 4:** Integration of JDBC with JavaFX — the DAO feeds a `TableView`, connecting the data layer to the UI.

**Key concepts:** JDBC lifecycle, `PreparedStatement` for SQL injection prevention, DAO pattern, result set mapping, Derby database.

#### MVC Task (`MVC - Task`)
The most complete project in the repository: a full desktop application built with JavaFX following the **Model-View-Controller** architecture. It includes:
- **Domain model:** `Cliente`, `Produto`, `Categoria`, `Venda`, `ItemDeVenda`
- **DAO layer:** separate DAO class per entity, with full CRUD over JDBC
- **Database factory:** `DatabaseFactory` + `Database` interface abstracts PostgreSQL and MySQL connections
- **Controllers:** dedicated FXML controller per screen (client registration, sales process, dialogs)

**Key concepts:** layered architecture, Factory Method for database selection, DAO pattern, multi-screen JavaFX navigation, relational data modeling in Java.

---

## Technologies

- **Language:** Java (SE 11+)
- **GUI:** JavaFX, FXML, JFoenix
- **Database:** Apache Derby, PostgreSQL, MySQL, SQLite
- **IDE:** Eclipse
- **Build:** Native Eclipse projects (no Maven/Gradle)

---

## Purpose

This repository is a learning record — not production software. It reflects the progression from isolated OOP concepts to a structured, multi-layered desktop application, and serves as a reference for the design patterns, architectural decisions, and Java APIs studied throughout the course.
