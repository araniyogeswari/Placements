
public class SubArray18 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                max = Math.max(max, a[i] + a[j]);
            }
        }

        System.out.println("Maximum sum: " + max);
    }
}
