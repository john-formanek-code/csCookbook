import java.util.Arrays;

public class Tabulka {
    public static void main(String[] args) {
        int[][] m = { { 1, 2, 3 }, { 4, 5, 6 } };
        int[] radky = new int[m.length];                // 2 řádky
        int[] sloupce = new int[m[0].length];           // 3 sloupce

        for (int r = 0; r < m.length; r++) {
            for (int s = 0; s < m[r].length; s++) {
                radky[r] += m[r][s];
                sloupce[s] += m[r][s];
            }
        }
        System.out.println(Arrays.toString(radky) + " " + Arrays.toString(sloupce));

        int[][] t = new int[4][];                       // zatím jen 4 prázdné odkazy
        for (int r = 0; r < t.length; r++) {
            t[r] = new int[r + 1];                      // každý řádek jinak dlouhý
        }
        System.out.println(Arrays.deepToString(t));
    }
}
