import java.util.LinkedList;
class Linked_List{
    public static void main(String []args){
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("yogi");
        tasks.add("mama");
        tasks.add("Bhargo");
        tasks.addFirst("Start Training");
        tasks.addLast("Building Project");
        System.out.println(tasks);
        tasks.removeFirst();
        tasks.removeLast();
        System.out.println("After removal "+tasks);
    }
}