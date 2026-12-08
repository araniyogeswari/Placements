import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n1.Insert 2.Display 3.Search 4.Update Salary 5.Delete 6.Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Designation: ");
                    String designation = sc.nextLine();
                    System.out.print("Department: ");
                    String department = sc.nextLine();
                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    service.addEmployee(new Employee(name, designation, department, salary));
                    break;

                case 2:
                    service.displayEmployees();
                    break;

                case 3:
                    System.out.print("Employee ID: ");
                    service.searchEmployee(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Employee ID: ");
                    int id = sc.nextInt();
                    System.out.print("New Salary: ");
                    service.updateSalary(id, sc.nextDouble());
                    break;

                case 5:
                    System.out.print("Employee ID: ");
                    service.deleteEmployee(sc.nextInt());
                    break;

                case 6:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}