import java.util.*;
class ExactlyKDistinct {
    static int atMost(String s, int k) {
        if (k < 0) return 0;
        Map<Character,Integer> m = new HashMap<>();
        int l = 0, ans = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r); m.put(c,m.getOrDefault(c,0)+1);
            while (m.size() > k) {
                char x = s.charAt(l++); m.put(x,m.get(x)-1);
                if (m.get(x) == 0) m.remove(x);
            }
            ans += r-l+1;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next(); int k = sc.nextInt();
        System.out.println(atMost(s,k)-atMost(s,k-1));
    }
}