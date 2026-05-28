# Recipe Management System - Setup and Execution Guide

## Quick Start Guide

### Prerequisites Check
Before running the application, ensure you have:
- ✅ Java JDK 8 or higher installed
- ✅ Apache Maven 3.6+ installed and added to PATH
- ✅ PostgreSQL 12+ installed and running
- ✅ Database `first_hibernate` created in PostgreSQL

---

## Step-by-Step Setup

### 1. Database Setup

**A. Start PostgreSQL Service**
- On Windows: Start the PostgreSQL service from Services panel or:
  ```bash
  net start postgresql-x64-14
  ```

**B. Create Database**
Open PostgreSQL command line (psql) or pgAdmin and run:
```sql
CREATE DATABASE first_hibernate;
```

**C. Verify Database Connection**
- Host: localhost
- Port: 5432
- Database: first_hibernate
- Username: postgres
- Password: 18062005

---

### 2. Verify Java Installation

Open Command Prompt or PowerShell and run:
```bash
java -version
```

You should see output like:
```
java version "1.8.0_xxx" or higher
```

If not installed, download from: https://www.oracle.com/java/technologies/downloads/

---

### 3. Verify Maven Installation

Open Command Prompt or PowerShell and run:
```bash
mvn -version
```

You should see output like:
```
Apache Maven 3.x.x
```

**If Maven is not installed:**
1. Download from: https://maven.apache.org/download.cgi
2. Extract to `C:\Program Files\Apache\maven`
3. Add to System PATH:
   - Add `C:\Program Files\Apache\maven\bin` to Environment Variables
4. Restart Command Prompt/PowerShell

---

### 4. Build the Project

**Option A: Using provided batch script (Windows)**
```bash
cd d:\3-2\AJP\Module\RecipeHibernateCRUD
build.bat
```

**Option B: Using Maven commands directly**
```bash
cd d:\3-2\AJP\Module\RecipeHibernateCRUD
mvn clean install
```

This will:
- Download all dependencies (Hibernate, PostgreSQL driver)
- Compile the project
- Run tests (if any)

---

### 5. Run the Application

**Option A: Using provided batch script (Windows)**
```bash
run.bat
```

**Option B: Using Maven exec plugin**
```bash
mvn exec:java -Dexec.mainClass="com.recipe.RecipeApplication"
```

**Option C: Using IntelliJ IDEA / Eclipse**
1. Open the project in your IDE
2. Wait for Maven to import dependencies
3. Right-click on `RecipeApplication.java`
4. Select "Run RecipeApplication.main()"

---

## Using the Application

### Main Menu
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

### Sample Usage Flow

#### 1. Add a Recipe
```
Enter your choice: 1

--- Add New Recipe ---
Enter recipe name: Chocolate Chip Cookies
Enter ingredients (comma-separated): Flour, Sugar, Butter, Chocolate Chips, Eggs, Vanilla
Enter cooking instructions: Mix ingredients, bake at 350°F for 12 minutes
Select difficulty level:
1. Easy
2. Medium
3. Hard
4. Expert
Enter choice (1-4): 1

✓ Recipe added successfully!
```

#### 2. View All Recipes
```
Enter your choice: 2

--- All Recipes ---
========================================================================================================
ID         Recipe Name                    Difficulty Level     Ingredients (Preview)
========================================================================================================
1          Chocolate Chip Cookies         Easy                 Flour, Sugar, Butter, Chocolate Chips...
========================================================================================================
Total Recipes: 1
```

#### 3. Search Recipe
```
Enter your choice: 3

--- Search Recipe by ID ---
Enter recipe ID: 1

========== Recipe Details ==========
Recipe ID       : 1
Recipe Name     : Chocolate Chip Cookies
Difficulty Level: Easy
Ingredients     : Flour, Sugar, Butter, Chocolate Chips, Eggs, Vanilla
Instructions    : Mix ingredients, bake at 350°F for 12 minutes
===================================
```

#### 4. Update Recipe
```
Enter your choice: 4

--- Update Recipe ---
Enter recipe ID to update: 1

Current Recipe Details:
[Display current details]

Enter new details (press Enter to keep existing value):
Enter new recipe name [Chocolate Chip Cookies]: 
Enter new ingredients [...]: Flour, Brown Sugar, Butter, Dark Chocolate Chips, Eggs, Vanilla, Baking Soda
Enter new instructions [...]: 
Current difficulty level: Easy
Do you want to change difficulty level? (y/n): n

✓ Recipe updated successfully!
```

