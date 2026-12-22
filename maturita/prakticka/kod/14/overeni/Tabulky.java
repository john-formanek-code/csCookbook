import java.util.*;

/** Vypíše řádky tabulek krokování ve tvaru, v jakém jsou v kapitole. Tučně = už definitivně seřazená část. */
public class Tabulky {
    static final int[] P = { 3, 7, 4, 10, 9, 6, 1, 8, 5, 2 };
    static final int[] Q = { 3, 7, 4, 10, 6, 9, 1, 8, 5, 2 };
    static long por, vym, pre;

    static String r(int[] d, int od, int po) {      // tučně prvky s indexem od..po
        StringBuilder s = new StringBuilder();
        for (int k = 0; k < d.length; k++) {
            if (k > 0) s.append(" & ");
            s.append(k >= od && k <= po ? "\\textbf{" + d[k] + "}" : "" + d[k]);
        }
        return s.toString();
    }
    static void p(String s) { System.out.println(s); }
    static void sw(int[] d, int a, int b) { int x = d[a]; d[a] = d[b]; d[b] = x; }

    static void hledani(int[] d, int x) {
        int naivni = d.length, bez = 0, bezMez = 0, se = 0;
        boolean v = false; int i = 0;
        while (true) { if (v) break; bezMez++; if (!(i < d.length)) break; bez++; if (d[i] == x) v = true; i++; }
        int[] n = Arrays.copyOf(d, d.length + 1); n[d.length] = x;
        i = 0; v = false;
        while (!v) { se++; if (n[i] == x) v = true; i++; }
        p(x + " & " + naivni + " & " + bez + " + " + bezMez + " & " + se + " + 0 & i = " + i + ", N + 1 = " + n.length);
    }
    static void bisekce(int[] d, int x) {
        p("-- bisekce " + Arrays.toString(d) + " hledá " + x);
        int l = 0, r = d.length - 1, k = 0;
        while (l <= r) {
            int m = (l + r) / 2; k++;
            String z = d[m] == x ? "nalezeno" : d[m] > x ? "R = " + (m - 1) : "L = " + (m + 1);
            p(k + " & " + l + " & " + r + " & " + m + " & " + d[m] + " & " + z);
            if (d[m] == x) return;
            if (d[m] > x) r = m - 1; else l = m + 1;
        }
        p("konec: L = " + l + ", R = " + r);
    }
    static void bubblePruchod(int[] d0) {
        int[] d = d0.clone();
        p("-- bubble, první průchod po krocích");
        for (int j = 0; j < d.length - 1; j++) {
            boolean s = d[j] > d[j + 1]; int a = d[j], b = d[j + 1];
            if (s) sw(d, j, j + 1);
            p(j + " & " + a + " > " + b + " & " + (s ? "ano, výměna" : "ne") + " & " + r(d, s ? j : -1, s ? j + 1 : -2));
        }
    }
    static void bubble(int[] d0, boolean check) {
        int[] d = d0.clone(); int n = d.length; long celkP = 0, celkV = 0;
        p("-- bubble check=" + check + " " + Arrays.toString(d));
        for (int i = 0; i < n - 1; i++) {
            int por = 0, vym = 0;
            for (int j = 0; j < n - i - 1; j++) { por++; if (d[j] > d[j + 1]) { sw(d, j, j + 1); vym++; } }
            celkP += por; celkV += vym;
            p((i + 1) + " & " + r(d, n - 1 - i, n - 1) + " & " + por + " & " + vym);
            if (check && vym == 0) break;
        }
        p("celkem porovnání " + celkP + ", výměn " + celkV);
    }
    static void selectMin(int[] d0) {
        int[] d = d0.clone(); int n = d.length;
        p("-- select min " + Arrays.toString(d));
        for (int i = 0; i < n - 1; i++) {
            int m = i;
            for (int j = i + 1; j < n; j++) if (d[j] < d[m]) m = j;
            String c = d[m] + " (index " + m + ")"; sw(d, i, m);
            p(i + " & " + c + " & " + r(d, 0, i));
        }
    }
    static void selectMax(int[] d0) {
        int[] d = d0.clone(); int n = d.length;
        p("-- select max " + Arrays.toString(d));
        for (int i = 0; i < n - 1; i++) {
            int m = n - 1 - i;
            for (int j = 0; j < n - i; j++) if (d[j] > d[m]) m = j;
            String c = d[m] + " (index " + m + ")"; sw(d, n - 1 - i, m);
            p(i + " & " + c + " & " + r(d, n - 1 - i, n - 1));
        }
    }
    static void insert(int[] d0) {
        int[] d = d0.clone(); int n = d.length; long celkP = 0, celkS = 0;
        p("-- insert " + Arrays.toString(d));
        for (int i = 1; i < n; i++) {
            int key = d[i], j = i - 1, por = 0, pos = 0;
            while (j >= 0) { por++; if (!(d[j] > key)) break; d[j + 1] = d[j]; pos++; j--; }
            d[j + 1] = key; celkP += por; celkS += pos;
            p(i + " & " + key + " & " + r(d, 0, i) + " & " + por + " & " + pos);
        }
        p("celkem porovnání " + celkP + ", posunů " + celkS);
    }
    static int cislo;
    static boolean snimek;      // true = ukazatele se nechají překřížit (snímky P2 34 až 36), false = kód s while (i < j)
    static void quick(int[] d, int l, int r, int hl) {
        if (r - l <= 0) return;
        int i = l, j = r, pivot = d[(l + r) / 2]; int my = ++cislo;
        do {
            while (d[i] < pivot) i++;
            while (d[j] > pivot) j--;
            if (i <= j) { if (my == 1) System.out.print("i = " + i + ", j = " + j + ": " + d[i] + " <-> " + d[j]);
                sw(d, i, j); i++; j--; if (my == 1) p("   " + r(d, -1, -2)); }
            else if (my == 1) p("i = " + i + ", j = " + j + ": překřížily se, konec");
        } while (snimek ? i <= j : i < j);
        StringBuilder s = new StringBuilder();
        for (int k = l; k <= r; k++) s.append(k > l ? " " : "").append(k == j + 1 ? "| " : "").append(k == i && i > j + 1 ? "| " : "").append(d[k]);
        p(my + " & " + hl + " & " + l + " až " + r + " & " + pivot + " & " + s + " & " + l + " až " + j + ", " + i + " až " + r);
        quick(d, l, j, hl + 1);
        quick(d, i, r, hl + 1);
    }

