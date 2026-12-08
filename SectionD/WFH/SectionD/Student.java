import java.util.ArrayList;
import java.util.Scanner;

public class Student{
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        ArrayList<Student> students = dao.getAllStudents();

        while (true) {
            System.out.println("\n1.Display Students");
            System.out.println("2.Search by Department");
            System.out.println("3.Highest Marks");
            System.out.println("4.Insert Student");
            System.out.println("5.Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (Student s : students)
                        System.out.println(s);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter department: ");
                    String department = sc.nextLine();

                    boolean found = false;
                    for (Student s : students) {
                        if (s.getDepartment().equalsIgnoreCase(department)) {
                            System.out.println(s);
                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println("No students found");
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No student records available");
                    } else {
                        Student highest = students.get(0);

                        for (Student s : students) {
                            if (s.getMarks() > highest.getMarks())
                                highest = s;
                        }

                        System.out.println("Highest Marks: " + highest);
                    }
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();

                    dao.insertStudent(new Student(name, email, dept, marks));
                    students = dao.getAllStudents();
                    System.out.println("ArrayList refreshed");
                    break;

                case 5:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}