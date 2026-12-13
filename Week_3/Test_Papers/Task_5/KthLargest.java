
import java.util.*;

public class KthLargest {
    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 5, 6, 4};
        int k = 2;

        HashSet<Integer> seen = new HashSet<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int x : arr) {
            if (seen.add(x)) {
                pq.add(x);

                if (pq.size() > k) {
                    pq.poll();
                }
            }
        }

        if (pq.size() < k) {
            System.out.println("Kth largest element does not exist");
        } else {
            System.out.println("Kth Largest = " + pq.peek());
        }
    }
}
