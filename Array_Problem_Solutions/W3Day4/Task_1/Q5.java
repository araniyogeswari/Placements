
public class Q5 {
    public static void main(String[] args) {

        int[] arr = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};

        int x = 5, y = 6;

        int lastX = -1, lastY = -1;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == x) {
                lastX = i;
            }

            if (arr[i] == y) {
                lastY = i;
            }

            if (lastX != -1 && lastY != -1) {
                min = Math.min(min, Math.abs(lastX - lastY));
            }
        }

        System.out.println(min == Integer.MAX_VALUE ? -1 : min);
    }
}
