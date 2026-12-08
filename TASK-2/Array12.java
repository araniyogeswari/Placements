public class Array12 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[a.length - 1 - i];
        }
        for (int x : b) {
            System.out.print(x + " ");
        }
    }
}
/*
public class Main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int left = 0, right = a.length - 1;

        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }

        for (int x : a) {
            System.out.print(x + " ");
        }
    }
}
 */