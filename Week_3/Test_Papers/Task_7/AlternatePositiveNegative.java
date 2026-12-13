
import java.util.*;

public class AlternatePositiveNegative {
    public static void main(String[] args) {
        int[] arr = {1, 2, -3, -4, 5, -6};

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for (int x : arr) {
            if (x > 0)
                pos.add(x);
            else if (x < 0)
                neg.add(x);
        }

        int i = 0, j = 0;

        while (i < pos.size() && j < neg.size()) {
            System.out.print(pos.get(i++) + " ");
            System.out.print(neg.get(j++) + " ");
        }

        while (i < pos.size()) {
            System.out.print(pos.get(i++) + " ");
        }

        while (j < neg.size()) {
            System.out.print(neg.get(j++) + " ");
        }
    }
}
