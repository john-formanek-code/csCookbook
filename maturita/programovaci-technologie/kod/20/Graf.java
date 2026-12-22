import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Graf {
    static final String[] JMENA = { "A", "B", "C", "D", "E", "F" };
    static final int[][] HRANY = { {0, 1}, {0, 2}, {1, 3}, {2, 4}, {3, 4}, {4, 5} };

    static int[][] matice(int n, int[][] hrany) {
        int[][] m = new int[n][n];              // samé nuly, zatím žádná hrana
        for (int[] h : hrany) {
            m[h[0]][h[1]] = 1;
            m[h[1]][h[0]] = 1;                  // neorientovaný: i zpátky
        }
        return m;
    }

    static List<List<Integer>> sousede(int n, int[][] hrany) {
        List<List<Integer>> s = new ArrayList<>();
        for (int i = 0; i < n; i++) s.add(new ArrayList<>());
        for (int[] h : hrany) {
            s.get(h[0]).add(h[1]);
            s.get(h[1]).add(h[0]);              // neorientovaný: i zpátky
        }
        return s;
    }

    public static void main(String[] args) {
        int[][] m = matice(JMENA.length, HRANY);
        List<List<Integer>> s = sousede(JMENA.length, HRANY);
        for (int u = 0; u < m.length; u++) {
            System.out.print(JMENA[u] + "  " + Arrays.toString(m[u]) + "  ");
            for (int v : s.get(u)) System.out.print(JMENA[v] + " ");
            System.out.println(" stupeň " + s.get(u).size());
        }
    }
}
