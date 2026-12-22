import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class Bfs {
    static int[] vzdalenost;    // počet hran od startu, -1 = nenavštívený
    static int[] predchudce;    // odkud jsme do uzlu přišli, -1 = nikdo

    static void bfs(List<List<Integer>> sousedi, int start) {
        vzdalenost = new int[sousedi.size()];
        predchudce = new int[sousedi.size()];
        Arrays.fill(vzdalenost, -1);
        Arrays.fill(predchudce, -1);
        Queue<Integer> fronta = new ArrayDeque<>();
        vzdalenost[start] = 0;
        fronta.add(start);
        while (!fronta.isEmpty()) {
            int u = fronta.remove();                    // ze začátku fronty
            System.out.print(Graf.pismeno(u) + " ");
            for (int v : sousedi.get(u)) {
                if (vzdalenost[v] == -1) {
                    vzdalenost[v] = vzdalenost[u] + 1;  // označ hned při vložení
                    predchudce[v] = u;
                    fronta.add(v);                      // na konec fronty
                }
            }
        }
    }

    static String cesta(int cil) {
        if (vzdalenost[cil] == -1) {
            return "cesta neexistuje";
        }
        String s = "";
        for (int u = cil; u != -1; u = predchudce[u]) {
            s = Graf.pismeno(u) + s;                    // jdeme od konce, píšeme dopředu
        }
        return s;
    }

    public static void main(String[] args) {
        bfs(Graf.naSeznam(Graf.VAHY), 0);
        System.out.println();
        System.out.println("vzdálenosti " + Arrays.toString(vzdalenost));
        System.out.println("cesta do G: " + cesta(6));
    }
}
