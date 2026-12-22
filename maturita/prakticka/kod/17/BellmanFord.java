import java.util.Arrays;

public class BellmanFord {
    static final int NEKONECNO = 1_000_000;

    static int[] vzdalenosti(int n, int[][] hrany, int start) {
        int[] vzdalenost = new int[n];
        Arrays.fill(vzdalenost, NEKONECNO);
        vzdalenost[start] = 0;
        for (int kolo = 1; kolo < n; kolo++) {                      // n - 1 kol
            for (int[] h : hrany) {
                if (vzdalenost[h[0]] != NEKONECNO
                        && vzdalenost[h[0]] + h[2] < vzdalenost[h[1]]) {
                    vzdalenost[h[1]] = vzdalenost[h[0]] + h[2];
                }
            }
        }
        return vzdalenost;
    }

    public static void main(String[] args) {
        // S = 0, A = 1, B = 2, C = 3
        int[][] hrany = { {1, 3, 4}, {2, 1, -2}, {0, 1, 2}, {0, 2, 3} };
        System.out.println(Arrays.toString(vzdalenosti(4, hrany, 0)));
    }
}
