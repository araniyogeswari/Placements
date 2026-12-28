import java.util.*;
class MaximumVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int k = sc.nextInt(), count = 0, max = 0;
        if (k < 1 || k > s.length()) { System.out.println(-1); return; }
        for (int i = 0; i < k; i++)
            if ("aeiouAEIOU".indexOf(s.charAt(i)) >= 0) count++;
        max = count;
        for (int i = k; i < s.length(); i++) {
            if ("aeiouAEIOU".indexOf(s.charAt(i-k)) >= 0) count--;
            if ("aeiouAEIOU".indexOf(s.charAt(i)) >= 0) count++;
            max = Math.max(max, count);
        }
        System.out.println(max);
    }
}