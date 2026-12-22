import java.util.Arrays;

public class Matice {
    static int[] soucetRadku(int[][] m) {
        int[] vysledek = new int[m.length];             // jedno číslo na řádek
        for (int r = 0; r < m.length; r++) {
            for (int s = 0; s < m[r].length; s++) {
                vysledek[r] += m[r][s];
            }
        }
        return vysledek;
    }

    static int[] soucetSloupcu(int[][] m) {
        int[] vysledek = new int[m[0].length];          // jedno číslo na sloupec
        for (int r = 0; r < m.length; r++) {
            for (int s = 0; s < m[r].length; s++) {
                vysledek[s] += m[r][s];
            }
        }
        return vysledek;
    }

    static int[][] transpozice(int[][] m) {
        int[][] t = new int[m[0].length][m.length];     // rozměry se prohodí
        for (int r = 0; r < m.length; r++) {
            for (int s = 0; s < m[r].length; s++) {
                t[s][r] = m[r][s];
            }
        }
        return t;
    }

    public static void main(String[] args) {
        int[][] m = { { 1, 2, 3 }, { 4, 5, 6 } };
        System.out.println(Arrays.toString(soucetRadku(m)));
        System.out.println(Arrays.toString(soucetSloupcu(m)));
        System.out.println(Arrays.deepToString(transpozice(m)));
    }
}
