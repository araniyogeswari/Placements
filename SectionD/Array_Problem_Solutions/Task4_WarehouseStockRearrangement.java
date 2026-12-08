import java.util.Arrays;

public class Task4_WarehouseStockRearrangement {
    public static void main(String[] args) {
        int[] stock = {0, 25, 0, 40, 15, 0, 30};

        int position = 0;

        for (int value : stock) {
            if (value != 0) {
                stock[position] = value;
                position++;
            }
        }

        while (position < stock.length) {
            stock[position] = 0;
            position++;
        }

        System.out.println("Rearranged Stock: " + Arrays.toString(stock));
    }
}
