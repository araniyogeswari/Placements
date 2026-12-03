import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter working hours: ");
        int hours = sc.nextInt();

        int salary;

        if (hours <= 40) {
            salary = hours * 200;
        } else {
            int regularSalary = 40 * 200;
            int overtimeHours = hours - 40;
            int overtimeSalary = overtimeHours * 300;

            salary = regularSalary + overtimeSalary;
        }

        System.out.println("Weekly Salary = Rs." + salary);
    }
}