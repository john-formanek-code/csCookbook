import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IndexHodnota {
    public static void main(String[] args) {
        List<Integer> cisla = new ArrayList<>(Arrays.asList(5, 1, 8, 2));

        cisla.remove(2);                        // index 2
        System.out.println(cisla);
        cisla.remove(Integer.valueOf(2));       // hodnota 2
        System.out.println(cisla);
    }
}
