import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 4. Find the longest subarray whose sum is divisible by K.
 *
 * <p>Tracks normalized prefix remainders modulo {@code |k|} and stores only the earliest index
 * for each remainder so {@code i - firstIndex(rem)} is maximized.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(min(n, |k|))
 */
public class LongestSubarrayDivisibleByK {

    /**
     * Returns the longest contiguous subarray in {@code nums} whose sum is divisible by {@code k}.
     * When {@code k == 0}, finds the longest subarray with sum equal to 0.
     */
    public static int[] findLongestDivisibleByK(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }
        if (k == 0) {
            return longestZeroSum(nums);
        }

        long mod = Math.abs((long) k);
        Map<Long, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0L, -1);

        long rem = 0;
        int maxLen = 0;
        int bestStart = 0;

        for (int i = 0; i < nums.length; i++) {
            rem = ((rem + nums[i]) % mod + mod) % mod;
            if (firstIndex.containsKey(rem)) {
                int len = i - firstIndex.get(rem);
                if (len > maxLen) {
                    maxLen = len;
                    bestStart = firstIndex.get(rem) + 1;
                }
            } else {
                firstIndex.put(rem, i);
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + maxLen);
    }

    private static int[] longestZeroSum(int[] nums) {
        Map<Long, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0L, -1);

        long sum = 0;
        int maxLen = 0;
        int bestStart = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (firstIndex.containsKey(sum)) {
                int len = i - firstIndex.get(sum);
                if (len > maxLen) {
                    maxLen = len;
                    bestStart = firstIndex.get(sum) + 1;
                }
            } else {
                firstIndex.put(sum, i);
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + maxLen);
    }

    private static void verify(int[] nums, int k, int[] expected) {
        int[] actual = findLongestDivisibleByK(nums, k);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    String.format("Failed for nums=%s, k=%d: expected %s, got %s",
                            Arrays.toString(nums), k, Arrays.toString(expected), Arrays.toString(actual)));
        }
        System.out.printf("nums=%s, k=%d -> longest=%s (len=%d)%n",
                Arrays.toString(nums), k, Arrays.toString(actual), actual.length);
    }

    public static void main(String[] args) {
        verify(new int[]{2, 7, 6, 1, 4, 5}, 3, new int[]{7, 6, 1, 4});
        verify(new int[]{-2, 2, -5, 12, -11, -1, 7}, 3, new int[]{2, -5, 12, -11, -1});
        verify(new int[]{1, 2}, 5, new int[]{});
        verify(new int[]{1, -1, 2}, 0, new int[]{1, -1});
        System.out.println("All LongestSubarrayDivisibleByK tests passed.");
    }
}
