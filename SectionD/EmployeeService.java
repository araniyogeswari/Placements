import java.util.ArrayList;

public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) throws Exception {
        if (e.getSalary() < 0)
            throw new IllegalArgumentException("Salary cannot be negative");
        dao.insert(e);
    }

    public void displayEmployees() throws Exception {
        ArrayList<Employee> employees = dao.getAll();

        for (Employee e : employees)
            System.out.println(e);
    }

    public void searchEmployee(int id) throws Exception {
        Employee e = dao.search(id);

        if (e != null)
            System.out.println(e);
        else
            System.out.println("Employee not found");
    }

    public void updateSalary(int id, double salary) throws Exception {
        if (salary < 0)
            throw new IllegalArgumentException("Salary cannot be negative");
        dao.updateSalary(id, salary);
    }

    public void deleteEmployee(int id) throws Exception {
        dao.delete(id);
    }
}