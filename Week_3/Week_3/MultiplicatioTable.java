public class MultiplicatioTable {
    public static void main(String[] args) {
        int n = 3;
        for (int i = 1; i <= n; i++) {
            System.out.println("Multiplication Table of " + i);
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        }
    }
}
