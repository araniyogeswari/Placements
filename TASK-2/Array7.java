import java.util.Arrays;
public class Array7 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 20};
        Arrays.sort(arr);
        int largest = arr[arr.length - 1];
        int second = -1;
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] != largest) {
                second = arr[i];
                break;
            }
        }
        if (second == -1) {
            System.out.println("Second largest element not found");
        } else {
            System.out.println("Second largest: " + second);
        }
    }
}
/*
public class Basic1 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 20};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                second = largest;
                largest = num;
            } else if (num > second && num != largest) {
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second largest element not found");
        } else {
            System.out.println("Second largest: " + second);
        }
    }
}
 */