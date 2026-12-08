public class String25 {
    public static void main(String[] args) {
        String s = "madam";
        int left = 0, right = s.length() - 1;
        boolean found = true;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                found = false;
                break;
            }

            left++;
            right--;
        }

        System.out.println(found ? "Palindrome" : "Not Palindrome");
    }
}
