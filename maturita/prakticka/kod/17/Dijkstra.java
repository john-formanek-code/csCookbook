import java.util.Arrays;

public class Dijkstra {
    static final int NEKONECNO = Integer.MAX_VALUE;
    static int[] vzdalenost;
    static int[] predchudce;

    static void dijkstra(int[][] vahy, int start) {
        int n = vahy.length;
        vzdalenost = new int[n];
        predchudce = new int[n];
        boolean[] hotovo = new boolean[n];
        Arrays.fill(vzdalenost, NEKONECNO);
        Arrays.fill(predchudce, -1);
        vzdalenost[start] = 0;
        for (int krok = 0; krok < n; krok++) {
            int u = -1;                                     // nejbližší nehotový uzel
            for (int i = 0; i < n; i++) {
                if (!hotovo[i] && (u == -1 || vzdalenost[i] < vzdalenost[u])) {
                    u = i;
                }
            }
            if (vzdalenost[u] == NEKONECNO) {
                break;                                      // zbytek je nedosažitelný
            }
            hotovo[u] = true;
            for (int v = 0; v < n; v++) {
                if (vahy[u][v] != 0 && vzdalenost[u] + vahy[u][v] < vzdalenost[v]) {
                    vzdalenost[v] = vzdalenost[u] + vahy[u][v];
                    predchudce[v] = u;
                }
            }
        }
    }

    public static void main(String[] args) {
        dijkstra(Graf.VAHY, 0);
        for (int v = 0; v < vzdalenost.length; v++) {
            String cesta = "";
            for (int u = v; u != -1; u = predchudce[u]) {
                cesta = Graf.pismeno(u) + cesta;
            }
            System.out.println(Graf.pismeno(v) + " " + vzdalenost[v] + " " + cesta);
        }
    }
}
