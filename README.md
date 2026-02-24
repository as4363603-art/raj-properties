# Setup Instructions: Real Estate Dealer Admin Panel

Follow these steps to set up and run the project on your local machine.

## Prerequisites
1. **Java Development Kit (JDK 17 or higher)**
2. **Apache Maven**
3. **MySQL Server**
4. **Any IDE (IntelliJ IDEA, Eclipse, or VS Code)**

## Step 1: Database Setup
1. Open your MySQL client (e.g., MySQL Workbench or Command Line).
2. Execute the `schema.sql` file provided in the project root to create the database and tables.
   ```sql
   SOURCE path/to/schema.sql;
   ```
3. Alternatively, copy-paste the contents of `schema.sql` into your SQL editor and run it.

## Step 2: Configuration
1. Open `src/main/resources/application.properties`.
2. Update the following fields with your MySQL credentials:
   - `spring.datasource.username=your_mysql_username`
   - `spring.datasource.password=your_mysql_password`

## Step 3: Build the Project
Open your terminal in the project root and run:
```bash
mvn clean install
```

## Step 4: Run the Application
Run the following command:
```bash
mvn spring-boot:run
```
Or run the `AdminApplication.java` file directly from your IDE.

## Step 5: Access the Panel
1. Open your browser and go to: `http://localhost:8080`
2. Default Login Credentials:
   - **Username**: `admin`
   - **Password**: `admin123`

## Features Included
- **Dashboard**: Overview of plots, revenue, and status.
- **Plot Management**: Add, view, edit, search, and delete plots.
- **Agent/Buyer Management**: Basic list view and management.
- **Modern UI**: Fully responsive with Sidebar, Navbar, and sleek cards.
