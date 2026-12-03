import java.util.HashMap;

public class Hash_Map{
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Arani");
        students.put(102, "Rahul");
        students.put(103, "Saran");
        students.put(104, "Priya");
   System.out.println("Student Details: " + students);
        System.out.println("Student 101: " + students.get(101));
        students.remove(102);
        System.out.println("After Removing: " + students);
        System.out.println("Contains Key 103: " + students.containsKey(103));
        System.out.println("Contains Value Arani: " + students.containsValue("Arani"));
        System.out.println("Total Students: " + students.size());
    }
}