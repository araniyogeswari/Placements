import java.util.*;
class MinimumWindowSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next(), t = sc.next();
        if (t.length() > s.length()) { System.out.println(""); return; }
        int[] need = new int[65536];
        for (char c : t.toCharArray()) need[c]++;
        int left = 0, missing = t.length(), start = 0, best = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need[c] > 0) missing--;
            need[c]--;
            while (missing == 0) {
                if (right-left+1 < best) { best = right-left+1; start = left; }
                char x = s.charAt(left++);
                need[x]++;
                if (need[x] > 0) missing++;
            }
        }
        System.out.println(best == Integer.MAX_VALUE ? "" : s.substring(start,start+best));
    }
}