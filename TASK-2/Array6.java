public class Array6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2};
        boolean duplicate = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate) {
                break;
            }
        }
        System.out.println(duplicate ? "Duplicates Found" : "No Duplicates");
    }
}
/*
import java.util.HashSet;

public class Array6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2};
        HashSet<Integer> set = new HashSet<>();
        boolean duplicate = false;

        for (int num : arr) {
            if (!set.add(num)) {
                duplicate = true;
                break;
            }
        }

        System.out.println(duplicate ? "Duplicates Found" : "No Duplicates");
    }
}
 */