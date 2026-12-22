import java.util.Arrays;
import java.util.PriorityQueue;

public class DijkstraHalda {
    static int[] dijkstra(int[][] vahy, int start) {
        int[] vzdalenost = new int[vahy.length];
        Arrays.fill(vzdalenost, Integer.MAX_VALUE);
        vzdalenost[start] = 0;
        // prvek = {uzel, vzdálenost v okamžiku vložení}, řadí se podle vzdálenosti
        PriorityQueue<int[]> halda = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        halda.add(new int[] { start, 0 });
        while (!halda.isEmpty()) {
            int[] p = halda.remove();               // vždy ten s nejmenší vzdáleností
            int u = p[0];
            if (p[1] > vzdalenost[u]) {
                continue;                           // zastaralý záznam
            }
            for (int v = 0; v < vahy.length; v++) {
                if (vahy[u][v] != 0 && vzdalenost[u] + vahy[u][v] < vzdalenost[v]) {
                    vzdalenost[v] = vzdalenost[u] + vahy[u][v];
                    halda.add(new int[] { v, vzdalenost[v] });
                }
            }
        }
        return vzdalenost;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(dijkstra(Graf.VAHY, 0)));
    }
}
