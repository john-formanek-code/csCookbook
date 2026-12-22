import java.util.*;

/** Ověření tabulek a počtů v kapitole 10. Hvězdička = hotová (seřazená) část. */
public class Krokovani {
    static long por, vym, pos; static int hl; static final Random G = new Random(7);
    static void p(String s) { System.out.println(s); }
    static void sw(int[] d, int a, int b) { int x = d[a]; d[a] = d[b]; d[b] = x; }
    static String s(int[] d, int od, int po) {
        StringBuilder b = new StringBuilder();
        for (int k = 0; k < d.length; k++) b.append(k > 0 ? " " : "").append(d[k]).append(k >= od && k <= po ? "*" : "");
        return b.toString();
    }
    static void bubble(int[] z, boolean stop, boolean v) {
        int[] d = z.clone(); por = vym = 0;
        for (int i = 0; i < d.length - 1; i++) {
            long a = por, b = vym;
            for (int j = 0; j < d.length - 1 - i; j++) { por++; if (d[j] > d[j + 1]) { sw(d, j, j + 1); vym++; if (v && i == 0) p("   j=" + j + " " + s(d, -1, -2)); } else if (v && i == 0) p("   j=" + j + " beze změny"); }
            if (v) p((i + 1) + ". " + s(d, d.length - 1 - i, d.length) + "  por " + (por - a) + " vym " + (vym - b));
            if (stop && vym == b) break;
        }
        if (v) p("celkem " + por + " / " + vym);
    }
    static void select(int[] z, boolean v) {
        int[] d = z.clone(); por = vym = 0;
        for (int i = 0; i < d.length - 1; i++) {
            long a = por; int m = i; for (int j = i + 1; j < d.length; j++) { por++; if (d[j] < d[m]) m = j; }
            int x = d[m]; sw(d, i, m); vym++;
            if (v) p((i + 1) + ". min " + x + " na indexu " + m + ": " + s(d, 0, i) + "  por " + (por - a));
        }
        if (v) p("celkem " + por + " / " + vym);
    }
    static void insert(int[] z, boolean v) {
        int[] d = z.clone(); por = pos = 0;
        for (int i = 1; i < d.length; i++) {
            long a = por, b = pos; int k = d[i], j = i - 1;
            while (j >= 0) { por++; if (!(d[j] > k)) break; d[j + 1] = d[j]; j--; pos++; }
            d[j + 1] = k;
            if (v) p(i + ". vkládám " + k + ": " + s(d, 0, i) + "  por " + (por - a) + " posunů " + (pos - b));
        }
        if (v) p("celkem " + por + " / " + pos);
    }
    // pivot: 0 = prostřední, 1 = první, 2 = medián ze tří, 3 = náhodný
    static void quick(int[] d, int l, int r, int h, int pv, boolean v) {
        if (r - l <= 0) return; hl = Math.max(hl, h);
        int m = (l + r) / 2, pi = d[m];
        if (pv == 1) pi = d[l];
        if (pv == 2) pi = Math.max(Math.min(d[l], d[m]), Math.min(Math.max(d[l], d[m]), d[r]));
        if (pv == 3) pi = d[l + G.nextInt(r - l + 1)];
        int i = l, j = r;
        do {
            while (true) { por++; if (!(d[i] < pi)) break; i++; }
            while (true) { por++; if (!(d[j] > pi)) break; j--; }
            if (i <= j) { int a = d[i], b = d[j]; sw(d, i, j); vym++; if (v) p("   i=" + i + " j=" + j + " výměna " + a + " a " + b + ": " + s(d, -1, -2)); i++; j--; }
        } while (i < j);
        if (v) p("úsek " + l + ".." + r + " pivot " + pi + " -> " + l + ".." + j + " a " + i + ".." + r + ": " + s(d, -1, -2));
        quick(d, l, j, h + 1, pv, v); quick(d, i, r, h + 1, pv, v);
    }
    static void lomuto(int[] d, int l, int r) {
        if (l >= r) return; sw(d, (l + r) / 2, r); vym++; int pi = d[r], k = l;
        for (int j = l; j < r; j++) { por++; if (d[j] < pi) { sw(d, k++, j); vym++; } }
        sw(d, k, r); vym++; lomuto(d, l, k - 1); lomuto(d, k + 1, r);
    }
    static String q(int[] z, int pv) { int[] d = z.clone(); por = vym = 0; hl = 0; quick(d, 0, d.length - 1, 1, pv, false); return por + " / " + vym + ", hloubka " + hl; }
    static void pocty(String n, int[] z) {
        StringBuilder b = new StringBuilder(n + ": bubble ");
        bubble(z, false, false); b.append(por + " / " + vym); bubble(z, true, false); b.append(", s kontrolou " + por + " / " + vym);
        select(z, false); b.append(", select " + por + " / " + vym); insert(z, false); b.append(", insert " + por + " / " + pos);
        b.append(", quick " + q(z, 0)); p(b.toString());
    }
    public static void main(String[] args) {
        int[] a = { 7, 2, 5, 9, 1 };
        p("-- bubble"); bubble(a, false, true); p("-- select"); select(a, true); p("-- insert"); insert(a, true);
        p("-- quick"); por = vym = 0; hl = 0; quick(a.clone(), 0, 4, 1, 0, true); p("celkem " + por + " / " + vym + ", hloubka " + hl);
        p("-- quick na poli ze snímků"); quick(new int[] { 3, 7, 4, 10, 6, 9, 1, 8, 5, 2 }, 0, 9, 1, 0, true);
        p("-- bubble s kontrolou 1 2 3 5 4"); bubble(new int[] { 1, 2, 3, 5, 4 }, true, true);
        p("-- bubble s kontrolou 2 3 4 5 1"); bubble(new int[] { 2, 3, 4, 5, 1 }, true, true);
        p("-- pět prvků"); pocty("seřazené", new int[] { 1, 2, 5, 7, 9 }); pocty("obrácené", new int[] { 9, 7, 5, 2, 1 });
        p("-- 1000 prvků"); int n = 1000; int[] se = new int[n], ob = new int[n], st = new int[n];
        for (int i = 0; i < n; i++) { se[i] = i; ob[i] = n - 1 - i; st[i] = 5; }
        int[] na = se.clone(); Random g = new Random(1); for (int i = n - 1; i > 0; i--) sw(na, i, g.nextInt(i + 1));
        pocty("seřazené", se); pocty("náhodné", na); pocty("obrácené", ob);
        String[] jm = { "prostřední", "první", "medián ze tří", "náhodný" };
        for (int k = 0; k < 4; k++) p("pivot " + jm[k] + ": seřazené " + q(se, k) + "; náhodné " + q(na, k));
        p("samé pětky: Hoare " + q(st, 0)); por = vym = 0; lomuto(st.clone(), 0, n - 1); p("samé pětky: Lomuto " + por + " / " + vym);
        por = vym = 0; int[] lo = na.clone(); lomuto(lo, 0, n - 1); p("náhodné: Lomuto " + por + " / " + vym);
        p("nejhorší pro prostřední pivot 2 6 5 1 8 4 3 7: " + q(new int[] { 2, 6, 5, 1, 8, 4, 3, 7 }, 0));
        p("seřazených osm: " + q(new int[] { 1, 2, 3, 4, 5, 6, 7, 8 }, 0));
        p("n log2 n pro 1000: " + Math.round(1000 * Math.log(1000) / Math.log(2)) + ", půlka n^2 - n: " + 1000 * 999 / 2);
        for (long k : new long[] { 10, 100, 1000, 10000, 100000, 1000000 }) p(k + ": n^2 / (n log2 n) = " + Math.round(10 * k / (Math.log(k) / Math.log(2))) / 10.0);
        try { int[] v = new int[100000]; for (int i = 0; i < v.length; i++) v[i] = i; quick(v, 0, v.length - 1, 1, 1, false); p("prošlo"); }
        catch (StackOverflowError e) { p("100 000 seřazených, pivot první: StackOverflowError"); }
    }
}
