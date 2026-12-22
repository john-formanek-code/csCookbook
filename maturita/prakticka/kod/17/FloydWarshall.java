import java.util.Arrays;

public class FloydWarshall {
    static void spocitej(int[][] d) {           // d[i][j] = délka hrany, nekonečno = není
        for (int k = 0; k < d.length; k++) {                // přes který uzel to zkouším
            for (int i = 0; i < d.length; i++) {            // odkud
                for (int j = 0; j < d.length; j++) {        // kam
                    d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
                }
            }
        }
    }

    public static void main(String[] args) {
        int N = 1_000_000;                      // „nekonečno“, které při sčítání nepřeteče
        int[][] d = { {0, 5, N, 10}, {5, 0, 3, N}, {N, 3, 0, 1}, {10, N, 1, 0} };
        spocitej(d);
        for (int[] radek : d) {
            System.out.println(Arrays.toString(radek));
        }
    }
}
