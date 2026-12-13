
import java.util.*;

public class MostFrequentWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().toLowerCase();

        str = str.replaceAll("[^a-z0-9\\s]", " ");
        String[] words = str.trim().split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        String result = "";
        int max = 0;

        for (String word : map.keySet()) {
            int count = map.get(word);

            if (count > max ||
                (count == max && word.compareTo(result) < 0)) {
                max = count;
                result = word;
            }
        }

        System.out.println(result);
    }
}
