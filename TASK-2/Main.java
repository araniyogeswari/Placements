
public class Main {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3, 4, 4, 5};
        int[] b = new int[a.length];
        int k = 0;

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < k; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                b[k++] = a[i];
            }
        }

        for (int i = 0; i < k; i++) {
            System.out.print(b[i] + " ");
        }
    }
}
/*
public class Main {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3, 4, 4, 5};
        int k = 1;

        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[k - 1]) {
                a[k] = a[i];
                k++;
            }
        }

        for (int i = 0; i < k; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
 */