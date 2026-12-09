import java.util.Scanner;

public class MaximumRowSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++)
                arr[i][j] = sc.nextInt();
        }

        long maxSum = Long.MIN_VALUE;
        int maxRow = 0;

        for (int i = 0; i < rows; i++) {
            long sum = 0;

            for (int j = 0; j < cols; j++)
                sum += arr[i][j];

            if (sum > maxSum) {
                maxSum = sum;
                maxRow = i;
            }
        }

        System.out.println("Row Number: " + (maxRow + 1));
        System.out.println("Maximum Sum: " + maxSum);

        sc.close();
    }
}