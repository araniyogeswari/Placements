public class Array11 {
    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        int[] b = new int[a.length];
        int k = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                b[k++] = a[i];
            }
        }
        for (int x : b) {
            System.out.print(x + " ");
        }
    }
}
/*
public class Main {
    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        int k = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                int temp = a[i];
                a[i] = a[k];
                a[k] = temp;
                k++;
            }
        }
        for (int x : a) {
            System.out.print(x + " ");
        }
    }
}
 */