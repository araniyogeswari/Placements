import java.util.Scanner;

public class SecondSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int smallest = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < smallest)
                smallest = arr[i];
        }

        int second = Integer.MAX_VALUE;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] > smallest && (!found || arr[i] < second)) {
                second = arr[i];
                found = true;
            }
        }

        if (found)
            System.out.println(second);
        else
            System.out.println("No second smallest element");

        sc.close();
    }
}