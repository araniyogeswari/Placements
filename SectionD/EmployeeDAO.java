import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public void insert(Employee e) throws Exception {
        String sql = "INSERT INTO employees(employee_name,designation,department,salary) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDesignation());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());
            ps.executeUpdate();
            System.out.println("Employee inserted successfully");
        }
    }

    public ArrayList<Employee> getAll() throws Exception {
        ArrayList<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("designation"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                ));
            }
        }
        return list;
    }

    public Employee search(int id) throws Exception {
        String sql = "SELECT * FROM employees WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("designation"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );
                }
            }
        }
        return null;
    }

    public void updateSalary(int id, double salary) throws Exception {
        String sql = "UPDATE employees SET salary=? WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0)
                System.out.println("Salary updated successfully");
            else
                System.out.println("Employee not found");
        }
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM employees WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            if (ps.executeUpdate() > 0)
                System.out.println("Employee deleted successfully");
            else
                System.out.println("Employee not found");
        }
    }
}