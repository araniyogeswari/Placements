
import java.util.*;

public class EqualZeroOne {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0};

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int sum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                sum--;
            } else {
                sum++;
            }

            if (map.containsKey(sum)) {
                maxLength = Math.max(maxLength, i - map.get(sum));
            } else {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Length = " + maxLength);
    }
}
