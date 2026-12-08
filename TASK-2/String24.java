public class String24 {
    public static void main(String[] args) {
        String s = "programming";
        boolean[] visited = new boolean[256];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!visited[ch]) {
                result.append(ch);
                visited[ch] = true;
            }
        }

        System.out.println(result);
    }
}
