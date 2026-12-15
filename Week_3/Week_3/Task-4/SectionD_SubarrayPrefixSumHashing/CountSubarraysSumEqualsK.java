import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 1. Count the number of subarrays whose sum equals K.
 *
 * <p>Uses prefix sum + frequency map. At each index, any earlier prefix sum equal to
 * {@code currentSum - k} forms a subarray ending at the current index with sum {@code k}.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class CountSubarraysSumEqualsK {

    /**
     * Returns the count of contiguous subarrays in {@code nums} whose sum equals {@code k}.
     */
    public static int countSubarrays(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> prefixFreq = new HashMap<>();
        prefixFreq.put(0, 1);

        int runningSum = 0;
        int count = 0;

        for (int num : nums) {
            runningSum += num;
            // Query before inserting runningSum so k == 0 does not match the empty subarray.
            count += prefixFreq.getOrDefault(runningSum - k, 0);
            prefixFreq.put(runningSum, prefixFreq.getOrDefault(runningSum, 0) + 1);
        }
        return count;
    }

    private static void verify(int[] nums, int k, int expected) {
        int actual = countSubarrays(nums, k);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s, k=%d: expected %d, got %d",
                            Arrays.toString(nums), k, expected, actual));
        }
        System.out.printf("nums=%s, k=%d -> count=%d%n", Arrays.toString(nums), k, actual);
    }

    public static void main(String[] args) {
        verify(new int[]{1, 1, 1}, 2, 2);
        verify(new int[]{1, 2, 3}, 3, 2);
        verify(new int[]{10, 2, -2, -20, 10}, -10, 3);
        verify(new int[]{0, 0, 0}, 0, 6);
        verify(new int[]{}, 0, 0);
        System.out.println("All CountSubarraysSumEqualsK tests passed.");
    }
}
