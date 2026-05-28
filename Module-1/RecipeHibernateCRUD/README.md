# Recipe Management System - Hibernate CRUD Application

## Overview
A comprehensive Recipe Management System built using **Hibernate ORM** with **XML-based configuration** and **PostgreSQL** database. This application demonstrates CRUD operations (Create, Read, Update, Delete) for managing recipes with features like adding, viewing, searching, updating, and deleting recipes.

## Features

### Core Functionality
- ✅ **Add New Recipe**: Create recipes with details including name, ingredients, instructions, and difficulty level
- ✅ **Display All Recipes**: View a formatted list of all recipes with their difficulty levels
- ✅ **Search Recipe by ID**: Find and display detailed information about a specific recipe
- ✅ **Update Recipe**: Modify existing recipe details (ingredients, instructions, difficulty level)
- ✅ **Delete Recipe**: Remove recipes from the database with confirmation

### Technical Highlights
- **XML-based Hibernate Configuration**: Uses `hibernate.cfg.xml` and `Recipe.hbm.xml`
- **PostgreSQL Database**: Reliable and scalable data persistence
- **SOLID Principles**: Clean architecture with proper separation of concerns
- **Transaction Management**: Proper handling of database transactions
- **Exception Handling**: Comprehensive error handling and validation
- **User-Friendly Interface**: Interactive console-based menu system

## Project Structure

```
RecipeHibernateCRUD/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── recipe/
│   │   │           ├── RecipeApplication.java        (Main application with menu)
│   │   │           ├── entity/
│   │   │           │   └── Recipe.java               (Entity class)
│   │   │           ├── dao/
│   │   │           │   ├── RecipeDAO.java            (DAO interface)
│   │   │           │   └── RecipeDAOImpl.java        (DAO implementation)
│   │   │           ├── service/
│   │   │           │   ├── RecipeService.java        (Service interface)
│   │   │           │   └── RecipeServiceImpl.java    (Service implementation)
│   │   │           └── util/
│   │   │               └── HibernateUtil.java        (SessionFactory utility)
│   │   └── resources/
│   │       ├── hibernate.cfg.xml                      (Hibernate configuration)
│   │       └── com/
│   │           └── recipe/
│   │               └── entity/
│   │                   └── Recipe.hbm.xml            (Entity mapping)
│   └── test/
│       └── java/
└── pom.xml                                            (Maven dependencies)
```

## SOLID Principles Implementation

### 1. **Single Responsibility Principle (SRP)**
- **Entity Layer**: `Recipe.java` - Only represents recipe data
- **DAO Layer**: `RecipeDAOImpl.java` - Handles only database operations
- **Service Layer**: `RecipeServiceImpl.java` - Manages business logic and validation
- **Utility Layer**: `HibernateUtil.java` - Manages SessionFactory lifecycle

### 2. **Open/Closed Principle (OCP)**
- Classes are open for extension through interfaces
- Implementation details are encapsulated and closed for modification

### 3. **Liskov Substitution Principle (LSP)**
- Interfaces can be substituted with their implementations without breaking functionality
- `RecipeDAO` interface can be replaced with any implementation

### 4. **Interface Segregation Principle (ISP)**
- Small, focused interfaces (`RecipeDAO`, `RecipeService`)
- Clients depend only on methods they use

### 5. **Dependency Inversion Principle (DIP)**
- High-level modules (Service) depend on abstractions (DAO interface)
- Constructor-based dependency injection in `RecipeServiceImpl`

## Database Schema

```sql
CREATE TABLE recipes (
    recipe_id BIGINT PRIMARY KEY,
    recipe_name VARCHAR(200) NOT NULL,
    ingredients TEXT NOT NULL,
    instructions TEXT NOT NULL,
    difficulty_level VARCHAR(50) NOT NULL
);

CREATE SEQUENCE recipe_id_seq;
```

## Prerequisites

1. **Java Development Kit (JDK)** 8 or higher
2. **Apache Maven** 3.6+
3. **PostgreSQL** 12 or higher
4. **Database Setup**:
   - Database name: `first_hibernate`
   - Username: `postgres`
   - Password: `18062005`
   - Port: `5432`

## Installation & Setup

### 1. Database Configuration

Create the database in PostgreSQL:
```sql
CREATE DATABASE first_hibernate;
```

The application will automatically create the necessary tables on first run due to `hibernate.hbm2ddl.auto=update`.

### 2. Clone or Download the Project

Navigate to the project directory:
```bash
cd RecipeHibernateCRUD
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.recipe.RecipeApplication"
```

Or compile and run manually:
```bash
mvn clean compile
java -cp target/classes;%M2_HOME%\repository\... com.recipe.RecipeApplication
```

## Usage Guide

### Menu Options

When you run the application, you'll see the following menu:

```
========== MENU ==========
1. Add New Recipe
2. Display All Recipes
3. Search Recipe by ID
4. Update Recipe
5. Delete Recipe
6. Exit
==========================
```

### 1. Add New Recipe
- Enter recipe name
- Enter ingredients (comma-separated)
- Enter cooking instructions
- Select difficulty level (Easy, Medium, Hard, Expert)

### 2. Display All Recipes
- Shows a formatted table with all recipes
- Displays ID, name, difficulty level, and ingredient preview
- Shows total recipe count

### 3. Search Recipe by ID
- Enter the recipe ID
- Displays complete recipe details including all fields

### 4. Update Recipe
- Enter recipe ID to update
- Current details are displayed
- Enter new values or press Enter to keep existing
- Confirm changes

### 5. Delete Recipe
- Enter recipe ID to delete
- Recipe details are shown for confirmation
- Confirm deletion with 'y' or cancel with 'n'

## Configuration Files

### hibernate.cfg.xml
```xml
<hibernate-configuration>
    <session-factory>
        <property name="hibernate.connection.driver_class">org.postgresql.Driver</property>
        <property name="hibernate.connection.url">jdbc:postgresql://localhost:5432/first_hibernate</property>
        <property name="hibernate.connection.username">postgres</property>
        <property name="hibernate.connection.password">18062005</property>
        <property name="hibernate.dialect">org.hibernate.dialect.PostgreSQLDialect</property>
        <property name="hibernate.hbm2ddl.auto">update</property>
        <property name="hibernate.show_sql">true</property>
    </session-factory>
</hibernate-configuration>
```

## Dependencies

- **Hibernate Core**: 5.6.15.Final
- **PostgreSQL JDBC Driver**: 42.7.1
- **JUnit**: 4.13.2 (for testing)

## Error Handling

The application includes comprehensive error handling:
- Input validation
- Transaction rollback on errors
- Graceful error messages
- Resource cleanup with try-with-resources

## Future Enhancements

- Add search by recipe name or ingredients
- Implement recipe categories
- Add cooking time tracking
- Export recipes to PDF/JSON
- Web interface using Servlets/JSP
- RESTful API support

## Troubleshooting

### Database Connection Issues
- Verify PostgreSQL is running
- Check database credentials in `hibernate.cfg.xml`
- Ensure database `first_hibernate` exists

### Hibernate Configuration Errors
- Ensure `Recipe.hbm.xml` is in the correct resource path
- Verify Maven dependencies are downloaded

### Build Errors
- Run `mvn clean install` to refresh dependencies
- Check Java version compatibility (JDK 8+)

## License
This project is created for educational purposes.

## Author
Advanced Java Programming Module - Recipe CRUD Application

---
**Note**: Make sure PostgreSQL is running before executing the application!
