
import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company",
                "root",
                "password"
            );

            int choice;

            do {
                System.out.println("\n===== Employee Department Report =====");
                System.out.println("1. Display All Employees");
                System.out.println("2. Display Employees by Department");
                System.out.println("3. Count Employees in Each Department");
                System.out.println("4. Calculate Average Salary");
                System.out.println("5. Display Employees Above Department Average");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(
                            "select * from employees"
                        );

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("employee_id") + " " +
                                rs.getString("employee_name") + " " +
                                rs.getString("department") + " " +
                                rs.getDouble("salary")
                            );
                        }

                        break;

                    case 2:
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        String query =
                            "select * from employees where department = ?";

                        PreparedStatement ps =
                            con.prepareStatement(query);

                        ps.setString(1, dept);

                        ResultSet rs2 = ps.executeQuery();

                        boolean found = false;

                        while (rs2.next()) {
                            found = true;

                            System.out.println(
                                rs2.getInt("employee_id") + " " +
                                rs2.getString("employee_name") + " " +
                                rs2.getString("department") + " " +
                                rs2.getDouble("salary")
                            );
                        }

                        if (!found) {
                            System.out.println("No employees found.");
                        }

                        break;

                    case 3:
                        String countQuery =
                            "select department, count(*) as total " +
                            "from employees group by department";

                        Statement st2 = con.createStatement();

                        ResultSet rs3 =
                            st2.executeQuery(countQuery);

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getString("department") +
                                " : " +
                                rs3.getInt("total")
                            );
                        }

                        break;

                    case 4:
                        String avgQuery =
                            "select avg(salary) as average_salary from employees";

                        Statement st3 = con.createStatement();

                        ResultSet rs4 =
                            st3.executeQuery(avgQuery);

                        if (rs4.next()) {
                            System.out.println(
                                "Average Salary: " +
                                rs4.getDouble("average_salary")
                            );
                        }

                        break;

                    case 5:
                        String aboveAvgQuery =
                            "select e.* from employees e " +
                            "where e.salary > (" +
                            "select avg(e2.salary) from employees e2 " +
                            "where e2.department = e.department)";

                        Statement st4 = con.createStatement();

                        ResultSet rs5 =
                            st4.executeQuery(aboveAvgQuery);

                        while (rs5.next()) {
                            System.out.println(
                                rs5.getInt("employee_id") + " " +
                                rs5.getString("employee_name") + " " +
                                rs5.getString("department") + " " +
                                rs5.getDouble("salary")
                            );
                        }

                        break;

                    case 6:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 6);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
