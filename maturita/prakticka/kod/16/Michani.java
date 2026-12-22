import java.util.Arrays;
import java.util.Random;

public class Michani {
    static void zamichej(int[] pole, Random rnd) {
        for (int i = pole.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);         // 0 až i, tedy i sám se sebou
            int pom = pole[i];
            pole[i] = pole[j];
            pole[j] = pom;
        }
    }

    static int[] sPolemVyskytu(int n, Random rnd) {
        int[] perm = new int[n];
        boolean[] pouzito = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            int cislo;
            do {
                cislo = rnd.nextInt(n) + 1;
            } while (pouzito[cislo]);           // už padlo, losuj znovu
            pouzito[cislo] = true;
            perm[i] = cislo;
        }
        return perm;
    }

    public static void main(String[] args) {
        int[] pole = { 1, 2, 3, 4, 5, 6 };
        zamichej(pole, new Random(3));
        System.out.println(Arrays.toString(pole));
        System.out.println(Arrays.toString(sPolemVyskytu(6, new Random(3))));
    }
}
