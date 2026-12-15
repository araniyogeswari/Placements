import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 3. Find the number of subarrays having the same sum as their length.
 *
 * <p>A subarray {@code nums[l..r]} satisfies {@code sum(l..r) == r - l + 1} iff
 * {@code sum_{i=l..r} (nums[i] - 1) == 0}. Subtracting {@code 1} from every element reduces the
 * problem to counting zero-sum subarrays.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class CountSubarraysSumEqualsLength {

    /**
     * Returns the count of contiguous subarrays whose sum equals their length.
     */
    public static long countSumEqualsLength(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Long, Long> freq = new HashMap<>();
        freq.put(0L, 1L);

        long shiftedPrefix = 0;
        long count = 0;

        for (int num : nums) {
            shiftedPrefix += (long) num - 1L;
            long matches = freq.getOrDefault(shiftedPrefix, 0L);
            count += matches;
            freq.put(shiftedPrefix, matches + 1L);
        }
        return count;
    }

    private static void verify(int[] nums, long expected) {
        long actual = countSumEqualsLength(nums);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %d, got %d",
                            Arrays.toString(nums), expected, actual));
        }
        System.out.printf("nums=%s -> count=%d%n", Arrays.toString(nums), actual);
    }

    public static void main(String[] args) {
        verify(new int[]{1, 0, 2}, 3);
        verify(new int[]{1, 1, 1}, 6);
        verify(new int[]{2, 0, 0, 2}, 4);
        verify(new int[]{0, 0, 0}, 0);
        verify(new int[]{}, 0);
        System.out.println("All CountSubarraysSumEqualsLength tests passed.");
    }
}
