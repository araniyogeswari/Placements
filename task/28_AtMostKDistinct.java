import java.util.*;
class AtMostKDistinct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next(); int k = sc.nextInt();
        Map<Character,Integer> m = new HashMap<>();
        int l = 0, ans = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r); m.put(c,m.getOrDefault(c,0)+1);
            while (m.size() > k) {
                char x = s.charAt(l++);
                m.put(x,m.get(x)-1);
                if (m.get(x) == 0) m.remove(x);
            }
            ans = Math.max(ans,r-l+1);
        }
        System.out.println(ans);
    }
}