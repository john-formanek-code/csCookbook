import java.util.Arrays;
import java.util.Random;

public class Kontrola {
    static boolean serazeno(int[] vysledek, int[] original) {
        int[] vzor = original.clone();
        Arrays.sort(vzor);
        return Arrays.equals(vysledek, vzor);       // pořadí i stejné prvky
    }

    public static void main(String[] args) {
        int[][] testy = { {}, { 5 }, { 1, 2, 3 }, { 3, 2, 1 }, { 4, 4, 1, 4 }, { -3, 0, -7, 2 } };
        for (int[] test : testy) {
            int[] kopie = test.clone();             // originál zůstane na porovnání
            Razeni.insertSort(kopie);
            System.out.println(Arrays.toString(test) + " -> " + serazeno(kopie, test));
        }
        int[] velke = new Random(1).ints(1000, -5000, 5001).toArray();
        int[] kopie = velke.clone();
        Razeni.insertSort(kopie);
        System.out.println("1000 náhodných -> " + serazeno(kopie, velke));
    }
}
