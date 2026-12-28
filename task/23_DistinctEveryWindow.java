import java.util.*;
class DistinctEveryWindow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (k < 1 || k > n) return;
        Map<Integer,Integer> m = new HashMap<>();
        for (int i = 0; i < k; i++) m.put(a[i], m.getOrDefault(a[i],0)+1);
        System.out.print(m.size() + " ");
        for (int i = k; i < n; i++) {
            m.put(a[i-k], m.get(a[i-k])-1);
            if (m.get(a[i-k]) == 0) m.remove(a[i-k]);
            m.put(a[i], m.getOrDefault(a[i],0)+1);
            System.out.print(m.size() + " ");
        }
    }
}