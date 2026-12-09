import java.util.Scanner;
public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] unique = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (arr[i] == unique[j]) {
                    found = true;
                    break;
                }
            }

            if (!found)
                unique[count++] = arr[i];
        }

        for (int i = 0; i < count; i++)
            System.out.print(unique[i] + " ");

        sc.close();
    }
}