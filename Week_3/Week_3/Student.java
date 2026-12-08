
class Student {
    int studentId;
    String name;
    String department;
    int mark1, mark2, mark3;

    Student(int studentId, String name, String department,
            int mark1, int mark2, int mark3) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    String calculateResult() {
        if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Subject 1 Marks: " + mark1);
        System.out.println("Subject 2 Marks: " + mark2);
        System.out.println("Subject 3 Marks: " + mark3);
        System.out.println("Total Marks: " + calculateTotal() + "/300");
        System.out.printf("Percentage: %.2f%%%n", calculatePercentage());
        System.out.println("Result: " + calculateResult());
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {
        Student student1 = new Student(101, "Arun", "CSE", 85, 90, 80);
        Student student2 = new Student(102, "Priya", "AI&DS", 70, 65, 75);
        Student student3 = new Student(103, "Rahul", "ECE", 80, 30, 60);

        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
    }
}
