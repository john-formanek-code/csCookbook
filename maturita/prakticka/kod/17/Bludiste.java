import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class Bludiste {
    static final int[] DR = { -1, 0, 1, 0 };        // nahoru, doprava, dolů, doleva
    static final int[] DS = { 0, 1, 0, -1 };

    static int[][] vlna(String[] mapa, int startR, int startS) {
        int[][] kroky = new int[mapa.length][mapa[0].length()];
        for (int[] radek : kroky) {
            Arrays.fill(radek, -1);
        }
        Queue<int[]> fronta = new ArrayDeque<>();
        kroky[startR][startS] = 0;
        fronta.add(new int[] { startR, startS });
        while (!fronta.isEmpty()) {
            int[] p = fronta.remove();
            for (int i = 0; i < DR.length; i++) {
                int r = p[0] + DR[i];
                int s = p[1] + DS[i];
                if (r < 0 || r >= mapa.length || s < 0 || s >= mapa[0].length()) {
                    continue;                       // mimo mapu
                }
                if (mapa[r].charAt(s) == '#' || kroky[r][s] != -1) {
                    continue;                       // zeď, nebo už navštívené pole
                }
                kroky[r][s] = kroky[p[0]][p[1]] + 1;
                fronta.add(new int[] { r, s });
            }
        }
        return kroky;
    }

    public static void main(String[] args) {
        String[] mapa = {
            "S..#..",
            ".#.#.#",
            ".#....",
            ".####.",
            "......",
        };
        for (int[] radek : vlna(mapa, 0, 0)) {
            StringBuilder sb = new StringBuilder();
            for (int k : radek) {
                sb.append(k == -1 ? "  #" : String.format("%3d", k));
            }
            System.out.println(sb);
        }
    }
}
