import java.util.*;

/** Ověření čísel uvedených v kapitole. */
public class Overeni {
    static int hladove(int castka, int[] h) { int k = 0; for (int m : h) { k += castka / m; castka %= m; } return castka == 0 ? k : -1; }
    static int[] nejmene(int max, int[] h) {
        int[] p = new int[max + 1]; Arrays.fill(p, max + 1); p[0] = 0;
        for (int c = 1; c <= max; c++) for (int m : h) if (m <= c) p[c] = Math.min(p[c], p[c - m] + 1);
        return p;
    }
    static int umisteni, rozestaveni, reseni;
    static void dama(int r, int[] s) {
        if (r == 8) { reseni++; return; }
        for (int j = 0; j < 8; j++) {
            umisteni++; boolean ok = true;
            for (int i = 0; i < r; i++) if (s[i] == j || Math.abs(s[i] - j) == r - i) ok = false;
            if (ok) { rozestaveni++; s[r] = j; dama(r + 1, s); }
        }
    }
    static boolean prvocisloSChybou(int n) { for (int d = 2; d < Math.sqrt(n); d++) if (n % d == 0) return false; return n > 1; }
    /** Nejvíc nepřekrývajících se akcí: hladově podle konce proti všem podmnožinám. */
    static int podle(List<int[]> a, Comparator<int[]> c) {
        List<int[]> x = new ArrayList<>(a); x.sort(c); List<int[]> v = new ArrayList<>();
        for (int[] e : x) if (v.stream().allMatch(o -> o[1] <= e[0] || e[1] <= o[0])) v.add(e);
        return v.size();
    }
    static int nejvic(List<int[]> a) {
        int best = 0;
        for (int m = 0; m < 1 << a.size(); m++) {
            boolean ok = true;
            for (int i = 0; i < a.size(); i++) for (int j = i + 1; j < a.size(); j++)
                if ((m >> i & 1) == 1 && (m >> j & 1) == 1 && a.get(i)[1] > a.get(j)[0] && a.get(j)[1] > a.get(i)[0]) ok = false;
            if (ok) best = Math.max(best, Integer.bitCount(m));
        }
        return best;
    }
    public static void main(String[] args) {
        int[] ceske = { 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 }, p = nejmene(20000, ceske); int chyb = 0;
        for (int c = 1; c <= 20000; c++) if (hladove(c, ceske) != p[c]) chyb++;
        System.out.println("české hodnoty 1 až 20000, hladově hůř: " + chyb);
        System.out.println("bankomat 500 a 200, částka 600: hladově " + hladove(600, new int[] { 500, 200 }) + ", nejméně " + nejmene(600, new int[] { 500, 200 })[600]);
        dama(0, new int[8]);
        System.out.println("osm dam: umístění " + umisteni + ", vyhovujících " + rozestaveni + ", řešení " + reseni);
        long v = 1; for (int i = 0; i < 8; i++) v = v * (64 - i) / (i + 1);
        System.out.println("výběrů 8 polí z 64: " + v + ", hesel 26^8: " + (long) Math.pow(26, 8));
        System.out.println("9 prvočíslo? " + prvocisloSChybou(9) + ", 15? " + prvocisloSChybou(15));
        Random r = new Random(1); int konec = 0, delka = 0, zacatek = 0;
        for (int t = 0; t < 2000; t++) {
            List<int[]> a = new ArrayList<>();
            for (int i = 0; i < 9; i++) { int s = r.nextInt(20); a.add(new int[] { s, s + 1 + r.nextInt(8) }); }
            int n = nejvic(a);
            if (podle(a, Comparator.comparingInt(e -> e[1])) != n) konec++;
            if (podle(a, Comparator.comparingInt(e -> e[1] - e[0])) != n) delka++;
            if (podle(a, Comparator.comparingInt(e -> e[0])) != n) zacatek++;
        }
        System.out.println("akce, 2000 zkoušek, hůř než nejlepší: podle konce " + konec + ", podle délky " + delka + ", podle začátku " + zacatek);
    }
}
