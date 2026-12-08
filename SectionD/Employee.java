public class Employee {
    private int id;
    private String name;
    private String designation;
    private String department;
    private double salary;

    public Employee(int id, String name, String designation, String department, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    public Employee(String name, String designation, String department, double salary) {
        this(0, name, designation, department, salary);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String toString() {
        return id + " " + name + " " + designation + " " + department + " " + salary;
    }
}