public class Cyklus {
    enum Stav { FRESH, OPEN, CLOSED }

    static int[][] matice;
    static Stav[] stav;

    static boolean maCyklus(int u) {            // orientovaný graf
        stav[u] = Stav.OPEN;
        for (int v = 0; v < matice.length; v++) {
            if (matice[u][v] == 0) {
                continue;
            }
            if (stav[v] == Stav.OPEN) {
                return true;                    // šipka zpátky na rozpracovanou cestu
            }
            if (stav[v] == Stav.FRESH && maCyklus(v)) {
                return true;
            }
        }
        stav[u] = Stav.CLOSED;
        return false;
    }

    static boolean over(int[][] graf) {
        matice = graf;
        stav = new Stav[graf.length];
        java.util.Arrays.fill(stav, Stav.FRESH);
        for (int u = 0; u < graf.length; u++) {
            if (stav[u] == Stav.FRESH && maCyklus(u)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] bezCyklu = { {0, 1, 1}, {0, 0, 1}, {0, 0, 0} };     // 0->1, 0->2, 1->2
        int[][] sCyklem = { {0, 1, 0}, {0, 0, 1}, {1, 0, 0} };      // 0->1->2->0
        System.out.println(over(bezCyklu) + " " + over(sCyklem));
    }
}
