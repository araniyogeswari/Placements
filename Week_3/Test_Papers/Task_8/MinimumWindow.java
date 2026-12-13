
import java.util.*;

public class MinimumWindow {

    static String findWindow(String s, String t) {
        if (s.length() < t.length() || t.length() == 0)
            return "";

        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for (char ch : t.toCharArray()) {
            need.put(ch, need.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int formed = 0;
        int required = need.size();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            window.put(ch, window.getOrDefault(ch, 0) + 1);

            if (need.containsKey(ch) &&
                window.get(ch).intValue() ==
                need.get(ch).intValue()) {
                formed++;
            }

            while (formed == required) {
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    start = left;
                }

                char c = s.charAt(left);
                window.put(c, window.get(c) - 1);

                if (need.containsKey(c) &&
                    window.get(c) < need.get(c)) {
                    formed--;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE)
            return "";

        return s.substring(start, start + minLength);
    }

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";

        String result = findWindow(s, t);

        if (result.isEmpty())
            System.out.println("No Window");
        else
            System.out.println(result);
    }
}
