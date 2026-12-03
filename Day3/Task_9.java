class StringExtractor {
    String sentence;
}
class Task_9{
    public static void main(String[] args) {

        StringExtractor obj = new StringExtractor();

        // Initialize sentence
        obj.sentence = "Java Full Stack Developer";

        // Extract Java
        String first = obj.sentence.substring(0, 4);

        // Extract Full
        String second = obj.sentence.substring(5, 9);

        // Extract remaining text
        String third = obj.sentence.substring(10);

        // Print extracted parts
        System.out.println("First part: " + first);
        System.out.println("Second part: " + second);
        System.out.println("Remaining text: " + third);
    }
}