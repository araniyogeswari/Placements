
public class Q11 {
    public static void main(String[] args) {
        int[] arr = {3, 2, 7, 10};

        int prev2 = 0;
        int prev1 = 0;

        for (int num : arr) {
            int current = Math.max(prev1, prev2 + num);

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println(prev1);
    }
}
