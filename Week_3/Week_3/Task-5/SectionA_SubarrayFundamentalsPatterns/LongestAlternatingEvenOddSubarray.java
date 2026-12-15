import java.util.Arrays;

/**
 * 5. Find the longest subarray containing alternating even and odd numbers.
 *
 * <p>Extends the current alternating run whenever adjacent elements have opposite parity, and
 * resets the run length to 1 otherwise.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(1) extra space
 */
public class LongestAlternatingEvenOddSubarray {

    /**
     * Returns the longest contiguous subarray with alternating even and odd numbers.
     */
    public static int[] findLongestAlternating(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }

        int maxLen = 1;
        int bestStart = 0;
        int currLen = 1;
        int currStart = 0;

        for (int i = 1; i < nums.length; i++) {
            boolean currEven = (nums[i] % 2 == 0);
            boolean prevEven = (nums[i - 1] % 2 == 0);
            if (currEven != prevEven) {
                currLen++;
                if (currLen > maxLen) {
                    maxLen = currLen;
                    bestStart = currStart;
                }
            } else {
                currLen = 1;
                currStart = i;
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + maxLen);
    }

    private static void verify(int[] nums, int[] expected) {
        int[] actual = findLongestAlternating(nums);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %s, got %s",
                            Arrays.toString(nums), Arrays.toString(expected), Arrays.toString(actual)));
        }
        System.out.printf("nums=%s -> longest=%s (len=%d)%n",
                Arrays.toString(nums), Arrays.toString(actual), actual.length);
    }

    public static void main(String[] args) {
        verify(new int[]{5, 10, 20, 6, 3, 8}, new int[]{6, 3, 8});
        verify(new int[]{1, 2, 3, 4, 5, 7, 9}, new int[]{1, 2, 3, 4, 5});
        verify(new int[]{-3, 4, -5, 6}, new int[]{-3, 4, -5, 6});
        verify(new int[]{2, 4, 6}, new int[]{2});
        verify(new int[]{}, new int[]{});
        System.out.println("All LongestAlternatingEvenOddSubarray tests passed.");
    }
}
