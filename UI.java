import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class UI {
    private AdminService adminService;
    private Scanner scanner;

    public UI() {
        this.adminService = new AdminService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("========================================");
        System.out.println("   SMARTSTUDENT MANAGEMENT SYSTEM");
        System.out.println("========================================\n");

        if (showLoginScreen()) {
            showMainMenu();
        } else {
            System.out.println("Login failed! Exiting...");
        }
    }

    private boolean showLoginScreen() {
        System.out.println("--- ADMIN LOGIN ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (adminService.login(username, password)) {
            System.out.println("\n✓ Login Successful! Welcome, Admin.\n");
            return true;
        } else {
            System.out.println("\n✗ Invalid credentials!");
            return false;
        }
    }

    private void showMainMenu() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("           MAIN MENU");
            System.out.println("========================================");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. View Statistics");
            System.out.println("7. Exit");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            int choice = getIntInput();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: searchMenu(); break;
                case 6: viewStatistics(); break;
                case 7:
                    System.out.println("\nThank you for using SmartStudent System!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void addStudent() {
        System.out.println("\n--- ADD NEW STUDENT ---");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Roll No: ");
        String rollNo = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Marks: ");
        double marks = getDoubleInput();
        scanner.nextLine();

        Student student = new Student(name, rollNo, department, email, phone, marks);
        if (adminService.addStudent(student)) {
            System.out.println("✓ Student added successfully!");
        } else {
            System.out.println("✗ Failed to add student. Roll No might already exist.");
        }
    }

    private void viewAllStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        List<Student> students = adminService.viewAllStudents();
        
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            printStudentTable(students);
        }
    }

    private void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");
        System.out.print("Enter Roll No to update: ");
        String rollNo = scanner.nextLine();

        Student student = adminService.searchByRollNo(rollNo);
        if (student == null) {
            System.out.println("✗ Student not found!");
            return;
        }

        System.out.println("Current Details:");
        System.out.println(student);
        System.out.println("\nEnter new details (press Enter to keep current value):");

        System.out.print("Name [" + student.getName() + "]: ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) student.setName(name);

        System.out.print("Department [" + student.getDepartment() + "]: ");
        String dept = scanner.nextLine();
        if (!dept.isEmpty()) student.setDepartment(dept);

        System.out.print("Email [" + student.getEmail() + "]: ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) student.setEmail(email);

        System.out.print("Phone [" + student.getPhone() + "]: ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) student.setPhone(phone);

        System.out.print("Marks [" + student.getMarks() + "]: ");
        String marksStr = scanner.nextLine();
        if (!marksStr.isEmpty()) {
            try {
                student.setMarks(Double.parseDouble(marksStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid marks, keeping current value.");
            }
        }

        if (adminService.updateStudent(student)) {
            System.out.println("✓ Student updated successfully!");
        } else {
            System.out.println("✗ Failed to update student.");
        }
    }

    private void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");
        System.out.print("Enter Roll No to delete: ");
        String rollNo = scanner.nextLine();

        Student student = adminService.searchByRollNo(rollNo);
        if (student == null) {
            System.out.println("✗ Student not found!");
            return;
        }

        System.out.println("Student Details:");
        System.out.println(student);
        System.out.print("\nAre you sure you want to delete? (yes/no): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            if (adminService.deleteStudent(rollNo)) {
                System.out.println("✓ Student deleted successfully!");
            } else {
                System.out.println("✗ Failed to delete student.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private void searchMenu() {
        System.out.println("\n--- SEARCH STUDENT ---");
        System.out.println("1. Search by Roll No");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");
        System.out.println("4. Search by Marks Range");
        System.out.print("Enter your choice: ");

        int choice = getIntInput();
        scanner.nextLine();

        switch (choice) {
            case 1: searchByRollNo(); break;
            case 2: searchByName(); break;
            case 3: searchByDepartment(); break;
            case 4: searchByMarksRange(); break;
            default: System.out.println("Invalid choice!");
        }
    }

    private void searchByRollNo() {
        System.out.print("Enter Roll No: ");
        String rollNo = scanner.nextLine();
        Student student = adminService.searchByRollNo(rollNo);
        
        if (student != null) {
            System.out.println("\n--- SEARCH RESULT ---");
            printStudentHeader();
            System.out.println(student);
        } else {
            System.out.println("✗ No student found with Roll No: " + rollNo);
        }
    }

    private void searchByName() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        List<Student> students = adminService.searchByName(name);
        
        if (!students.isEmpty()) {
            System.out.println("\n--- SEARCH RESULTS ---");
            printStudentTable(students);
        } else {
            System.out.println("✗ No students found with name: " + name);
        }
    }

    private void searchByDepartment() {
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        List<Student> students = adminService.searchByDepartment(dept);
        
        if (!students.isEmpty()) {
            System.out.println("\n--- SEARCH RESULTS ---");
            printStudentTable(students);
        } else {
            System.out.println("✗ No students found in department: " + dept);
        }
    }

    private void searchByMarksRange() {
        System.out.print("Enter Minimum Marks: ");
        double minMarks = getDoubleInput();
        System.out.print("Enter Maximum Marks: ");
        double maxMarks = getDoubleInput();
        scanner.nextLine();

        List<Student> students = adminService.searchByMarksRange(minMarks, maxMarks);
        
        if (!students.isEmpty()) {
            System.out.println("\n--- SEARCH RESULTS ---");
            printStudentTable(students);
        } else {
            System.out.println("✗ No students found in marks range: " + minMarks + " - " + maxMarks);
        }
    }

    private void viewStatistics() {
        System.out.println("\n========================================");
        System.out.println("         STATISTICS DASHBOARD");
        System.out.println("========================================");
        
        Map<String, Object> stats = adminService.getStatistics();
        
        System.out.println("Total Students: " + stats.get("totalStudents"));
        System.out.println("Highest Marks: " + stats.get("highestMarks"));
        System.out.println("Lowest Marks: " + stats.get("lowestMarks"));
        System.out.println("Average Marks: " + String.format("%.2f", stats.get("averageMarks")));
        
        System.out.println("\nDepartment-wise Student Count:");
        @SuppressWarnings("unchecked")
        Map<String, Integer> deptCount = (Map<String, Integer>) stats.get("departmentCount");
        if (deptCount.isEmpty()) {
            System.out.println("  No data available");
        } else {
            for (Map.Entry<String, Integer> entry : deptCount.entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }
        }
        System.out.println("========================================");
    }

    private void printStudentTable(List<Student> students) {
        printStudentHeader();
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("Total: " + students.size() + " student(s)");
    }

    private void printStudentHeader() {
        System.out.println(String.format("%-5s %-20s %-10s %-20s %-25s %-15s %-6s", 
            "ID", "Name", "Roll No", "Department", "Email", "Phone", "Marks"));
        System.out.println("=".repeat(110));
    }

    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Enter a number: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static void main(String[] args) {
        UI ui = new UI();
        ui.start();
    }
}
