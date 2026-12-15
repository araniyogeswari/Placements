import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 2. Find whether an array contains a zero-sum subarray.
 *
 * <p>Uses prefix sum + hash set. A contiguous subarray has sum 0 iff either a prefix sum
 * equals 0 or the same prefix sum appears more than once.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class HasZeroSumSubarray {

    /**
     * Returns {@code true} if {@code nums} contains at least one non-empty contiguous subarray
     * whose elements sum to 0.
     */
    public static boolean hasZeroSumSubarray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }

        Set<Integer> seenPrefixes = new HashSet<>();
        seenPrefixes.add(0);

        int runningSum = 0;
        for (int num : nums) {
            runningSum += num;
            if (!seenPrefixes.add(runningSum)) {
                return true;
            }
        }
        return false;
    }

    private static void verify(int[] nums, boolean expected) {
        boolean actual = hasZeroSumSubarray(nums);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %b, got %b",
                            Arrays.toString(nums), expected, actual));
        }
        System.out.printf("nums=%s -> hasZeroSum=%b%n", Arrays.toString(nums), actual);
    }

    public static void main(String[] args) {
        verify(new int[]{4, 2, -3, 1, 6}, true);
        verify(new int[]{4, 2, 0, 1, 6}, true);
        verify(new int[]{-3, 2, 3, 1, 6}, false);
        verify(new int[]{1, -1}, true);
        verify(new int[]{0}, true);
        verify(new int[]{}, false);
        System.out.println("All HasZeroSumSubarray tests passed.");
    }
}
