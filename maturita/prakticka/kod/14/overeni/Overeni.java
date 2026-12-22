import java.util.*;

/** Ověření všech metod na všech pořadích do 8 prvků a na polích s opakováním. */
public class Overeni {
    static void sw(int[] d, int a, int b) { int x = d[a]; d[a] = d[b]; d[b] = x; }
    static void bubble(int[] d) { for (int i = 0; i < d.length - 1; i++) for (int j = 0; j < d.length - i - 1; j++) if (d[j] > d[j + 1]) sw(d, j, j + 1); }
    static int bubbleCheck(int[] d) { int pr = 0; for (int i = 0; i < d.length - 1; i++) { boolean s = false; pr++; for (int j = 0; j < d.length - i - 1; j++) if (d[j] > d[j + 1]) { sw(d, j, j + 1); s = true; } if (!s) break; } return pr; }
    static void selMin(int[] d) { for (int i = 0; i < d.length - 1; i++) { int m = i; for (int j = i + 1; j < d.length; j++) if (d[j] < d[m]) m = j; sw(d, i, m); } }
    static void selMax(int[] d) { int n = d.length; for (int i = 0; i < n - 1; i++) { int m = n - 1 - i; for (int j = 0; j < n - i; j++) if (d[j] > d[m]) m = j; sw(d, n - 1 - i, m); } }
    static void insert(int[] d) { for (int i = 1; i < d.length; i++) { int k = d[i], j = i - 1; while (j >= 0 && d[j] > k) { d[j + 1] = d[j]; j--; } d[j + 1] = k; } }
    static long por; static int hl;
    static void quick(int[] d, int l, int r, boolean rovno, int volba, int h) {
        hl = Math.max(hl, h); if (r - l <= 0) return;
        int i = l, j = r, p = d[volba == 0 ? (l + r) / 2 : l];
        do { while (true) { por++; if (!(d[i] < p)) break; i++; } while (true) { por++; if (!(d[j] > p)) break; j--; } if (i <= j) { sw(d, i, j); i++; j--; } } while (rovno ? i <= j : i < j);
        quick(d, l, j, rovno, volba, h + 1); quick(d, i, r, rovno, volba, h + 1);
    }
    static boolean ok(int[] d) { for (int i = 1; i < d.length; i++) if (d[i - 1] > d[i]) return false; return true; }
    static long pocet; static boolean vse = true, pruchody = true; static long maxPor; static int[] nej; static int maxHl;

    static void zkus(int[] d) {
        pocet++; int[] z = d.clone(); Arrays.sort(z); int[] a;
        a = d.clone(); bubble(a); vse &= Arrays.equals(a, z);
        a = d.clone(); int pr = bubbleCheck(a); vse &= Arrays.equals(a, z);
        int posun = 0; for (int i = 0; i < d.length; i++) { int v = 0; for (int k = 0; k < i; k++) if (d[k] > d[i]) v++; posun = Math.max(posun, v); }
        pruchody &= pr == Math.min(posun + 1, Math.max(0, d.length - 1));
        a = d.clone(); selMin(a); vse &= Arrays.equals(a, z);
        a = d.clone(); selMax(a); vse &= Arrays.equals(a, z);
        a = d.clone(); insert(a); vse &= Arrays.equals(a, z);
        for (int volba = 0; volba < 2; volba++) for (boolean b : new boolean[] { true, false }) { a = d.clone(); por = 0; hl = 0; quick(a, 0, a.length - 1, b, volba, 0); vse &= Arrays.equals(a, z);
            if (volba == 0 && !b && d.length == 8 && por > maxPor) { maxPor = por; nej = d.clone(); maxHl = hl; } }
        for (int x = -1; x <= 9; x++) { boolean je = false; for (int v : d) je |= v == x; vse &= bin(z, x) == je; }
    }
    static boolean bin(int[] d, int x) { int l = 0, r = d.length - 1; while (l <= r) { int m = (l + r) / 2; if (d[m] == x) return true; if (d[m] > x) r = m - 1; else l = m + 1; } return false; }
    static void perm(int[] d, int k) { if (k == d.length) { zkus(d); return; } for (int i = k; i < d.length; i++) { sw(d, k, i); perm(d, k + 1); sw(d, k, i); } }

    public static void main(String[] args) {
        for (int n = 0; n <= 8; n++) { int[] d = new int[n]; for (int i = 0; i < n; i++) d[i] = i + 1; perm(d, 0); }
        for (int n = 1; n <= 6; n++) for (int m = 0; m < Math.pow(4, n); m++) { int[] d = new int[n]; int x = m; for (int i = 0; i < n; i++) { d[i] = x % 4; x /= 4; } zkus(d); }
        System.out.println("zkontrolováno polí: " + pocet + ", vše seřazeno a nalezeno správně: " + vse);
        System.out.println("počet průchodů Bubble s kontrolou = nejdelší cesta doleva + 1 (nejvýš n - 1): " + pruchody);
        System.out.println("nejhorší pole pro Quick s prostředním pivotem, n = 8: " + Arrays.toString(nej) + ", porovnání " + maxPor + ", hloubka " + maxHl);
        for (int n : new int[] { 10, 1000 }) {
            int[] d = new int[n]; for (int i = 0; i < n; i++) d[i] = i;
            int[] a = d.clone(); por = 0; hl = 0; quick(a, 0, n - 1, false, 0, 0); long p0 = por; int h0 = hl;
            a = d.clone(); por = 0; hl = 0; quick(a, 0, n - 1, false, 1, 0);
            System.out.println("seřazené n = " + n + ": pivot uprostřed " + p0 + " porovnání, hloubka " + h0 + "; pivot první " + por + " porovnání, hloubka " + hl);
        }
        int max = 0; for (int n = 1; n <= 1 << 20; n = n * 2 + (n == 1 ? 0 : 0)) { max = 0; int k = n; while (k > 0) { k /= 2; max++; } if (n == 8 || n == 1024 || n == 1 << 20) System.out.println("bisekce n = " + n + ": nejvýš " + max + " kroků"); }
        int[] sm = new int[1000]; int nejv = 0; for (int i = 0; i < 1000; i++) sm[i] = i;
        for (int x = 0; x < 1000; x++) { int l = 0, r = 999, k = 0; while (l <= r) { int m = (l + r) / 2; k++; if (sm[m] == x) break; if (sm[m] > x) r = m - 1; else l = m + 1; } nejv = Math.max(nejv, k); }
        System.out.println("bisekce n = 1000 změřeno: nejvýš " + nejv + " kroků");
        try { int[] d = new int[100000]; for (int i = 0; i < d.length; i++) d[i] = i; quick(d, 0, d.length - 1, false, 1, 0); System.err.println("pivot první, 100000 seřazených: doběhlo"); }
        catch (StackOverflowError e) { System.err.println("pivot první, 100000 seřazených: StackOverflowError"); }
    }
}
