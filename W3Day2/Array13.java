public class Array13 {
    public static void main(String[] args) {
        int[] arr = {10, 25, 30, 45, 50};
        int key = 25;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > key) {
                count++;
            }
        }
        System.out.println("Count = " + count);
    }
}
