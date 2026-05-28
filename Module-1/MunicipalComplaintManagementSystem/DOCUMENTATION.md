# Municipal Complaint Management System - Documentation

## Overview
This is a comprehensive Municipal Complaint Management System built using Hibernate ORM with PostgreSQL database. The system allows citizens to register complaints that are routed to appropriate municipal departments for resolution.

## Technology Stack
- **Java 17**
- **Hibernate 6.2.7** (Annotation-based configuration)
- **PostgreSQL** (Database)
- **Maven** (Build tool)

## Database Schema Design

### Entity-Relationship Design

#### 1. **Citizen Entity**
```
Table: citizens
Fields:
- id (BIGSERIAL PRIMARY KEY)
- name (VARCHAR(100) NOT NULL)
- email (VARCHAR(100) UNIQUE NOT NULL)
- phone (VARCHAR(15) NOT NULL)
- address (VARCHAR(255))
- registration_date (TIMESTAMP NOT NULL)
```

**Design Rationale:**
- `email` is unique to prevent duplicate registrations
- `registration_date` tracks when the citizen joined the system
- One-to-Many relationship with Complaint (one citizen can file multiple complaints)

#### 2. **Department Entity**
```
Table: departments
Fields:
- id (BIGSERIAL PRIMARY KEY)
- name (VARCHAR(100) UNIQUE NOT NULL)
- description (VARCHAR(500))
- head_of_department (VARCHAR(100))
- contact_number (VARCHAR(15))
```

**Design Rationale:**
- `name` is unique to ensure no duplicate departments
- Stores administrative information (head, contact) for accountability
- One-to-Many relationship with Complaint (one department handles multiple complaints)

#### 3. **Complaint Entity**
```
Table: complaints
Fields:
- id (BIGSERIAL PRIMARY KEY)
- title (VARCHAR(200) NOT NULL)
- description (TEXT NOT NULL)
- status (VARCHAR(20) NOT NULL) [ENUM: SUBMITTED, IN_PROGRESS, RESOLVED, REJECTED, CLOSED]
- date_submitted (TIMESTAMP NOT NULL)
- date_resolved (TIMESTAMP)
- resolution (VARCHAR(500))
- citizen_id (BIGINT FOREIGN KEY REFERENCES citizens(id))
- department_id (BIGINT FOREIGN KEY REFERENCES departments(id))
```

**Design Rationale:**
- Two foreign keys establish Many-to-One relationships with both Citizen and Department
- `status` enum tracks complaint lifecycle
- `date_submitted` and `date_resolved` enable tracking of resolution time
- `resolution` field stores the outcome/action taken

### Relationships

1. **Citizen ↔ Complaint**: One-to-Many (Bidirectional)
   - One citizen can submit multiple complaints
   - Each complaint belongs to one citizen
   - Implemented using `@OneToMany` in Citizen and `@ManyToOne` in Complaint

2. **Department ↔ Complaint**: One-to-Many (Bidirectional)
   - One department handles multiple complaints
   - Each complaint is assigned to one department
   - Implemented using `@OneToMany` in Department and `@ManyToOne` in Complaint

### Schema Normalization
The schema follows **Third Normal Form (3NF)**:
- No repeating groups (1NF)
- All non-key attributes are fully dependent on the primary key (2NF)
- No transitive dependencies (3NF)

## SOLID Principles Implementation

### 1. **Single Responsibility Principle (SRP)**
Each class has one well-defined responsibility:
- **Entities**: Only represent data models
- **DAO classes**: Handle database operations only
- **Service classes**: Contain business logic only
- **Main application**: Manages user interface and flow

### 2. **Open/Closed Principle (OCP)**
- **GenericDAO interface**: Provides base CRUD operations that can be extended without modification
- **Specific DAO interfaces** (CitizenDAO, DepartmentDAO, ComplaintDAO): Extend GenericDAO with specific methods
- New functionality can be added by extending interfaces without changing existing code

### 3. **Liskov Substitution Principle (LSP)**
- All DAO implementations can be substituted with their interface types
- Service implementations can replace service interfaces without breaking functionality
- Example: `CitizenService service = new CitizenServiceImpl(dao)` can be replaced by any CitizenService implementation

### 4. **Interface Segregation Principle (ISP)**
- **GenericDAO**: Contains only basic CRUD operations
- **Specific DAOs**: Add only relevant methods for that entity
- Clients don't depend on methods they don't use
- Example: ComplaintDAO has `findByStatus()` but CitizenDAO doesn't, as it's not relevant to citizens

### 5. **Dependency Inversion Principle (DIP)**
- High-level modules (Services) depend on abstractions (DAO interfaces), not concrete implementations
- Service constructors accept interface types, not concrete classes
- Example: `ComplaintServiceImpl` depends on `ComplaintDAO`, `CitizenDAO`, and `DepartmentDAO` interfaces, not their implementations

## Architecture Layers

```
┌─────────────────────────────────────────┐
│   Presentation Layer (Console UI)      │
│   - MunicipalComplaintApp              │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│   Service Layer                         │
│   - CitizenService                      │
│   - DepartmentService                   │
│   - ComplaintService                    │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│   DAO Layer                             │
│   - CitizenDAO                          │
│   - DepartmentDAO                       │
│   - ComplaintDAO                        │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│   Data Layer                            │
│   - Citizen Entity                      │
│   - Department Entity                   │
│   - Complaint Entity                    │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│   Database (PostgreSQL)                 │
└─────────────────────────────────────────┘
```

## Key Features

1. **Citizen Management**
   - Register new citizens
   - Search by email or name
   - View all citizens

2. **Department Management**
   - Create departments
   - View all departments
   - Search department by name

3. **Complaint Management**
   - Submit complaints (routed to specific department)
   - View complaints by department, citizen, or status
   - Update complaint status with resolution
   - Track complaint lifecycle

4. **Reporting**
   - Department-wise complaint summary
   - Status-wise complaint summary
   - Track pending vs resolved complaints

## Transaction Management
- All write operations (save, update, delete) use transactions
- Automatic rollback on errors
- Try-with-resources ensures proper session management

## Error Handling
- Input validation in service layer
- Meaningful error messages
- Exception handling with rollback support

## Running the Application

1. Ensure PostgreSQL is running with database `first_hibernate`
2. Update credentials in `hibernate.cfg.xml` if needed
3. Run Maven build: `mvn clean compile`
4. Execute main class: `java com.municipal.MunicipalComplaintApp`

## Database Schema Auto-Generation
Hibernate is configured with `hibernate.hbm2ddl.auto=update` which:
- Automatically creates tables if they don't exist
- Updates schema when entities change
- Preserves existing data

## Testing the System

### Sample Workflow:
1. Create departments (e.g., "Water Supply", "Road Maintenance", "Sanitation")
2. Register citizens
3. Submit complaints and assign to departments
4. Update complaint status as they progress
5. View reports to track department performance

## Additional Features
- Email validation
- Unique constraint on citizen email
- Unique constraint on department name
- Timestamp tracking for audit trail
- Enum-based status management for type safety
