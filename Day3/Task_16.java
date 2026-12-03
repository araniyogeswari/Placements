class StudentDetails {
    String details;
}

public class Task_16 {
    public static void main(String[] args) {

        StudentDetails sd = new StudentDetails();

        sd.details = "saran,22,java,85";

        String[] values = sd.details.split(",");

        System.out.println("Name: " + values[0]);
        System.out.println("Age: " + values[1]);
        System.out.println("Course: " + values[2]);
        System.out.println("Marks: " + values[3]);
    }
}