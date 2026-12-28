import java.util.*;
class MaximumEveryWindow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextLong();
        if (k < 1 || k > n) return;
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!q.isEmpty() && q.peek() <= i-k) q.poll();
            while (!q.isEmpty() && a[q.peekLast()] <= a[i]) q.pollLast();
            q.add(i);
            if (i >= k-1) System.out.print(a[q.peek()] + " ");
        }
    }
}