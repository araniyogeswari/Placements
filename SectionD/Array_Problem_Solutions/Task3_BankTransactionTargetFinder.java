import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Task3_BankTransactionTargetFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();

        int[] amounts = new int[n];
        System.out.println("Enter transaction amounts:");
        for (int i = 0; i < n; i++) {
            amounts[i] = sc.nextInt();
        }

        System.out.print("Enter target amount: ");
        int target = sc.nextInt();

        Map<Integer, Integer> visited = new HashMap<>();
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int required = target - amounts[i];

            if (visited.containsKey(required)) {
                int firstIndex = visited.get(required);
                System.out.println("Matching transactions: "
                        + amounts[firstIndex] + " and " + amounts[i]);
                System.out.println("Indices: " + firstIndex + " and " + i);
                found = true;
                break;
            }

            visited.putIfAbsent(amounts[i], i);
        }

        if (!found) {
            System.out.println("No matching transactions");
        }

        sc.close();
    }
}
