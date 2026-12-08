import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Task2_ECommerceDuplicateOrderDetection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of order IDs: ");
        int n = sc.nextInt();

        int[] orders = new int[n];
        System.out.println("Enter order IDs:");
        for (int i = 0; i < n; i++) {
            orders[i] = sc.nextInt();
        }

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (int orderId : orders) {
            if (!seen.add(orderId)) {
                duplicates.add(orderId);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate order IDs found");
        } else {
            System.out.println("Duplicate Order IDs: " + duplicates);
        }

        sc.close();
    }
}
