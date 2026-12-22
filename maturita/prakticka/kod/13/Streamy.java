import java.util.Arrays;
import java.util.List;

public class Streamy {
    public static void main(String[] args) {
        List<Integer> teploty = Arrays.asList(12, -3, 25, 8, -7);
        int soucet = teploty.stream()
                .filter(t -> t > 0)             // nech jen kladné
                .mapToInt(t -> t)               // převeď na int
                .sum();
        System.out.println(soucet + " z " + teploty.size() + " hodnot");
    }
}
