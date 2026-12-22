import java.util.Arrays;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class PokusMichani {
    static void naivne(int[] pole, Random rnd) {
        for (int i = 0; i < pole.length; i++) {
            int j = rnd.nextInt(pole.length);   // chyba: losuje se z celého pole
            int pom = pole[i];
            pole[i] = pole[j];
            pole[j] = pom;
        }
    }

    public static void main(String[] args) {
        Random rnd = new Random(24);
        Map<String, int[]> pocty = new TreeMap<>();     // pořadí -> { naivní, správné }
        for (int k = 0; k < 600_000; k++) {
            int[] a = { 1, 2, 3 }, b = { 1, 2, 3 };
            naivne(a, rnd);
            Michani.zamichej(b, rnd);
            pocty.computeIfAbsent(Arrays.toString(a), x -> new int[2])[0]++;
            pocty.computeIfAbsent(Arrays.toString(b), x -> new int[2])[1]++;
        }
        System.out.println("pořadí       naivní   správné");
        pocty.forEach((p, n) -> System.out.printf("%s %9d %9d%n", p, n[0], n[1]));
    }
}