    // počty porovnání dvou prvků, výměn a přesunů (= zápisů prvku, výměna jsou tři)
    static void nic() { por = vym = pre = 0; }
    static void cBubble(int[] d, boolean check) { nic(); int n = d.length;
        for (int i = 0; i < n - 1; i++) { boolean s = false;
            for (int j = 0; j < n - 1 - i; j++) { por++; if (d[j] > d[j + 1]) { sw(d, j, j + 1); vym++; pre += 3; s = true; } }
            if (check && !s) return; } }
    static void cSelect(int[] d) { nic(); int n = d.length;
        for (int i = 0; i < n - 1; i++) { int m = i; for (int j = i + 1; j < n; j++) { por++; if (d[j] < d[m]) m = j; } sw(d, i, m); vym++; pre += 3; } }
    static void cInsert(int[] d) { nic();
        for (int i = 1; i < d.length; i++) { int k = d[i]; pre++; int j = i - 1;
            while (j >= 0) { por++; if (!(d[j] > k)) break; d[j + 1] = d[j]; pre++; j--; } d[j + 1] = k; pre++; } }
    static void cQuick(int[] d, int l, int r) { if (r - l <= 0) return; int i = l, j = r, pv = d[(l + r) / 2]; pre++;
        do { while (true) { por++; if (!(d[i] < pv)) break; i++; } while (true) { por++; if (!(d[j] > pv)) break; j--; }
            if (i <= j) { sw(d, i, j); vym++; pre += 3; i++; j--; } } while (i < j);
        cQuick(d, l, j); cQuick(d, i, r); }
    static void pocty(String jm, int[] d) {
        StringBuilder s = new StringBuilder(jm);
        int[] a = d.clone(); cBubble(a, false); s.append(" & ").append(por).append(" / ").append(vym);
        a = d.clone(); cBubble(a, true); s.append(" & ").append(por).append(" / ").append(vym);
        a = d.clone(); cSelect(a); s.append(" & ").append(por).append(" / ").append(vym);
        a = d.clone(); cInsert(a); s.append(" & ").append(por).append(" / ").append(pre - 2 * (d.length - 1));
        a = d.clone(); nic(); cQuick(a, 0, a.length - 1); s.append(" & ").append(por).append(" / ").append(vym);
        p(s.toString());
    }

    public static void main(String[] args) {
        p("-- hledání v poli " + Arrays.toString(P)); hledani(P, 3); hledani(P, 6); hledani(P, 11);
        int[] s = { 2, 5, 8, 12, 16, 23, 38, 56, 72, 91 };
        bisekce(s, 23); bisekce(s, 24);
        bisekce(new int[] { 1, 2, 3, 5, 6, 7, 9 }, 3); bisekce(new int[] { 1, 2, 3, 5, 6, 7, 9 }, 8);
        bisekce(new int[] { 11, 2, 3, 4, 5, 6, 7, 8, 9, 10 }, 11);
        bubblePruchod(new int[] { 5, 3, 8, 1, 4 });
        bubble(P, false); bubble(P, true);
        bubble(new int[] { 5, 1, 2, 3, 4 }, true); bubble(new int[] { 2, 3, 4, 5, 1 }, true); bubble(new int[] { 1, 2, 3, 4, 5 }, true);
        selectMin(P); selectMax(P); insert(P);
        for (boolean sn : new boolean[] { true, false }) {
            snimek = sn; cislo = 0;
            p("-- quick " + Arrays.toString(Q) + (sn ? " podle snímků" : " podle kódu, while (i < j)"));
            int[] q = Q.clone(); quick(q, 0, q.length - 1, 1); p(Arrays.toString(q));
        }
        int[] sr = new int[10], ob = new int[10];
        for (int i = 0; i < 10; i++) { sr[i] = i + 1; ob[i] = 10 - i; }
        p("-- počty pro n = 10: porovnání / výměny (insert: posuny)");
        pocty("seřazené", sr); pocty("rozházené", P); pocty("obrácené", ob);
        Random g = new Random(1); int[] v = new int[1000]; for (int i = 0; i < 1000; i++) v[i] = i; int[] vo = new int[1000];
        for (int i = 0; i < 1000; i++) vo[i] = 999 - i;
        int[] vr = v.clone(); for (int i = 999; i > 0; i--) sw(vr, i, g.nextInt(i + 1));
        p("-- počty pro n = 1000"); pocty("seřazené", v); pocty("náhodné", vr); pocty("obrácené", vo);
    }
}
