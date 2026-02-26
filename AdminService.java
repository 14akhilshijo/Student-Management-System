import java.sql.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminService {
    private StudentDAO studentDAO;
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public AdminService() {
        this.studentDAO = new StudentDAO();
    }

    public boolean login(String username, String password) {
        return ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password);
    }

    public boolean addStudent(Student student) {
        return studentDAO.addStudent(student);
    }

    public List<Student> viewAllStudents() {
        return studentDAO.getAllStudents();
    }

    public Student searchByRollNo(String rollNo) {
        return studentDAO.getStudentByRollNo(rollNo);
    }

    public boolean updateStudent(Student student) {
        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(String rollNo) {
        return studentDAO.deleteStudent(rollNo);
    }

    public List<Student> searchByName(String name) {
        return studentDAO.searchByName(name);
    }

    public List<Student> searchByDepartment(String department) {
        return studentDAO.searchByDepartment(department);
    }

    public List<Student> searchByMarksRange(double minMarks, double maxMarks) {
        return studentDAO.searchByMarksRange(minMarks, maxMarks);
    }

    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        List<Student> allStudents = studentDAO.getAllStudents();
        
        stats.put("totalStudents", allStudents.size());
        
        if (!allStudents.isEmpty()) {
            double highest = allStudents.get(0).getMarks();
            double lowest = allStudents.get(0).getMarks();
            double total = 0;
            Map<String, Integer> deptCount = new HashMap<>();
            
            for (Student student : allStudents) {
                double marks = student.getMarks();
                if (marks > highest) highest = marks;
                if (marks < lowest) lowest = marks;
                total += marks;
                
                String dept = student.getDepartment();
                deptCount.put(dept, deptCount.getOrDefault(dept, 0) + 1);
            }
            
            stats.put("highestMarks", highest);
            stats.put("lowestMarks", lowest);
            stats.put("averageMarks", total / allStudents.size());
            stats.put("departmentCount", deptCount);
        } else {
            stats.put("highestMarks", 0.0);
            stats.put("lowestMarks", 0.0);
            stats.put("averageMarks", 0.0);
            stats.put("departmentCount", new HashMap<String, Integer>());
        }
        
        return stats;
    }
    
    public boolean exportToCSV(String filename) {
        // Simple CSV export without external dependency
        List<Student> students = studentDAO.getAllStudents();
        try (java.io.FileWriter writer = new java.io.FileWriter(filename)) {
            writer.append("ID,Name,Roll No,Department,Email,Phone,Marks\n");
            for (Student student : students) {
                writer.append(String.valueOf(student.getId())).append(",");
                writer.append(student.getName()).append(",");
                writer.append(student.getRollNo()).append(",");
                writer.append(student.getDepartment()).append(",");
                writer.append(student.getEmail()).append(",");
                writer.append(student.getPhone()).append(",");
                writer.append(String.valueOf(student.getMarks())).append("\n");
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
