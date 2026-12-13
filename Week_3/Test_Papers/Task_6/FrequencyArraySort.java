
import java.util.*;

public class FrequencyArraySort {
    public static void main(String[] args) {
        int[] arr = {4, 4, 1, 2, 2, 2, 3};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : arr) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        List<Integer> list = new ArrayList<>(map.keySet());

        Collections.sort(list, (a, b) -> {
            if (!map.get(a).equals(map.get(b))) {
                return map.get(a) - map.get(b);
            }
            return a - b;
        });

        for (int x : list) {
            for (int i = 0; i < map.get(x); i++) {
                System.out.print(x + " ");
            }
        }
    }
}
