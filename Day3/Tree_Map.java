import java.util.TreeMap;

public class Tree_Map {
    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        // Adding elements
        students.put(103, "Saran");
        students.put(101, "Arani");
        students.put(104, "Priya");
        students.put(102, "Rahul");

        // Display all elements
        System.out.println("Student Details: " + students);

        // Access value using key
        System.out.println("Student 101: " + students.get(101));

        // Remove an element
        students.remove(102);
        System.out.println("After Removing: " + students);

        // Check key
        System.out.println("Contains Key 103: " + students.containsKey(103));

        // Check value
        System.out.println("Contains Value Arani: " + students.containsValue("Arani"));

        // Find size
        System.out.println("Total Students: " + students.size());

        // Display first and last key
        System.out.println("First Key: " + students.firstKey());
        System.out.println("Last Key: " + students.lastKey());
    }
}