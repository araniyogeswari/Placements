  import java.util.Scanner;
  public class EmployeeAttendanceSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter total working days: ");
        int workingDays = sc.nextInt();

        System.out.print("Enter present days: ");
        int presentDays = sc.nextInt();

        if (workingDays <= 0 || presentDays < 0 ||
            presentDays > workingDays) {

            System.out.println("Invalid attendance details");

        } else {

            double dailySalary = salary / workingDays;

            double payableSalary = dailySalary * presentDays;

            System.out.println("Daily Salary: " + dailySalary);
            System.out.println("Payable Salary: " + payableSalary);
        }

        sc.close();
    }
}