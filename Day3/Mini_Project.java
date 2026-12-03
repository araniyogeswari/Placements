import java.util.Scanner;
class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int[] marks = new int[3];
    public Student(int studentId, String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }
    public void setMarks(int m1, int m2, int m3) {
        marks[0] = m1;
        marks[1] = m2;
        marks[2] = m3;
    }
    public int calculateTotal() {
        return marks[0] + marks[1] + marks[2];
    }
    public double calculateAverage() {
        return calculateTotal() / 3.0;
    }
    public String calculateGrade() {
        double average = calculateAverage();
        if (average >= 90)
            return "A+";
        else if (average >= 80)
            return "A";
        else if (average >= 70)
            return "B";
        else if (average >= 60)
            return "C";
        else if (average >= 50)
            return "D";
        else
            return "Fail";
    }
    public String calculateResult() {
        if (marks[0] >= 35 && marks[1] >= 35 && marks[2] >= 35) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }
    public void displayStudent() {
        System.out.println("\n===== STUDENT REPORT =====");
        System.out.println("Student ID   : " + studentId);
        System.out.println("Name         : " + studentName);
        System.out.println("Department   : " + department);
        System.out.println("Total Marks  : " + calculateTotal());
        System.out.println("Average      : " + calculateAverage());
        System.out.println("Grade        : " + calculateGrade());
        System.out.println("Result       : " + calculateResult());
    }
}
public class Mini_Project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.print("\nEnter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        Student student = new Student(id, name, department);
        System.out.print("\nEnter Subject 1 Marks: ");
        int m1 = sc.nextInt();
        System.out.print("Enter Subject 2 Marks: ");
        int m2 = sc.nextInt();
        System.out.print("Enter Subject 3 Marks: ");
        int m3 = sc.nextInt();
        student.setMarks(m1, m2, m3);
        student.displayStudent();
        sc.close();
    }
}
