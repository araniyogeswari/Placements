class WordAnalyzer {
    String word;
}
class Task_8{
    public static void main(String[] args) {

        WordAnalyzer obj = new WordAnalyzer();

        // Initialize word
        obj.word = "banana";

        // Find first occurrence of 'n'
        int first = obj.word.indexOf('n');

        // Find last occurrence of 'n'
        int last = obj.word.lastIndexOf('n');

        // Print results
        System.out.println("First occurrence of n: " + first);
        System.out.println("Last occurrence of n: " + last);
    }
}
