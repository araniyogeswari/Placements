import java.util.LinkedHashMap;

public class Linked_HashMap {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        // Adding elements
        students.put(101, "Arani");
        students.put(102, "Rahul");
        students.put(103, "Priya");
        students.put(104, "Saran");

        // Display elements
        System.out.println("Student Details: " + students);

        // Access value
        System.out.println("Student 101: " + students.get(101));

        // Remove element
        students.remove(102);
        System.out.println("After Removing: " + students);

        // Check key
        System.out.println("Contains Key 103: " + students.containsKey(103));

        // Check value
        System.out.println("Contains Value Arani: " + students.containsValue("Arani"));

        // Size
        System.out.println("Total Students: " + students.size());
    }
}