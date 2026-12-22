import java.util.*;

// Kontrolní výpočty k tabulkám a příkladům otázky 20 (v textu se nevypisuje).
public class Overeni {
    static String[] J;
    static List<List<Integer>> S;

    static void graf(String uzly, String hrany, boolean orient) {
        J = uzly.split(" "); S = new ArrayList<>();
        for (String x : J) S.add(new ArrayList<>());
        for (String h : hrany.split(" ")) {
            int a = uzly.replace(" ", "").indexOf(h.charAt(0)), b = uzly.replace(" ", "").indexOf(h.charAt(1));
            S.get(a).add(b); if (!orient) S.get(b).add(a);
        }
        for (List<Integer> l : S) Collections.sort(l);
    }
    static String t(Collection<Integer> c) { StringBuilder b = new StringBuilder(); for (int x : c) b.append(J[x]).append(' '); return "[" + b.toString().trim() + "]"; }

    static void bfs(int st) {
        int[] d = new int[J.length], p = new int[J.length]; Arrays.fill(d, -1); Arrays.fill(p, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>(); q.add(st); d[st] = 0;
        System.out.println("BFS z " + J[st]);
        while (!q.isEmpty()) {
            int u = q.remove(); List<Integer> nove = new ArrayList<>();
            for (int v : S.get(u)) if (d[v] < 0) { d[v] = d[u] + 1; p[v] = u; q.add(v); nove.add(v); }
            System.out.println("  odeber " + J[u] + " sousedé " + t(S.get(u)) + " noví " + t(nove) + " fronta " + t(q));
        }
        for (int i = 0; i < J.length; i++) System.out.print("  " + J[i] + ":" + d[i] + (p[i] < 0 ? "" : "<" + J[p[i]]));
        System.out.println();
    }
    static boolean[] n; static Deque<Integer> z = new ArrayDeque<>();
    static void dfs(int u) {
        n[u] = true; z.addLast(u);
        System.out.println("  vstup " + J[u] + " zásobník " + t(z));
        for (int v : S.get(u)) if (!n[v]) dfs(v); else System.out.println("    " + J[u] + ": soused " + J[v] + " už navštívený");
        z.removeLast(); System.out.println("  návrat z " + J[u] + " zásobník " + t(z));
    }
    static void vlastni(int st) {
        boolean[] h = new boolean[J.length]; Deque<Integer> s = new ArrayDeque<>(); s.addLast(st);
        System.out.println("DFS vlastním zásobníkem");
        while (!s.isEmpty()) {
            int u = s.removeLast(); if (h[u]) { System.out.println("  odeber " + J[u] + " už projitý, " + t(s)); continue; }
            h[u] = true; List<Integer> r = new ArrayList<>(S.get(u)); Collections.reverse(r);
            for (int v : r) if (!h[v]) s.addLast(v);
            System.out.println("  odeber " + J[u] + " zásobník " + t(s));
        }
    }
    static void zamena(int st) {      // BFS, kde se jen vymění fronta za zásobník (značí se při vložení)
        boolean[] h = new boolean[J.length]; Deque<Integer> s = new ArrayDeque<>(); s.addLast(st); h[st] = true;
        System.out.print("prostá záměna: ");
        while (!s.isEmpty()) { int u = s.removeLast(); System.out.print(J[u] + " "); for (int v : S.get(u)) if (!h[v]) { h[v] = true; s.addLast(v); } }
        System.out.println();
    }
    static int komponenty() { n = new boolean[J.length]; int k = 0; for (int i = 0; i < J.length; i++) if (!n[i]) { k++; tiche(i); } return k; }
    static void tiche(int u) { n[u] = true; for (int v : S.get(u)) if (!n[v]) tiche(v); }

    public static void main(String[] args) {
        graf("A B C D E F", "AB AC BD CE DE EF", false);
        int soucet = 0; for (List<Integer> l : S) soucet += l.size(); System.out.println("součet stupňů " + soucet);
        bfs(0); n = new boolean[6]; System.out.println("DFS z A"); dfs(0); vlastni(0); zamena(0);
        graf("A B C D E F", "AB AC BD CE DE", false); System.out.println("bez EF komponent " + komponenty());
        graf("A B C D E F", "AB BD CE DE EF", false); bfs(0);
        graf("A B C D E F", "AB BD CE DE EF", false); System.out.println("bez AC komponent " + komponenty());

        // úloha u tabule: neorientovaný graf P až V
        graf("P Q R S T U V", "PQ PR PS QT RT SU TV UV", false);
        bfs(0); n = new boolean[7]; System.out.println("DFS z P"); dfs(0);

        // orientovaný graf: co se dá z A dosáhnout
        graf("A B C D E", "AB BC CA DA DE", true); bfs(0); bfs(3);
        int[] vstup = new int[5]; for (List<Integer> l : S) for (int v : l) vstup[v]++;
        System.out.println("vstupní " + Arrays.toString(vstup));

        // bludiště: nejmenší počet kroků ze S do C
        String[] b = { "S..#.", ".#...", ".#.#.", "...#C" };
        int[][] d = new int[4][5]; for (int[] r : d) Arrays.fill(r, -1);
        ArrayDeque<int[]> q = new ArrayDeque<>(); q.add(new int[] { 0, 0 }); d[0][0] = 0;
        int[][] smer = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
        while (!q.isEmpty()) {
            int[] u = q.remove();
            for (int[] s : smer) { int r = u[0] + s[0], c = u[1] + s[1];
                if (r >= 0 && r < 4 && c >= 0 && c < 5 && b[r].charAt(c) != '#' && d[r][c] < 0) { d[r][c] = d[u[0]][u[1]] + 1; q.add(new int[] { r, c }); } }
        }
        for (int[] r : d) System.out.println(Arrays.toString(r));

        // paměť: matice a seznam pro 10 000 lidí po 200 přátelích
        System.out.println("matice " + 10_000L * 10_000 + ", seznam " + 10_000L * 200);
    }
}
