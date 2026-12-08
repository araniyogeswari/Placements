public class Array10{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 2, 5};
        int target = 2;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }
        }
        System.out.println("Frequency of " + target + ": " + count);
    }
}
/*
import java.util.HashMap;
public class Basic1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 2, 5};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int target = 2;
        System.out.println("Frequency of " + target + ": "
                + map.getOrDefault(target, 0));
    }
}
 */