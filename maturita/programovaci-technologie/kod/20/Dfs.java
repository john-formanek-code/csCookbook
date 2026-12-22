import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Dfs {
    static boolean[] navstiveny = new boolean[6];

    static void projdi(List<List<Integer>> sousede, int u) {
        navstiveny[u] = true;                   // označ hned při příchodu
        System.out.print(Graf.JMENA[u] + " ");
        for (int v : sousede.get(u)) {
            if (!navstiveny[v]) {
                projdi(sousede, v);             // celá větev, pak další soused
            }
        }
    }

    static void zasobnikem(List<List<Integer>> sousede, int start) {
        boolean[] hotovy = new boolean[sousede.size()];
        Deque<Integer> zasobnik = new ArrayDeque<>();
        zasobnik.push(start);
        while (!zasobnik.isEmpty()) {
            int u = zasobnik.pop();             // naposledy objevený uzel
            if (hotovy[u]) continue;            // byl tu vícekrát, už je projitý
            hotovy[u] = true;
            System.out.print(Graf.JMENA[u] + " ");
            for (int i = sousede.get(u).size() - 1; i >= 0; i--) {
                int v = sousede.get(u).get(i);  // pozpátku, první soused bude nahoře
                if (!hotovy[v]) zasobnik.push(v);
            }
        }
    }

    public static void main(String[] args) {
        projdi(Graf.sousede(6, Graf.HRANY), 0);
        System.out.println();
        zasobnikem(Graf.sousede(6, Graf.HRANY), 0);
        System.out.println();
    }
}
