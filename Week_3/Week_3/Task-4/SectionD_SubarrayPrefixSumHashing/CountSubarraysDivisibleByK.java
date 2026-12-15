import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 4. Count the number of subarrays whose sum is divisible by K.
 *
 * <p>Two prefix sums have a difference divisible by {@code k} iff they share the same
 * non-negative remainder modulo {@code |k|}.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(min(n, |k|))
 */
public class CountSubarraysDivisibleByK {

    /**
     * Returns the count of contiguous subarrays in {@code nums} whose sum is divisible by {@code k}.
     * When {@code k == 0}, delegates to exact zero-sum subarray counting.
     */
    public static int countDivisibleByK(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (k == 0) {
            return CountSubarraysSumEqualsK.countSubarrays(nums, 0);
        }

        int mod = Math.abs(k);
        Map<Integer, Integer> remFreq = new HashMap<>();
        remFreq.put(0, 1);

        int rem = 0;
        int count = 0;

        for (int num : nums) {
            // Normalize negative remainders into [0, mod - 1].
            rem = ((rem + num) % mod + mod) % mod;
            int matches = remFreq.getOrDefault(rem, 0);
            count += matches;
            remFreq.put(rem, matches + 1);
        }
        return count;
    }

    private static void verify(int[] nums, int k, int expected) {
        int actual = countDivisibleByK(nums, k);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s, k=%d: expected %d, got %d",
                            Arrays.toString(nums), k, expected, actual));
        }
        System.out.printf("nums=%s, k=%d -> count=%d%n", Arrays.toString(nums), k, actual);
    }

    public static void main(String[] args) {
        verify(new int[]{4, 5, 0, -2, -3, 1}, 5, 7);
        verify(new int[]{5}, 9, 0);
        verify(new int[]{-1, 2, 9}, 2, 2);
        verify(new int[]{2, -2, 2, -4}, -6, 2);
        verify(new int[]{0, 0}, 0, 3);
        verify(new int[]{}, 5, 0);
        System.out.println("All CountSubarraysDivisibleByK tests passed.");
    }
}
