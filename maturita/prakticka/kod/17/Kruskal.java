import java.util.Arrays;

public class Kruskal {
    static int kruskal(int n, int[][] hrany) {              // hrana = {uzel, uzel, váha}
        Arrays.sort(hrany, (a, b) -> a[2] - b[2]);          // od nejlehčí
        int[] skupina = new int[n];
        for (int i = 0; i < n; i++) {
            skupina[i] = i;                                 // každý uzel sám za sebe
        }
        int soucet = 0;
        int pocet = 0;
        for (int[] h : hrany) {
            int s1 = skupina[h[0]];
            int s2 = skupina[h[1]];
            if (s1 == s2) {
                continue;                                   // uzavřela by kružnici
            }
            for (int i = 0; i < n; i++) {
                if (skupina[i] == s2) {
                    skupina[i] = s1;                        // spojení dvou skupin
                }
            }
            System.out.println(Graf.pismeno(h[0]) + "" + Graf.pismeno(h[1]) + " " + h[2]);
            soucet += h[2];
            pocet++;
        }
        return pocet == n - 1 ? soucet : -1;                // -1 = graf není souvislý
    }

    public static void main(String[] args) {
        int[][] hrany = { {0, 1, 10}, {0, 2, 9}, {1, 2, 7}, {1, 3, 11}, {1, 4, 6},
                          {2, 5, 3}, {3, 4, 1}, {3, 5, 2}, {3, 6, 4}, {5, 6, 8} };
        System.out.println("váha kostry " + kruskal(7, hrany));
    }
}
