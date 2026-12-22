import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class Bfs {
    static int[] vzdalenost;                    // -1 = uzel ještě nikdo neobjevil
    static int[] predchudce;                    // odkud se do uzlu přišlo

    static void projdi(List<List<Integer>> sousede, int start) {
        vzdalenost = new int[sousede.size()];
        predchudce = new int[sousede.size()];
        Arrays.fill(vzdalenost, -1);
        Arrays.fill(predchudce, -1);
        Queue<Integer> fronta = new ArrayDeque<>();
        vzdalenost[start] = 0;
        fronta.add(start);
        while (!fronta.isEmpty()) {
            int u = fronta.remove();            // nejdéle čekající uzel
            System.out.print(Graf.JMENA[u] + " ");
            for (int v : sousede.get(u)) {
                if (vzdalenost[v] == -1) {      // nový: označ a zařaď
                    vzdalenost[v] = vzdalenost[u] + 1;
                    predchudce[v] = u;
                    fronta.add(v);
                }
            }
        }
    }

    static String cesta(int cil) {              // jde se pozpátku po předchůdcích
        String text = Graf.JMENA[cil];
        for (int u = predchudce[cil]; u != -1; u = predchudce[u]) {
            text = Graf.JMENA[u] + "-" + text;
        }
        return text;
    }

    public static void main(String[] args) {
        projdi(Graf.sousede(6, Graf.HRANY), 0);
        System.out.println("\nvzdálenost " + Arrays.toString(vzdalenost));
        System.out.println("cesta do F: " + cesta(5));
    }
}
