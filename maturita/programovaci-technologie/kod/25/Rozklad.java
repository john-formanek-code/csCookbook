import java.util.ArrayList;
import java.util.List;

public class Rozklad {
    static List<Integer> rozloz(int n) {
        List<Integer> cinitele = new ArrayList<>();
        for (int i = 2; i <= n / i; i++) {
            while (n % i == 0) {                // stejný činitel i vícekrát
                cinitele.add(i);
                n = n / i;
            }
        }
        if (n > 1) cinitele.add(n);             // zbylo prvočíslo
        return cinitele;
    }

    public static void main(String[] args) {
        for (int n : new int[] { 360, 84, 97, 8, 1001 }) {
            System.out.println(n + " = " + rozloz(n));
        }
    }
}
