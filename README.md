# SmartStudent – Java Student Management System

## **About the Project**

SmartStudent is a console-based Student Management System developed using Java, JDBC, and MySQL.  
It allows an administrator to manage student records through a simple text-based interface.

The system supports complete CRUD operations along with search, filtering, and a statistics module to analyze student performance data.

## **Features**

- Admin Login Authentication  
- Add New Student Records  
- View All Students  
- Update Student Details  
- Delete Student Records  

Search Students by:
- Roll Number  
- Name  
- Department  

- Filter Students by Marks Range  

Statistics Dashboard including:
- Total Students  
- Highest Marks  
- Lowest Marks  
- Average Marks  
- Department-wise Student Count  

## **Technologies Used**

- Java 21.0.1 
- JDBC (Java Database Connectivity)  
- MySQL Database  
- MySQL Connector JAR  

## **Database Setup**

1. Install MySQL using XAMPP or MySQL Workbench.  
2. Start the MySQL server.  
3. Open the MySQL terminal or Workbench.  
4. Import the `student.sql` file:
   ```sql
   source student.sql;
   ```
   Or copy and paste the SQL commands from `student.sql` into MySQL.

## **How to Run the Project**

1. **Clone the repository:**
   ```bash
   git clone https://github.com/14akhilshijo/Student-Management-System.git
   cd Student-Management-System
   ```

2. **Set up the database:**
   - Start MySQL server
   - Import `student.sql` file as shown above

3. **Update database credentials:**
   - Open `DatabaseConnection.java`
   - Update username and password if needed (default: root/root)

4. **Compile and run:**
   ```bash
   javac -cp ".;lib/mysql-connector-j-9.6.0.jar" *.java
   java -cp ".;lib/mysql-connector-j-9.6.0.jar" Main
   ```

5. **Login credentials:**
   - Username: `admin`
   - Password: `admin123`

## **Project Structure**

```
Student-Management-System/
├── Main.java                  # Entry point
├── UI.java                    # User interface
├── AdminService.java          # Business logic
├── StudentDAO.java            # Database operations
├── DatabaseConnection.java    # DB connection
├── Student.java               # Student model
├── student.sql                # Database setup
├── lib/
│   └── mysql-connector-j-9.6.0.jar
└── README.md
```
