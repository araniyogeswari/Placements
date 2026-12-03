class StringReplacer {
    String sentence;
}
class Task_10{
    public static void main(String[] args) {

        StringReplacer obj = new StringReplacer();
        obj.sentence = "I love Python Programming";
        String modified = obj.sentence.replace("Python", "Java");
        modified = modified.replace('o', '0');
        System.out.println("Original sentence: " + obj.sentence);
        System.out.println("Modified sentence: " + modified);
    }
}