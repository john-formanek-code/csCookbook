import java.util.Random;

public class Nahoda {
    static int rozsah(Random rnd, int a, int b) {
        return rnd.nextInt(b - a + 1) + a;
    }

    public static void main(String[] args) {
        Random prvni = new Random(2027);
        Random druhy = new Random(2027);
        for (int i = 0; i < 8; i++) System.out.print(rozsah(prvni, 1, 6) + " ");
        System.out.println();
        for (int i = 0; i < 8; i++) System.out.print(rozsah(druhy, 1, 6) + " ");
        System.out.println();

        Random rnd = new Random(1);
        double teplota = rozsah(rnd, 50, 450) / 10.0;      // 5,0 až 45,0
        double mraz = rozsah(rnd, -120, 350) / 10.0;       // -12,0 až 35,0
        System.out.println(teplota + " " + mraz);

        int min = 1000, max = -1000;
        for (int i = 0; i < 100_000; i++) {
            int x = rozsah(rnd, -500, 500);
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        System.out.println(min + " " + max);
    }
}
