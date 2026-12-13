
import java.util.Scanner;

class LongestPalindrome {
    static String expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() &&
               s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        return s.substring(left + 1, right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            String a = expand(s, i, i);
            String b = expand(s, i, i + 1);

            if (a.length() > result.length())
                result = a;

            if (b.length() > result.length())
                result = b;
        }

        System.out.println(result);
    }
}
