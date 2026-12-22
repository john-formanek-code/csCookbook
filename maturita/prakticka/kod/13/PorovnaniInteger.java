import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PorovnaniInteger {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(Arrays.asList(100, 100, 1000, 1000));

        System.out.println(a.get(0) == a.get(1));
        System.out.println(a.get(2) == a.get(3));
        System.out.println(a.get(2).equals(a.get(3)));
        int x = a.get(2);                   // rozbalení na int
        System.out.println(x == a.get(3));
    }
}
