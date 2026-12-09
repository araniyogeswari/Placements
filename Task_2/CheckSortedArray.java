import java.util.Scanner;

public class CheckSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        boolean sorted = true;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    sorted = false;
                    break;
                }
            }
            if (!sorted)
                break;
        }
        System.out.println(sorted ? "Sorted" : "Not Sorted");
        sc.close();
    }
}