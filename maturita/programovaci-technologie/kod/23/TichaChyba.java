import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TichaChyba {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        for (Integer x : a) {
            System.out.print(x + " ");
            if (x == 3) a.remove(x);        // předposlední prvek
        }
        System.out.println("-> " + a);
    }
}
