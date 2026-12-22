import java.util.ArrayDeque;
import java.util.Queue;

public class Topologicke {
    static String usporadej(String uzly, int[][] hrany) {   // hrana {u, v} znamená u před v
        int[] vstupni = new int[uzly.length()];
        for (int[] h : hrany) {
            vstupni[h[1]]++;
        }
        Queue<Integer> fronta = new ArrayDeque<>();
        for (int u = 0; u < vstupni.length; u++) {
            if (vstupni[u] == 0) {
                fronta.add(u);                              // nic nemusí být před ním
            }
        }
        String poradi = "";
        while (!fronta.isEmpty()) {
            int u = fronta.remove();
            poradi += uzly.charAt(u);
            for (int[] h : hrany) {
                if (h[0] == u && --vstupni[h[1]] == 0) {    // smazání hrany u -> v
                    fronta.add(h[1]);
                }
            }
        }
        return poradi.length() == uzly.length() ? poradi : "graf obsahuje cyklus";
    }

    public static void main(String[] args) {
        String uzly = "DFNPTZ";
        int[][] hrany = { {5, 2}, {2, 0}, {2, 1}, {0, 3}, {1, 3}, {3, 4} };
        System.out.println(usporadej(uzly, hrany));
        int[][] sCyklem = { {5, 2}, {2, 0}, {2, 1}, {0, 3}, {1, 3}, {3, 4}, {4, 2} };
        System.out.println(usporadej(uzly, sCyklem));
    }
}
