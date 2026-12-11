
import java.util.*;

public class Q14 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 1};

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxDistance = 0;

        for (int i = 0; i < arr.length; i++) {

            if (map.containsKey(arr[i])) {
                int distance = i - map.get(arr[i]);

                maxDistance = Math.max(maxDistance, distance);
            } else {
                map.put(arr[i], i);
            }
        }

        System.out.println(maxDistance);
    }
}
