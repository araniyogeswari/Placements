
import java.util.*;

public class Q15 {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr1) {
            set.add(num);
        }

        boolean disjoint = true;

        for (int num : arr2) {
            if (set.contains(num)) {
                disjoint = false;
                break;
            }
        }

        System.out.println(disjoint);
    }
}
