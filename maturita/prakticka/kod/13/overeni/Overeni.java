import java.util.*;

// Kontrolní výpočty k tabulkám a tvrzením v kapitole 13
public class Overeni {
    static int[] v, l, p; static int n;
    static StringBuilder sb;
    static class U { int v; U l, p; U(int v) { this.v = v; } }
    static U vloz(U u, int v) { if (u == null) return new U(v); if (v < u.v) u.l = vloz(u.l, v); else if (v > u.v) u.p = vloz(u.p, v); return u; }
    static int hloubka(U u) { return u == null ? -1 : 1 + Math.max(hloubka(u.l), hloubka(u.p)); }
    static void pre(U u) { if (u == null) return; sb.append(u.v).append(' '); pre(u.l); pre(u.p); }
    static void in(U u) { if (u == null) return; in(u.l); sb.append(u.v).append(' '); in(u.p); }
    static void post(U u) { if (u == null) return; post(u.l); post(u.p); sb.append(u.v).append(' '); }

    public static void main(String[] args) {
        // Josephus 6, 3
        Queue<Integer> k = new ArrayDeque<>();
        for (int i = 1; i <= 6; i++) k.add(i);
        while (k.size() > 1) { String s = k.toString(); k.add(k.remove()); k.add(k.remove()); System.out.println(s + " vypadl " + k.remove()); }
        // kopírování při zvětšování pole, 1000 přidání
        int kap = 4; long kop = 0;
        for (int i = 0; i < 1000; i++) if (i == kap) { kop += kap; kap *= 2; }
        long po1 = 0; for (int i = 1; i < 1000; i++) po1 += i;
        System.out.println("zdvojnásobení " + kop + ", o jedno " + po1);
        // průchody stromem a výška
        U s = null; for (int x : new int[] { 50, 30, 70, 20, 40, 60 }) s = vloz(s, x);
        sb = new StringBuilder(); pre(s); sb.append("| "); in(s); sb.append("| "); post(s); System.out.println(sb + "výška " + hloubka(s));
        U r = null; for (int x = 20; x <= 70; x += 10) r = vloz(r, x);
        System.out.println("seřazený vstup, výška " + hloubka(r));
        // přihrádky: klíč mod 10
        for (int x : new int[] { 47, 12, 90, 32 }) System.out.print(x + "->" + x % 10 + " ");
        System.out.println(new HashSet<>(Arrays.asList(47, 12, 90, 32)));
        // zásobník v poli: zmenšení před přečtením hodnoty ztratí vybíraný prvek
        int[] data = { 10, 20, 30, 40, 0, 0, 0, 0, 0, 0 }; int pocet = 4; pocet--;
        int[] mensi = new int[5]; for (int i = 0; i < pocet; i++) mensi[i] = data[i];
        System.out.println("pop po zmenšení vrátí " + mensi[pocet] + ", správně " + data[pocet]);
        System.out.println(Arrays.asList(1, 2).getClass() != ArrayList.class);
        System.out.println(Math.ceil(Math.log(1_000_000) / Math.log(2)));
    }
}
