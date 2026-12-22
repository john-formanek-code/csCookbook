import java.util.*;

/** Kontrolní výpočty k tabulkám a číslům v kapitole 9. */
public class Overeni {
    static void p(String s) { System.out.println(s); }
    static void hledani(int[] d, int x) {
        int bez = 0, mez = 0, se = 0; boolean v = false; int i = 0;
        while (true) { if (v) break; mez++; if (!(i < d.length)) break; bez++; if (d[i] == x) v = true; i++; }
        int[] n = Arrays.copyOf(d, d.length + 1); n[d.length] = x; i = 0; v = false;
        while (!v) { se++; if (n[i] == x) v = true; i++; }
        p(x + ": naivní " + d.length + " | bez zarážky " + bez + " + " + mez + " testů meze | se zarážkou " + se + ", i na konci " + i);
    }
    static int kroky(int[] d, int x, boolean vypis) {
        int l = 0, r = d.length - 1, k = 0;
        while (l <= r) {
            int m = (l + r) / 2; k++;
            if (vypis) p(k + " & " + l + " & " + r + " & " + m + " & " + d[m]);
            if (d[m] == x) return k;
            if (d[m] > x) r = m - 1; else l = m + 1;
        }
        if (vypis) p("konec L = " + l + ", R = " + r);
        return k;
    }
    static int[] rada(int n) { int[] d = new int[n]; for (int i = 0; i < n; i++) d[i] = i; return d; }
    static long por;
    static void quick(int[] d, int l, int r) {
        if (r - l <= 0) return; int i = l, j = r, pv = d[(l + r) / 2];
        do { while (true) { por++; if (!(d[i] < pv)) break; i++; } while (true) { por++; if (!(d[j] > pv)) break; j--; }
            if (i <= j) { int x = d[i]; d[i] = d[j]; d[j] = x; i++; j--; } } while (i < j);
        quick(d, l, j); quick(d, i, r);
    }
    public static void main(String[] args) {
        int[] a = { 3, 7, 4, 10, 9, 6, 1, 8, 5, 2 };
        for (int x : new int[] { 3, 6, 11 }) hledani(a, x);
        int[] b = { 2, 5, 8, 12, 16, 23, 38, 56, 72, 91 };
        for (int x : new int[] { 23, 24 }) { p("-- " + x); kroky(b, x, true); }
        p("-- 11 v neseřazeném"); kroky(new int[] { 11, 2, 3, 4, 5, 6, 7, 8, 9, 10 }, 11, true);
        for (int n : new int[] { 10, 100, 1000, 10000, 1000000 }) {
            int[] d = rada(n); int max = 0; long s = 0;
            for (int x = 0; x < n; x++) { int k = kroky(d, x, false); s += k; max = Math.max(max, k); }
            max = Math.max(max, Math.max(kroky(d, -1, false), kroky(d, n, false)));
            p("n = " + n + ": nejvýš " + max + ", průměrně při nálezu " + Math.round(100.0 * s / n) / 100.0);
        }
        int[] v = rada(1000); Random g = new Random(1);
        for (int i = 999; i > 0; i--) { int j = g.nextInt(i + 1); int x = v[i]; v[i] = v[j]; v[j] = x; }
        por = 0; quick(v, 0, 999); long q = por; p("seřazení 1000 náhodných čísel Quick sortem: " + q + " porovnání");
        int[] d = rada(1000); int k = 1;
        while (k * 500.5 <= q + k * 10) k++;
        p("řadit se vyplatí od " + k + ". hledání: průchod " + k * 500.5 + ", řazení a bisekce " + (q + k * 10));
        for (int kk : new int[] { 1, 100 }) p(kk + " hledání: " + kk * 500.5 + " proti " + (q + kk * 10));
        // interpolační hledání v rovnoměrných datech 0, 10, 20, …
        int[] t = new int[1000]; for (int i = 0; i < 1000; i++) t[i] = 10 * i;
        int l = 0, r = 999, z = 9000; p("interpolace: první odhad " + (l + (z - t[l]) * (r - l) / (t[r] - t[l])));
        p("střed přeteče: " + (1500000000 + 2000000000) / 2 + ", správně " + (1500000000 + (2000000000 - 1500000000) / 2));
        long posuny = 0; for (int i = 0; i < 1000; i++) posuny += i; p("vkládání na začátek, 1000 čísel: " + posuny + " posunů");
    }
}
