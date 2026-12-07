import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setMarks(double marks) { this.marks = marks; }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        HashMap<Integer, Student> studentMap = new HashMap<>();

        int choice;
        do {
            System.out.println("\n1. Add student");
            System.out.println("2. Search student");
            System.out.println("3. Update student");
            System.out.println("4. Delete student");
            System.out.println("5. Display all students");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (studentMap.containsKey(id)) {
                        System.out.println("Student ID already exists.");
                        break;
                    }

                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be from 0 to 100.");
                        break;
                    }

                    Student student = new Student(id, name, marks);
                    students.add(student);
                    studentMap.put(id, student);
                    System.out.println("Student added.");
                    break;
                }
                case 2: {
                    System.out.print("Enter student ID to search: ");
                    int id = sc.nextInt();
                    Student student = studentMap.get(id);
                    if (student == null) System.out.println("Student not found.");
                    else student.display();
                    break;
                }
                case 3: {
                    System.out.print("Enter student ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Student student = studentMap.get(id);

                    if (student == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    System.out.print("Enter new name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter new marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be from 0 to 100.");
                        break;
                    }

                    student.setName(name);
                    student.setMarks(marks);
                    System.out.println("Student updated.");
                    break;
                }
                case 4: {
                    System.out.print("Enter student ID to delete: ");
                    int id = sc.nextInt();
                    Student removed = studentMap.remove(id);

                    if (removed == null) {
                        System.out.println("Student not found.");
                    } else {
                        students.remove(removed);
                        System.out.println("Student deleted.");
                    }
                    break;
                }
                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No student records.");
                    } else {
                        for (Student student : students) student.display();
                    }
                    break;
                case 0:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
