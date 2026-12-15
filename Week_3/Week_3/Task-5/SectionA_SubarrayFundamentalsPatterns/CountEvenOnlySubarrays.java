import java.util.Arrays;

/**
 * 3. Count the number of subarrays containing only even numbers.
 *
 * <p>Each maximal contiguous block of {@code m} even numbers contributes {@code m * (m + 1) / 2}
 * all-even subarrays. Incrementing a running streak and adding it at each even element computes
 * the exact total in one pass.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(1)
 */
public class CountEvenOnlySubarrays {

    /**
     * Returns the number of contiguous subarrays whose elements are all even.
     */
    public static long countEvenSubarrays(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        long total = 0;
        long streak = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                streak++;
                total += streak;
            } else {
                streak = 0;
            }
        }
        return total;
    }

    private static void verify(int[] nums, long expected) {
        long actual = countEvenSubarrays(nums);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %d, got %d",
                            Arrays.toString(nums), expected, actual));
        }
        System.out.printf("nums=%s -> evenOnlyCount=%d%n", Arrays.toString(nums), actual);
    }

    public static void main(String[] args) {
        verify(new int[]{2, 4, 6}, 6);
        verify(new int[]{2, 4, 1, 6, 8}, 6);
        verify(new int[]{-2, 0, -4, 3}, 6);
        verify(new int[]{1, 3, 5}, 0);
        verify(new int[]{}, 0);
        System.out.println("All CountEvenOnlySubarrays tests passed.");
    }
}
