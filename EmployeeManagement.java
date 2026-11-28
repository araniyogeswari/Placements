
import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {

    static Scanner sc = new Scanner(System.in);

    static String url = "jdbc:mysql://localhost:3306/employee_db";
    static String username = "root";
    static String password = "_Araniyogi97";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    static void addEmployee() throws SQLException {

        String sql = "insert into employees " +
                "(employee_name, email, department, salary) values (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (name.isEmpty() || email.isEmpty() ||
                department.isEmpty() || salary <= 0) {
                System.out.println("Enter valid employee details.");
                return;
            }

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setDouble(4, salary);

            if (ps.executeUpdate() > 0) {
                System.out.println("Employee added successfully.");
            }
        }
    }

    static void viewAllEmployees() throws SQLException {

        String sql = "select * from employees";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            System.out.println("\nID | Name | Email | Department | Salary");

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("employee_id") + " | " +
                    rs.getString("employee_name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("department") + " | " +
                    rs.getDouble("salary")
                );
            }

            if (!found) {
                System.out.println("No employees found.");
            }
        }
    }

    static void searchEmployee() throws SQLException {

        String sql = "select * from employees where employee_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("Employee Found:");

                    System.out.println(
                        rs.getInt("employee_id") + " | " +
                        rs.getString("employee_name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("department") + " | " +
                        rs.getDouble("salary")
                    );
                } else {
                    System.out.println("Employee not found.");
                }
            }
        }
    }

    static void updateEmployee() throws SQLException {

        String sql = "update employees set employee_name = ?, " +
                "email = ?, department = ? where employee_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Email: ");
            String email = sc.nextLine();

            System.out.print("Enter New Department: ");
            String department = sc.nextLine();

            if (name.isEmpty() || email.isEmpty() || department.isEmpty()) {
                System.out.println("Enter valid details.");
                return;
            }

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setInt(4, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Employee details updated successfully.");
            } else {
                System.out.println("Employee not found.");
            }
        }
    }

    static void updateSalary() throws SQLException {

        String sql = "update employees set salary = ? where employee_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (salary <= 0) {
                System.out.println("Salary must be greater than zero.");
                return;
            }

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Salary updated successfully.");
            } else {
                System.out.println("Employee not found.");
            }
        }
    }

    static void deleteEmployee() throws SQLException {

        String sql = "delete from employees where employee_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Employee not found.");
            }
        }
    }

    static void displayByDepartment() throws SQLException {

        String sql = "select * from employees where department = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println(
                        rs.getInt("employee_id") + " | " +
                        rs.getString("employee_name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("department") + " | " +
                        rs.getDouble("salary")
                    );
                }

                if (!found) {
                    System.out.println("No employees found in this department.");
                }
            }
        }
    }

    static void highestPaidEmployee() throws SQLException {

        String sql = "select * from employees order by salary desc limit 1";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Highest Paid Employee:");

                System.out.println(
                    rs.getInt("employee_id") + " | " +
                    rs.getString("employee_name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getDouble("salary")
                );
            } else {
                System.out.println("No employees found.");
            }
        }
    }

    static void averageSalary() throws SQLException {

        String sql = "select avg(salary) as average_salary from employees";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                if (rs.getObject("average_salary") == null) {
                    System.out.println("No employee salary records found.");
                } else {
                    System.out.println(
                        "Average Salary: " +
                        rs.getDouble("average_salary")
                    );
                }
            }
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {
            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            try {
                System.out.print("Enter Your Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        viewAllEmployees();
                        break;

                    case 3:
                        searchEmployee();
                        break;

                    case 4:
                        updateEmployee();
                        break;

                    case 5:
                        updateSalary();
                        break;

                    case 6:
                        deleteEmployee();
                        break;

                    case 7:
                        displayByDepartment();
                        break;

                    case 8:
                        highestPaidEmployee();
                        break;

                    case 9:
                        averageSalary();
                        break;

                    case 10:
                        System.out.println("Thank you! Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice. Enter 1 to 10.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }

        } while (choice != 10);

        sc.close();
    }
}