#### 5. Delete Recipe
```
Enter your choice: 5

--- Delete Recipe ---
Enter recipe ID to delete: 1

[Display recipe details]

Are you sure you want to delete this recipe? (y/n): y

✓ Recipe deleted successfully!
```

---

## Troubleshooting

### Problem: "mvn: command not found" or "mvn is not recognized"

**Solution:**
1. Verify Maven is installed: check if `C:\Program Files\Apache\maven\bin` exists
2. Add Maven to system PATH
3. Restart terminal/command prompt

### Problem: Database connection error

**Solution:**
1. Ensure PostgreSQL is running
2. Verify database exists: `first_hibernate`
3. Check credentials in `src/main/resources/hibernate.cfg.xml`
4. Test connection using pgAdmin or psql

### Problem: "Table already exists" error

**Solution:**
- Change `hibernate.hbm2ddl.auto` to `update` in `hibernate.cfg.xml` (already set)
- Or drop and recreate the database:
  ```sql
  DROP DATABASE first_hibernate;
  CREATE DATABASE first_hibernate;
  ```

### Problem: Maven dependencies not downloading

**Solution:**
1. Check internet connection
2. Delete `.m2/repository` folder
3. Run `mvn clean install -U` to force update

### Problem: Hibernate SessionFactory creation failed

**Solution:**
1. Check `hibernate.cfg.xml` is in `src/main/resources/`
2. Check `Recipe.hbm.xml` is in `src/main/resources/com/recipe/entity/`
3. Verify all Hibernate dependencies are in pom.xml

---

## Project Structure Reference

```
RecipeHibernateCRUD/
├── src/main/java/com/recipe/
│   ├── RecipeApplication.java          ← Main entry point
│   ├── entity/Recipe.java              ← Entity model
│   ├── dao/
│   │   ├── RecipeDAO.java              ← DAO interface
│   │   └── RecipeDAOImpl.java          ← DAO implementation
│   ├── service/
│   │   ├── RecipeService.java          ← Service interface
│   │   └── RecipeServiceImpl.java      ← Business logic
│   └── util/HibernateUtil.java         ← Session factory manager
├── src/main/resources/
│   ├── hibernate.cfg.xml               ← Hibernate configuration
│   └── com/recipe/entity/Recipe.hbm.xml ← Entity mapping
├── pom.xml                             ← Maven dependencies
├── build.bat                           ← Build script
└── run.bat                             ← Run script
```

---

## Testing Checklist

- [ ] PostgreSQL is running
- [ ] Database `first_hibernate` exists
- [ ] Maven dependencies downloaded successfully
- [ ] Project compiles without errors
- [ ] Can add a new recipe
- [ ] Can view all recipes
- [ ] Can search recipe by ID
- [ ] Can update existing recipe
- [ ] Can delete recipe
- [ ] Application exits cleanly

---

## Additional Notes

### Database Schema
The application automatically creates the following table:
```sql
CREATE TABLE recipes (
    recipe_id BIGINT PRIMARY KEY,
    recipe_name VARCHAR(200) NOT NULL,
    ingredients TEXT NOT NULL,
    instructions TEXT NOT NULL,
    difficulty_level VARCHAR(50) NOT NULL
);
```

### Configuration Files
- **hibernate.cfg.xml**: Database connection settings
- **Recipe.hbm.xml**: Entity-to-table mapping
- **pom.xml**: Project dependencies

### SOLID Principles Applied
- **S**ingle Responsibility: Each class has one clear purpose
- **O**pen/Closed: Extensible through interfaces
- **L**iskov Substitution: Interfaces are properly implemented
- **I**nterface Segregation: Small, focused interfaces
- **D**ependency Inversion: Depend on abstractions, not concretions

---

## Support & Contact

For issues or questions:
1. Check the troubleshooting section above
2. Review the README.md file
3. Verify all prerequisites are met
4. Check Hibernate and PostgreSQL logs for detailed error messages

---

**Happy Cooking with Recipe Management System! 🍳**
