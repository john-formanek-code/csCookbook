import java.util.Random;

public class Nahoda {
    static int rozsah(Random rnd, int a, int b) {
        return rnd.nextInt(b - a + 1) + a;      // b - a + 1 možností, posunutých o a
    }

    public static void main(String[] args) {
        Random prvni = new Random(2027);
        Random druhy = new Random(2027);
        for (int i = 0; i < 8; i++) System.out.print(rozsah(prvni, 1, 6) + " ");
        System.out.println();
        for (int i = 0; i < 8; i++) System.out.print(rozsah(druhy, 1, 6) + " ");
        System.out.println();
    }
}
