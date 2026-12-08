public class Array9 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 3, 4, 3, 5, 6};
        int repeating = -1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    repeating = arr[i];
                    break;
                }
            }
            if (repeating != -1) {
                break;
            }
        }
        if (repeating == -1) {
            System.out.println("No repeating element");
        } else {
            System.out.println("First repeating element: " + repeating);
        }
    }
}
/*
import java.util.HashMap;
public class Basic1 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 3, 4, 3, 5, 6};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int repeating = -1;
        for (int num : arr) {
            if (map.get(num) > 1) {
                repeating = num;
                break;
            }
        }
        if (repeating == -1) {
            System.out.println("No repeating element");
        } else {
            System.out.println("First repeating element: " + repeating);
        }
    }
}
 */