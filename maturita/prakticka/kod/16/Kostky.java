import java.util.Random;

public class Kostky {
    static int[] hazej(Random rnd, int hodu) {
        int[] cetnost = new int[19];            // součty 3 až 18, index = součet
        for (int i = 0; i < hodu; i++) {
            int soucet = 0;
            for (int k = 0; k < 3; k++) soucet += rnd.nextInt(6) + 1;
            cetnost[soucet]++;
        }
        return cetnost;
    }

    static int maximum(int[] pole) {
        int max = 0;
        for (int x : pole) max = Math.max(max, x);
        return max;
    }

    public static void main(String[] args) {
        int[] cetnost = hazej(new Random(5), 1000);
        int max = maximum(cetnost);
        for (int s = 3; s <= 18; s++) {
            System.out.printf("%2d %4d%s%n", s, cetnost[s], cetnost[s] == max ? "  nejčastější" : "");
        }
    }
}
