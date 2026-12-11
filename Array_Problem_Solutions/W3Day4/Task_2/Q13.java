import java.util.*;
public  class Q13 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 4, 5};

        HashSet<Integer> set = new HashSet<>();

        int duplicate = -1;

        for (int num : arr) {
            if (!set.add(num)) {
                duplicate = num;
            }
        }

        int missing = -1;

        for (int i = 1; i <= arr.length; i++) {
            if (!set.contains(i)) {
                missing = i;
                break;
            }
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);
    }
}
