
import java.util.*;

public class Q8 {
    public static void main(String[] args) {

        int[] arr = {4, 2, 4, 3, 2, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0;
        int result = Integer.MAX_VALUE;

        for (int num : map.keySet()) {

            int freq = map.get(num);

            if (freq > maxFreq ||
               (freq == maxFreq && num < result)) {

                maxFreq = freq;
                result = num;
            }
        }

        System.out.println(result);
    }
}
