public class Array19 {
    public static void main(String[] args) {
        int n = 3;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n * 3; j++) {
                System.out.print((j - 1) % 3 + 1 + " ");
            }
            System.out.println();
        }
    }
}
