# Municipal Complaint Management System

A comprehensive Hibernate-based complaint management system for municipal services using PostgreSQL.

## Quick Start

### Prerequisites
- Java 17 or higher
- PostgreSQL database
- Maven

### Database Setup
1. Create PostgreSQL database:
```sql
CREATE DATABASE first_hibernate;
```

2. Update database credentials in `src/main/resources/hibernate.cfg.xml` if needed

### Build and Run
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.municipal.MunicipalComplaintApp"
```

## Features
- Citizen registration and management
- Department management
- Complaint submission and tracking
- Status tracking (SUBMITTED → IN_PROGRESS → RESOLVED/REJECTED → CLOSED)
- Reports and analytics

## Architecture
- **Entities**: Citizen, Department, Complaint
- **DAO Layer**: Data access with Hibernate
- **Service Layer**: Business logic
- **Presentation Layer**: Console-based UI

See [DOCUMENTATION.md](DOCUMENTATION.md) for detailed information about schema design and SOLID principles.
