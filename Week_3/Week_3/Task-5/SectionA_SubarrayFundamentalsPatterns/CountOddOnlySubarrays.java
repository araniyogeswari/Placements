import java.util.Arrays;

/**
 * 4. Count the number of subarrays containing only odd numbers.
 *
 * <p>Each maximal contiguous block of {@code m} odd numbers contributes {@code m * (m + 1) / 2}
 * all-odd subarrays. Uses {@code num % 2 != 0} so negative odd integers are handled accurately.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(1)
 */
public class CountOddOnlySubarrays {

    /**
     * Returns the number of contiguous subarrays whose elements are all odd.
     */
    public static long countOddSubarrays(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        long total = 0;
        long streak = 0;
        for (int num : nums) {
            if (num % 2 != 0) {
                streak++;
                total += streak;
            } else {
                streak = 0;
            }
        }
        return total;
    }

    private static void verify(int[] nums, long expected) {
        long actual = countOddSubarrays(nums);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %d, got %d",
                            Arrays.toString(nums), expected, actual));
        }
        System.out.printf("nums=%s -> oddOnlyCount=%d%n", Arrays.toString(nums), actual);
    }

    public static void main(String[] args) {
        verify(new int[]{1, 3, 5}, 6);
        verify(new int[]{1, 3, 2, 5, 7}, 6);
        verify(new int[]{-1, -3, 0, 5}, 4);
        verify(new int[]{2, 4, 6}, 0);
        verify(new int[]{}, 0);
        System.out.println("All CountOddOnlySubarrays tests passed.");
    }
}
