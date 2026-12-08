package traininginstitute;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrainingInstituteService service = new TrainingInstituteService();
        int choice = -1;

        do {
            System.out.println("\n===== TRAINING INSTITUTE MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Display All Courses");
            System.out.println("6. Search Student");
            System.out.println("7. Update Student");
            System.out.println("8. Delete Student");
            System.out.println("9. Display Enrollments");
            System.out.println("10. Display Pending Fees");
            System.out.println("11. Display Course Collection");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Department: ");
                        String dept = sc.nextLine();
                        service.addStudent(new Student(0, name, email, phone, dept));
                        break;

                    case 2:
                        System.out.print("Course Name: ");
                        String courseName = sc.nextLine();
                        System.out.print("Course Fee: ");
                        double fee = Double.parseDouble(sc.nextLine());
                        System.out.print("Duration in Months: ");
                        int duration = Integer.parseInt(sc.nextLine());
                        service.addCourse(new Course(0, courseName, fee, duration));
                        break;

                    case 3:
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine());
                        System.out.print("Course ID: ");
                        int cid = Integer.parseInt(sc.nextLine());
                        System.out.print("Amount Paid: ");
                        double amount = Double.parseDouble(sc.nextLine());
                        service.enrollStudent(sid, cid, amount);
                        break;

                    case 4:
                        service.loadStudents();
                        break;

                    case 5:
                        service.displayCourses();
                        break;

                    case 6:
                        System.out.print("Enter Student ID: ");
                        service.searchStudent(Integer.parseInt(sc.nextLine()));
                        break;

                    case 7:
                        System.out.print("Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("New Name: ");
                        String newName = sc.nextLine();
                        System.out.print("New Email: ");
                        String newEmail = sc.nextLine();
                        System.out.print("New Phone: ");
                        String newPhone = sc.nextLine();
                        System.out.print("New Department: ");
                        String newDept = sc.nextLine();
                        service.updateStudent(new Student(id, newName, newEmail,
                                                          newPhone, newDept));
                        break;

                    case 8:
                        System.out.print("Enter Student ID: ");
                        service.deleteStudent(Integer.parseInt(sc.nextLine()));
                        break;

                    case 9:
                        service.displayEnrollments();
                        break;

                    case 10:
                        service.displayPendingFees();
                        break;

                    case 11:
                        service.displayCollection();
                        break;

                    case 0:
                        System.out.println("Application Closed");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric input.");
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);

        sc.close();
    }
}
