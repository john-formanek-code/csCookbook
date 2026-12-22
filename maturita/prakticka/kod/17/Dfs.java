import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Dfs {
    static boolean[] navstiven;

    static void dfs(List<List<Integer>> sousedi, int u) {
        navstiven[u] = true;
        System.out.print(Graf.pismeno(u) + " ");
        for (int v : sousedi.get(u)) {
            if (!navstiven[v]) {
                dfs(sousedi, v);
            }
        }                       // došli sousedé: metoda skončí a vrátí se o uzel zpátky
    }

    static void dfsZasobnik(List<List<Integer>> sousedi, int start) {
        boolean[] hotovo = new boolean[sousedi.size()];
        Deque<Integer> zasobnik = new ArrayDeque<>();
        zasobnik.push(start);
        while (!zasobnik.isEmpty()) {
            int u = zasobnik.pop();
            if (hotovo[u]) {
                continue;       // uzel mohl být na zásobníku víckrát
            }
            hotovo[u] = true;   // označ až při vyjmutí
            System.out.print(Graf.pismeno(u) + " ");
            List<Integer> s = sousedi.get(u);
            for (int i = s.size() - 1; i >= 0; i--) {   // pozpátku
                if (!hotovo[s.get(i)]) {
                    zasobnik.push(s.get(i));
                }
            }
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> sousedi = Graf.naSeznam(Graf.VAHY);
        navstiven = new boolean[sousedi.size()];
        dfs(sousedi, 0);
        System.out.println();
        dfsZasobnik(sousedi, 0);
        System.out.println();
    }
}
