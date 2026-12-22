import java.util.*;

// Kontrolní výpočty k tabulkám a příkladům otázky 16 (v textu se nevypisuje).
public class Overeni {
    static class Uzel { int v; Uzel l, p; Uzel(int v) { this.v = v; } }

    static Uzel vloz(Uzel u, int x, boolean tisk) {
        if (u == null) { if (tisk) System.out.println(" -> volno, připojit"); return new Uzel(x); }
        if (tisk) System.out.print(" " + x + (x < u.v ? "<" : ">") + u.v);
        if (x < u.v) u.l = vloz(u.l, x, tisk); else if (x > u.v) u.p = vloz(u.p, x, tisk);
        return u;
    }
    static Uzel strom(boolean tisk, int... c) { Uzel k = null; for (int x : c) { if (tisk) System.out.print(x + ":"); k = vloz(k, x, tisk); } return k; }
    static String in(Uzel u) { return u == null ? "" : in(u.l) + u.v + " " + in(u.p); }
    static String pre(Uzel u) { return u == null ? "" : u.v + " " + pre(u.l) + pre(u.p); }
    static String post(Uzel u) { return u == null ? "" : post(u.l) + post(u.p) + u.v + " "; }
    static int vyska(Uzel u) { return u == null ? -1 : 1 + Math.max(vyska(u.l), vyska(u.p)); }
    static Uzel smaz(Uzel u, int x) {               // náhradník = největší z levého podstromu
        if (u == null) return null;
        if (x < u.v) u.l = smaz(u.l, x);
        else if (x > u.v) u.p = smaz(u.p, x);
        else if (u.l == null) return u.p;
        else if (u.p == null) return u.l;
        else { Uzel n = u.l; while (n.p != null) n = n.p; u.v = n.v; u.l = smaz(u.l, n.v); }
        return u;
    }
    static Uzel smazL4(Uzel u) {                    // postup z L4: celá pravá větev pod nejpravější uzel levé
        Uzel n = u.l; while (n.p != null) n = n.p; n.p = u.p; return u.l;
    }
    static String popis(Uzel u) { return u == null ? "-" : u.l == null && u.p == null ? "" + u.v : u.v + "(" + popis(u.l) + "," + popis(u.p) + ")"; }

    public static void main(String[] args) {
        int[] c = { 50, 30, 70, 20, 40, 60 };
        Uzel k = strom(true, c);
        System.out.println(popis(k) + " výška " + vyska(k) + " | " + pre(k) + "| " + in(k) + "| " + post(k));
        System.out.println("smazat 20: " + popis(smaz(strom(false, c), 20)));
        System.out.println("smazat 70: " + popis(smaz(strom(false, c), 70)));
        Uzel s = smaz(strom(false, c), 50);
        System.out.println("smazat 50: " + popis(s) + " výška " + vyska(s) + " | " + in(s));
        s = smazL4(strom(false, c));
        System.out.println("smazat 50 podle L4: " + popis(s) + " výška " + vyska(s) + " | " + in(s));
        s = strom(false, 20, 30, 40, 50, 60, 70);
        System.out.println("seřazená: " + popis(s) + " výška " + vyska(s));
        System.out.println("jiné pořadí: " + popis(strom(false, 40, 20, 60, 30, 50, 70)) + ", sestupně výška " + vyska(strom(false, 70, 60, 50, 40, 30, 20)));

        // úloha u tabule: jiný strom
        Uzel u = strom(true, 40, 60, 20, 50, 10, 30, 70, 55);
        System.out.println(popis(u) + " výška " + vyska(u) + " | " + pre(u) + "| " + in(u) + "| " + post(u));

        // kolik prvků se zkopíruje při 1000 přidáních
        long poJednom = 0, nasobne = 0; int d1 = 1, d2 = 4;
        for (int i = 0; i < 1000; i++) {
            if (i == d1) { poJednom += i; d1++; }
            if (i == d2) { nasobne += i; d2 *= 2; }
        }
        System.out.println("kopie po jednom " + poJednom + ", zdvojnásobení " + nasobne + ", délka " + d2);

        // postfixový zápis krok za krokem
        for (String vyraz : new String[] { "8 3 - 2 *", "8 3 2 * -" }) {
            Deque<Integer> z = new ArrayDeque<>();
            for (String x : vyraz.split(" ")) {
                if (Character.isDigit(x.charAt(0))) z.addLast(Integer.parseInt(x));
                else { int b = z.removeLast(), a = z.removeLast(); z.addLast(x.equals("+") ? a + b : x.equals("-") ? a - b : a * b); }
                System.out.print(x + " " + z + "; ");
            }
            System.out.println();
        }

        // kruhová fronta délky 4
        int[] p = new int[4]; int zac = 0, poc = 0;
        for (String o : "+1 +2 +3 +4 - - +5 +6 - -".split(" ")) {
            if (o.charAt(0) == '+') { p[(zac + poc) % 4] = Integer.parseInt(o.substring(1)); poc++; }
            else { zac = (zac + 1) % 4; poc--; }
            System.out.print(o + " " + Arrays.toString(p) + " z=" + zac + " n=" + poc + "; ");
        }
        System.out.println();

        // nejvíc uzlů a nejmenší výška
        for (int h = 0; h <= 4; h++) System.out.print("výška " + h + ": " + ((1 << (h + 1)) - 1) + "; ");
        System.out.println("milion: pater " + (int) (Math.floor(Math.log(1e6) / Math.log(2)) + 1));

        // prioritní fronta: pole uvnitř haldy
        PriorityQueue<Integer> h = new PriorityQueue<>();
        for (int x : new int[] { 40, 20, 30, 10 }) { h.add(x); System.out.print(h + " "); }
        System.out.println();

        Deque<Integer> q = new ArrayDeque<>(); // součet přes zásobník: počet kol pro 100 čísel
        for (int i = 0; i < 100; i++) q.push(i);
        int kol = 0; while (q.size() > 1) { q.push(q.pop() + q.pop()); kol++; }
        System.out.println("kol " + kol + ", součet " + q.pop());
    }
}
