
import java.sql.*;
import java.util.Scanner;

public class EmployeeBatchInsertion {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String pass = "_Araniyogi97";

        String query = "INSERT INTO employees(employee_name,designation,department,salary) VALUES(?,?,?,?)";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in);
             PreparedStatement ps = con.prepareStatement(query)) {

            for (int i = 1; i <= 10; i++) {
                System.out.println("\nEnter Employee " + i + " Details");

                System.out.print("Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Designation: ");
                String designation = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, designation);
                ps.setString(3, department);
                ps.setDouble(4, salary);

                ps.addBatch();
            }

            try {
                int[] results = ps.executeBatch();
                int count = 0;

                for (int result : results) {
                    if (result >= 0 || result == Statement.SUCCESS_NO_INFO) {
                        count++;
                    }
                }

                System.out.println("\nBatch insertion completed.");
                System.out.println("Successfully processed records: " + count);

            } catch (BatchUpdateException e) {
                int count = 0;

                for (int result : e.getUpdateCounts()) {
                    if (result >= 0 || result == Statement.SUCCESS_NO_INFO) {
                        count++;
                    }
                }

                System.out.println("Batch insertion failed.");
                System.out.println("Successfully processed before failure: " + count);
                System.out.println("Error: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
