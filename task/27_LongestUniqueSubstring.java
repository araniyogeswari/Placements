import java.util.*;
class LongestUniqueSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Map<Character,Integer> m = new HashMap<>();
        int l = 0, ans = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            if (m.containsKey(c)) l = Math.max(l, m.get(c)+1);
            m.put(c,r);
            ans = Math.max(ans,r-l+1);
        }
        System.out.println(ans);
    }
}