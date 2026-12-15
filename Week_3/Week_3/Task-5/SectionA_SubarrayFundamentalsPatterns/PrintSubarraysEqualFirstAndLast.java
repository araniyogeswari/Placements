import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 8. Print all subarrays whose first and last elements are equal.
 *
 * <p>Uses a value-to-indices map so we only iterate over matching endpoint pairs {@code (i, j)}
 * where {@code i <= j} and {@code nums[i] == nums[j]}.
 *
 * <p>Time Complexity: O(n + outputSize) to print all matching subarrays; O(n) to count them.
 * <p>Space Complexity: O(n)
 */
public class PrintSubarraysEqualFirstAndLast {

    /**
     * Collects and prints all contiguous subarrays whose first and last elements are equal.
     */
    public static List<int[]> printEqualEndSubarrays(int[] nums) {
        List<int[]> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }

        Map<Integer, List<Integer>> positions = new HashMap<>();
        for (int j = 0; j < nums.length; j++) {
            List<Integer> list = positions.computeIfAbsent(nums[j], key -> new ArrayList<>());
            list.add(j);
            for (int i : list) {
                int[] sub = Arrays.copyOfRange(nums, i, j + 1);
                result.add(sub);
                System.out.println(Arrays.toString(sub));
            }
        }
        return result;
    }

    /**
     * Counts all subarrays whose first and last elements are equal in O(n) time.
     * Each value with frequency {@code f} contributes {@code f * (f + 1) / 2} subarrays.
     */
    public static long countEqualEndSubarrays(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Long> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0L) + 1L);
        }

        long total = 0;
        for (long f : freq.values()) {
            total += f * (f + 1) / 2;
        }
        return total;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 2};
        System.out.println("Subarrays with equal first and last element in " + Arrays.toString(arr) + ":");
        List<int[]> printed = printEqualEndSubarrays(arr);
        long expectedCount = countEqualEndSubarrays(arr);

        if (printed.size() != expectedCount || expectedCount != 7) {
            throw new AssertionError("Expected 7 subarrays, got " + printed.size());
        }
        System.out.println("Total printed: " + printed.size());
        System.out.println("All PrintSubarraysEqualFirstAndLast tests passed.");
    }
}
