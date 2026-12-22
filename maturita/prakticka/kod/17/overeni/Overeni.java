import java.util.*;

// Kontrolní výpočty ke krokovacím tabulkám tématu 17 (v textu se nevypisuje).
public class Overeni {
    static final int[][] W = {
        { 0, 10, 9, 0, 0, 0, 0 }, { 10, 0, 7, 11, 6, 0, 0 }, { 9, 7, 0, 0, 0, 3, 0 }, { 0, 11, 0, 0, 1, 2, 4 },
        { 0, 6, 0, 1, 0, 0, 0 }, { 0, 0, 3, 2, 0, 0, 8 }, { 0, 0, 0, 4, 0, 8, 0 } };
    static final int INF = 1_000_000;
    static char p(int i) { return (char) ('A' + i); }
    static String s(Collection<Integer> c) { StringBuilder b = new StringBuilder(); for (int i : c) b.append(p(i)); return b.length() == 0 ? "-" : b.toString(); }
    static String d(int x) { return x >= INF ? "inf" : "" + x; }

    static int[] bfs(int[][] w, int st, boolean tisk) {
        int[] v = new int[w.length], pr = new int[w.length]; Arrays.fill(v, -1); v[st] = 0; pr[st] = -1;
        ArrayDeque<Integer> q = new ArrayDeque<>(List.of(st)); int k = 0;
        while (!q.isEmpty()) {
            int u = q.remove(); List<Integer> nove = new ArrayList<>();
            for (int x = 0; x < w.length; x++) if (w[u][x] != 0 && v[x] < 0) { v[x] = v[u] + 1; pr[x] = u; q.add(x); nove.add(x); }
            if (tisk) System.out.println(++k + " | " + p(u) + " | " + s(nove) + " | " + s(q));
        }
        if (tisk) System.out.println("vzdalenosti " + Arrays.toString(v) + " predchudci " + Arrays.toString(pr));
        return v;
    }
    static List<Integer> poradi = new ArrayList<>(); static Deque<Integer> cesta = new ArrayDeque<>();
    static void dfs(int[][] w, int u, boolean[] n, boolean tisk) {
        n[u] = true; poradi.add(u); cesta.addLast(u);
        if (tisk) System.out.println("vstup " + p(u) + " | zasobnik " + s(cesta));
        for (int v = 0; v < w.length; v++) if (w[u][v] != 0 && !n[v]) dfs(w, v, n, tisk);
        cesta.removeLast(); if (tisk) System.out.println("navrat z " + p(u) + " | zasobnik " + s(cesta));
    }
    static List<Integer> dfsZas(int[][] w, int st) {
        List<Integer> o = new ArrayList<>(); boolean[] h = new boolean[w.length]; Deque<Integer> z = new ArrayDeque<>(); z.push(st);
        while (!z.isEmpty()) { int u = z.pop(); if (h[u]) continue; h[u] = true; o.add(u); for (int v = w.length - 1; v >= 0; v--) if (w[u][v] != 0 && !h[v]) z.push(v); }
        return o;
    }
    static List<Integer> kspZas(int[][] w, int st) {   // W1 s. 36: označuje už při vložení
        List<Integer> o = new ArrayList<>(); boolean[] h = new boolean[w.length]; Deque<Integer> z = new ArrayDeque<>(); z.push(st); h[st] = true;
        while (!z.isEmpty()) { int u = z.pop(); o.add(u); for (int v = 0; v < w.length; v++) if (w[u][v] != 0 && !h[v]) { h[v] = true; z.push(v); } }
        return o;
    }
    static List<Integer> bfsPor = new ArrayList<>(); static String tah = "";
    static void bfsPoradi(int[][] w, int st) { boolean[] n = new boolean[w.length]; ArrayDeque<Integer> q = new ArrayDeque<>(List.of(st)); n[st] = true; while (!q.isEmpty()) { int u = q.remove(); bfsPor.add(u); for (int v = 0; v < w.length; v++) if (w[u][v] != 0 && !n[v]) { n[v] = true; q.add(v); } } }
    static void euler(int[][] w, int u) { for (int v = 0; v < w.length; v++) if (w[u][v] != 0) { w[u][v] = w[v][u] = 0; euler(w, v); } tah = p(u) + tah; }
    static int[] dijkstra(int[][] w, int st, boolean tisk) {
        int n = w.length; int[] v = new int[n], pr = new int[n]; boolean[] h = new boolean[n]; Arrays.fill(v, INF); Arrays.fill(pr, -1); v[st] = 0;
        for (int k = 0; k < n; k++) {
            int u = -1; for (int i = 0; i < n; i++) if (!h[i] && (u < 0 || v[i] < v[u])) u = i;
            if (v[u] == INF) break; h[u] = true;
            for (int x = 0; x < n; x++) if (w[u][x] != 0 && v[u] + w[u][x] < v[x]) { v[x] = v[u] + w[u][x]; pr[x] = u; }
            if (tisk) { StringBuilder b = new StringBuilder(p(u) + " (" + v[u] + ")"); for (int x = 0; x < n; x++) b.append(" | ").append(h[x] && x != u ? "." : d(v[x]) + (pr[x] >= 0 ? p(pr[x]) : "")); System.out.println(b); }
        }
        return v;
    }
    static int kruskal(int[][] w, boolean tisk) {
        int n = w.length; List<int[]> e = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (w[i][j] != 0) e.add(new int[] { i, j, w[i][j] });
        e.sort((a, b) -> a[2] - b[2]); int[] g = new int[n]; for (int i = 0; i < n; i++) g[i] = i; int sum = 0, c = 0;
        for (int[] h : e) {
            boolean ok = g[h[0]] != g[h[1]];
            if (ok) { int x = g[h[1]], y = g[h[0]]; for (int i = 0; i < n; i++) if (g[i] == x) g[i] = y; sum += h[2]; c++; }
            if (tisk) { TreeMap<Integer, String> m = new TreeMap<>(); for (int i = 0; i < n; i++) m.merge(g[i], "" + p(i), String::concat); System.out.println(p(h[0]) + "" + p(h[1]) + " " + h[2] + " | " + (ok ? "ano" : "ne") + " | " + new TreeSet<>(m.values()) + " | " + sum); }
        }
        return c == n - 1 ? sum : -1;
    }
    static int jarnik(int[][] w, int st, boolean tisk) {
        int n = w.length; boolean[] k = new boolean[n]; k[st] = true; int sum = 0;
        for (int i = 1; i < n; i++) {
            TreeMap<Integer, String> kand = new TreeMap<>(); int a = -1, b = -1;
            for (int u = 0; u < n; u++) for (int v = 0; v < n; v++) if (k[u] && !k[v] && w[u][v] != 0) { kand.merge(w[u][v], p(u) + "" + p(v), (x, y) -> x + "," + y); if (a < 0 || w[u][v] < w[a][b]) { a = u; b = v; } }
            if (a < 0) return -1; k[b] = true; sum += w[a][b]; if (tisk) System.out.println(i + " | " + kand + " | " + p(a) + p(b) + " | " + sum);
        }
        return sum;
    }
    static int[][] floyd(int[][] w) {
        int n = w.length; int[][] m = new int[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = i == j ? 0 : w[i][j] == 0 ? INF : w[i][j];
        for (int k = 0; k < n; k++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = Math.min(m[i][j], m[i][k] + m[k][j]);
        return m;
    }
    static int nejKostra(int[][] w) {                   // hrubou silou přes všechny podmnožiny hran
        int n = w.length; List<int[]> e = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (w[i][j] != 0) e.add(new int[] { i, j, w[i][j] });
        int best = Integer.MAX_VALUE;
        for (int m = 0; m < 1 << e.size(); m++) {
            if (Integer.bitCount(m) != n - 1) continue; int[] g = new int[n]; for (int i = 0; i < n; i++) g[i] = i; int sum = 0, c = 0;
            for (int i = 0; i < e.size(); i++) if ((m >> i & 1) == 1) { int[] h = e.get(i); int x = g[h[0]], y = g[h[1]]; if (x == y) break; for (int j = 0; j < n; j++) if (g[j] == x) g[j] = y; sum += h[2]; c++; }
            if (c == n - 1) best = Math.min(best, sum);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
    static int testy, uzlyBt; static int[] sl; static List<String> prvni = new ArrayList<>();
    static int damy(int n, int r) {
        if (r == n) { if (prvni != null) { System.out.println("4 damy: " + String.join(" ", prvni) + " | testu do prvniho reseni " + testy); prvni = null; } return 1; }
        int c = 0;
        for (int s = 0; s < n; s++) { sl[r] = s; testy++; boolean ok = true; for (int i = 0; i < r; i++) if (sl[i] == s || Math.abs(sl[i] - s) == r - i) ok = false; if (prvni != null) prvni.add((r + 1) + "/" + (s + 1) + (ok ? "+" : "-")); if (ok) c += damy(n, r + 1); }
        return c;
    }
    static int[][] jezdec(int n, int r0, int s0) {
        int[] dr = { -2, -1, 1, 2, 2, 1, -1, -2 }, ds = { 1, 2, 2, 1, -1, -2, -2, -1 }; int[][] k = new int[n][n]; for (int[] x : k) Arrays.fill(x, -1); k[r0][s0] = 0; ArrayDeque<int[]> q = new ArrayDeque<>(); q.add(new int[] { r0, s0 });
        while (!q.isEmpty()) { int[] a = q.remove(); for (int i = 0; i < 8; i++) { int r = a[0] + dr[i], s = a[1] + ds[i]; if (r >= 0 && r < n && s >= 0 && s < n && k[r][s] < 0) { k[r][s] = k[a[0]][a[1]] + 1; q.add(new int[] { r, s }); } } }
        return k;
    }
    static int[] kspDijkstra(int[][] vahy, int odkud) { // doslovný přepis W1 s. 47, -1 = nekonečno i chybějící hrana
        int n = vahy.length - 1; int[] del = new int[n + 1]; boolean[] def = new boolean[n + 1]; Arrays.fill(del, -1); del[odkud] = 0; int w;
        do { w = 0; for (int i = 1; i <= n; i++) if (!def[i] && (w == 0 || del[i] < del[w])) w = i;
            if (w != 0) { def[w] = true; for (int i = 1; i <= n; i++) if (vahy[w][i] != -1 && del[w] + vahy[w][i] < del[i]) del[i] = del[w] + vahy[w][i]; }
        } while (w != 0);
        return Arrays.copyOfRange(del, 1, n + 1);
    }

    public static void main(String[] args) {
        System.out.println("BFS"); bfs(W, 0, true);
        System.out.println("DFS"); dfs(W, 0, new boolean[7], true); System.out.println("poradi " + s(poradi) + ", zasobnik " + s(dfsZas(W, 0)) + ", oznaceni pri vlozeni " + s(kspZas(W, 0)));
        System.out.println("DIJKSTRA"); dijkstra(W, 0, true);
        System.out.println("KRUSKAL"); kruskal(W, true); System.out.println("JARNIK"); jarnik(W, 0, true); System.out.println("hrubou silou " + nejKostra(W));
        int[] st = new int[7]; int sou = 0; for (int i = 0; i < 7; i++) for (int j = 0; j < 7; j++) if (W[i][j] != 0) { st[i]++; sou++; } System.out.println("stupne " + Arrays.toString(st) + " soucet " + sou);
        System.out.println("cesty A-G podle vahy: ACFDG " + (9 + 3 + 2 + 4) + ", ABDG " + (10 + 11 + 4) + ", ACFG " + (9 + 3 + 8));
        sl = new int[4]; System.out.println("reseni 4 dam " + damy(4, 0) + ", vsech testu " + testy); testy = 0; prvni = null; sl = new int[8]; System.out.println("reseni 8 dam " + damy(8, 0) + ", testu " + testy + ", bez orezavani 8^8 = " + (long) Math.pow(8, 8));
        System.out.println("jezdec a1-h8: " + jezdec(8, 7, 0)[0][7]); for (int[] r : jezdec(5, 4, 0)) System.out.println(Arrays.toString(r));
        int[][] k = new int[8][8]; for (int[] r : k) Arrays.fill(r, -1); for (int i = 0; i < 7; i++) for (int j = 0; j < 7; j++) if (W[i][j] != 0) k[i + 1][j + 1] = W[i][j];
        System.out.println("W1 s. 47 doslova: " + Arrays.toString(kspDijkstra(k, 1)) + ", spravne " + Arrays.toString(dijkstra(W, 0, false)));
        int a = Integer.MAX_VALUE; System.out.println("preteceni " + (a + 9));
        int f = 1; for (int i = 2; i <= 10; i++) f *= i; System.out.println("10! = " + f + ", 9! = " + f / 10 + ", 9!/2 = " + f / 20);
        // záporná hrana: S=0, A=1, B=2, C=3
        int[][] z = { { 0, 2, 3, 0 }, { 0, 0, 0, 4 }, { 0, -2, 0, 0 }, { 0, 0, 0, 0 } }; System.out.println("zaporna hrana Dijkstra " + Arrays.toString(dijkstra(z, 0, false)));
        int[][] hr = { { 1, 3, 4 }, { 2, 1, -2 }, { 0, 1, 2 }, { 0, 2, 3 } }; int[] v = { 0, INF, INF, INF };
        for (int kolo = 1; kolo <= 4; kolo++) { boolean zm = false; for (int[] h : hr) if (v[h[0]] != INF && v[h[0]] + h[2] < v[h[1]]) { v[h[1]] = v[h[0]] + h[2]; zm = true; } System.out.println("Bellman-Ford kolo " + kolo + ": " + d(v[0]) + " " + d(v[1]) + " " + d(v[2]) + " " + d(v[3]) + " zmena " + zm); }
        int[][] m = { { 0, 5, 0, 10 }, { 5, 0, 3, 0 }, { 0, 3, 0, 1 }, { 10, 0, 1, 0 } }; System.out.println("Floyd " + Arrays.deepToString(floyd(m)));
        for (int i = 0; i < 7; i++) { poradi.clear(); dfs(W, i, new boolean[7], false); bfsPor.clear(); bfsPoradi(W, i); System.out.println("start " + p(i) + ": BFS " + s(bfsPor) + ", DFS " + s(poradi)); }
        int[][] q = new int[5][5]; for (int[] h : new int[][] { { 0, 1 }, { 0, 2 }, { 2, 3 }, { 2, 4 }, { 4, 1 } }) q[h[0]][h[1]] = q[h[1]][h[0]] = 1; System.out.println("oznaceni pri vlozeni neni DFS: " + kspZas(q, 0) + " proti " + dfsZas(q, 0));
        int[][] e = new int[7][]; for (int i = 0; i < 7; i++) e[i] = W[i].clone(); euler(e, 2); System.out.println("eulerovsky tah z C: " + tah + ", hran " + (tah.length() - 1));
        StringBuilder bs = new StringBuilder(); for (int i = 0; i < 7; i++) { int m1 = -1; for (int j = 0; j < 7; j++) if (W[i][j] != 0 && (m1 < 0 || W[i][j] < W[i][m1])) m1 = j; bs.append(p(i)).append("->").append(p(m1)).append(W[i][m1]).append(' '); } System.out.println("Boruvka 1. kolo: " + bs);
        ArrayDeque<Integer> ad = new ArrayDeque<>(); ad.add(1); ad.add(2); ad.add(3); int prv = ad.pop(); ad.clear(); ad.push(1); ad.push(2); ad.push(3); System.out.println("add+pop vrati " + prv + ", push+pop vrati " + ad.pop());
        try { int[] pole = new int[7]; pole[7] = 1; } catch (ArrayIndexOutOfBoundsException ex) { System.out.println(ex.getMessage()); }
        System.out.println("uplny graf 7 uzlu: " + 7 * 6 / 2 + " hran, matice 1000 uzlu: " + 1000 * 1000 + " policek");
        // náhodné grafy: všechny postupy musí dát stejný výsledek
        Random rnd = new Random(17); int ok = 0;
        for (int t = 0; t < 3000; t++) {
            int n = 2 + rnd.nextInt(5); int[][] g = new int[n][n], j = new int[n][n]; for (int i = 0; i < n; i++) for (int x = i + 1; x < n; x++) if (rnd.nextInt(100) < 55) { g[i][x] = g[x][i] = 1 + rnd.nextInt(9); j[i][x] = j[x][i] = 1; }
            boolean dobre = Arrays.equals(dijkstra(g, 0, false), floyd(g)[0]); int[] b = bfs(j, 0, false), dj = dijkstra(j, 0, false); for (int i = 0; i < n; i++) dobre &= b[i] == (dj[i] == INF ? -1 : dj[i]);
            int kr = kruskal(g, false); dobre &= kr == jarnik(g, 0, false) && kr == nejKostra(g); poradi.clear(); dfs(g, 0, new boolean[n], false); dobre &= poradi.equals(dfsZas(g, 0)); if (dobre) ok++;
        }
        System.out.println("nahodne grafy v poradku " + ok + " z 3000");
    }
}
