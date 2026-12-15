import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 3. Find the longest subarray whose sum equals K.
 *
 * <p>Uses prefix sum + earliest-index map. Storing only the first occurrence of each prefix sum
 * ensures we always maximize {@code i - firstIndex(runningSum - k)}.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class LongestSubarraySumEqualsK {

    /**
     * Returns the length of the longest contiguous subarray in {@code nums} whose sum equals {@code k}.
     */
    public static int longestSubarray(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int runningSum = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            runningSum += nums[i];
            if (firstIndex.containsKey(runningSum - k)) {
                maxLen = Math.max(maxLen, i - firstIndex.get(runningSum - k));
            }
            // Keep the earliest index only so future matches yield longer subarrays.
            firstIndex.putIfAbsent(runningSum, i);
        }
        return maxLen;
    }

    private static void verify(int[] nums, int k, int expected) {
        int actual = longestSubarray(nums, k);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s, k=%d: expected %d, got %d",
                            Arrays.toString(nums), k, expected, actual));
        }
        System.out.printf("nums=%s, k=%d -> maxLen=%d%n", Arrays.toString(nums), k, actual);
    }

    public static void main(String[] args) {
        verify(new int[]{10, 5, 2, 7, 1, 9}, 15, 4);
        verify(new int[]{-5, 8, -14, 2, 4, 12}, -5, 5);
        verify(new int[]{1, -1, 5, -2, 3}, 3, 4);
        verify(new int[]{2, 0, 0, 3}, 3, 3);
        verify(new int[]{1, 2, 3}, 10, 0);
        verify(new int[]{}, 0, 0);
        System.out.println("All LongestSubarraySumEqualsK tests passed.");
    }
}
