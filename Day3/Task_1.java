
public class Task_1 {
    public static void main(String[] args) {
        String name = "Arani Yogeswari";
        System.out.println("Length: " + name.length());
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println("Count: " + name.length());
        for (int i = 0; i < name.length(); i++) {
            System.out.println(name.charAt(i));
        }
        String str = "Arani";
        System.out.println(str.equals(name));
    }
}
