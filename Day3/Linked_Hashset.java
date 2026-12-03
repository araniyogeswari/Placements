import java.util.LinkedHashSet;
class Linked_Hashset{
    public static void main(String []args){
        LinkedHashSet<String> course = new LinkedHashSet<>();
        course.add("java");
        course.add("python");
        course.add("React");
          course.add("sql");
        System.out.println(course);
        System.out.println("Contains java:"+ course.contains("java"));
        course.remove("python");
        System.out.println("After removal "+course);
    }
}