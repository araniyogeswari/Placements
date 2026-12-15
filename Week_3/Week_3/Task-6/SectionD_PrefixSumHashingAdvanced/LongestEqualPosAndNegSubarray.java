import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 2. Find the longest subarray having an equal number of positive and negative elements.
 *
 * <p>Maps positive elements to {@code +1}, negative elements to {@code -1}, and {@code 0} to
 * {@code 0}, reducing the problem to finding the longest zero-sum subarray.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class LongestEqualPosAndNegSubarray {

    /**
     * Returns the longest contiguous subarray having an equal count of positive and negative
     * elements (zeros are treated as neutral).
     */
    public static int[] findLongestEqualPosNeg(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }

        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int balance = 0;
        int maxLen = 0;
        int bestStart = 0;

        for (int i = 0; i < nums.length; i++) {
            balance += Integer.compare(nums[i], 0);
            if (firstIndex.containsKey(balance)) {
                int len = i - firstIndex.get(balance);
                if (len > maxLen) {
                    maxLen = len;
                    bestStart = firstIndex.get(balance) + 1;
                }
            } else {
                firstIndex.put(balance, i);
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + maxLen);
    }

    private static void verify(int[] nums, int[] expected) {
        int[] actual = findLongestEqualPosNeg(nums);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %s, got %s",
                            Arrays.toString(nums), Arrays.toString(expected), Arrays.toString(actual)));
        }
        System.out.printf("nums=%s -> longest=%s (len=%d)%n",
                Arrays.toString(nums), Arrays.toString(actual), actual.length);
    }

    public static void main(String[] args) {
        verify(new int[]{1, -2, 3, 4, -5, -6, 7}, new int[]{1, -2, 3, 4, -5, -6});
        verify(new int[]{-1, 0, 1, 2, -3}, new int[]{-1, 0, 1, 2, -3});
        verify(new int[]{1, 2, 3}, new int[]{});
        verify(new int[]{0, 0}, new int[]{0, 0});
        verify(new int[]{}, new int[]{});
        System.out.println("All LongestEqualPosAndNegSubarray tests passed.");
    }
}
