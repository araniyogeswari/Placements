import java.util.HashSet;
class HashSets{
    public static void main(String []args){
        HashSet<String> course = new HashSet<>();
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