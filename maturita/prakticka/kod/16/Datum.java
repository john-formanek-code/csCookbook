import java.util.Random;

public class Datum {
    static final int[] DNU = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

    static String nahodne(Random rnd, int rok) {
        int mesic = rnd.nextInt(12) + 1;
        int den = rnd.nextInt(DNU[mesic - 1]) + 1;
        return den + "." + mesic + "." + rok;
    }

    public static void main(String[] args) {
        Random rnd = new Random(7);
        for (int i = 0; i < 4; i++) System.out.println(nahodne(rnd, 2025));
    }
}
