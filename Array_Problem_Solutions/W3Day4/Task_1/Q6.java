
public class Q6 {
    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        int total = 0;
        int maxSum = arr[0];
        int minSum = arr[0];

        int currMax = 0;
        int currMin = 0;

        for (int num : arr) {

            currMax = Math.max(num, currMax + num);
            maxSum = Math.max(maxSum, currMax);

            currMin = Math.min(num, currMin + num);
            minSum = Math.min(minSum, currMin);

            total += num;
        }

        if (maxSum < 0) {
            System.out.println(maxSum);
        } else {
            System.out.println(Math.max(maxSum, total - minSum));
        }
    }
}
