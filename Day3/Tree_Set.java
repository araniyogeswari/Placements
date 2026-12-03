import java.util.TreeSet;
class Tree_Set{
    public static void main (String[]args){
        TreeSet<String> course = new TreeSet<>();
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