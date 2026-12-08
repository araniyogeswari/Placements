public class String21 {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";
        int[] freq = new int[256];
        boolean found = true;

        if (s1.length() != s2.length()) {
            found = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {
                freq[s1.charAt(i)]++;
                freq[s2.charAt(i)]--;
            }

            for (int x : freq) {
                if (x != 0) {
                    found = false;
                    break;
                }
            }
        }

        System.out.println(found ? "Anagram" : "Not Anagram");
    }
}
