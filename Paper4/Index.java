import java.util.Arrays;

public class Index {
    public static void main(String[] args) {

        int[] arr = {0, 5, 0, 3, 12, 0, 8};

        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        System.out.println(Arrays.toString(arr));
    }
}