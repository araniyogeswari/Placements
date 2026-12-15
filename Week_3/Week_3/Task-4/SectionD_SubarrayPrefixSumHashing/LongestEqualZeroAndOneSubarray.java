import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 5. Find the longest subarray with an equal number of zeros and ones.
 *
 * <p>Treating every {@code 0} as {@code -1} and {@code 1} as {@code +1} reduces this problem to
 * finding the longest subarray with sum equal to 0.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class LongestEqualZeroAndOneSubarray {

    /**
     * Returns the length of the longest contiguous subarray containing an equal number of
     * {@code 0}s and {@code 1}s.
     */
    public static int findMaxLength(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int balance = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0 && nums[i] != 1) {
                throw new IllegalArgumentException("Expected binary array (0/1), got: " + nums[i]);
            }
            balance += (nums[i] == 0 ? -1 : 1);
            if (firstIndex.containsKey(balance)) {
                maxLen = Math.max(maxLen, i - firstIndex.get(balance));
            } else {
                firstIndex.put(balance, i);
            }
        }
        return maxLen;
    }

    private static void verify(int[] nums, int expected) {
        int actual = findMaxLength(nums);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %d, got %d",
                            Arrays.toString(nums), expected, actual));
        }
        System.out.printf("nums=%s -> maxLen=%d%n", Arrays.toString(nums), actual);
    }

    public static void main(String[] args) {
        verify(new int[]{0, 1}, 2);
        verify(new int[]{0, 1, 0}, 2);
        verify(new int[]{0, 1, 1, 1, 1, 1, 0, 0, 0}, 6);
        verify(new int[]{0, 0, 1, 0, 0, 0, 1, 1}, 6);
        verify(new int[]{1, 1, 1}, 0);
        verify(new int[]{}, 0);
        System.out.println("All LongestEqualZeroAndOneSubarray tests passed.");
    }
}
