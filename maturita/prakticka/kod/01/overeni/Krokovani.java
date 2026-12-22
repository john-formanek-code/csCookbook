// Kontrolní krokování k tématu 01: vypíše hodnoty do tabulek v textu a ověří tvrzení (v textu se nesází).
public class Krokovani {
    static void r(Object... x) {
        StringBuilder s = new StringBuilder();
        for (Object o : x) s.append(s.length() == 0 ? "" : " & ").append(o);
        System.out.println(s);
    }
    static void n(String s) { System.out.println("== " + s); }
    static int maxOdNuly(int[] p) { int m = 0; for (int x : p) if (x > m) m = x; return m; }
    static boolean prvoSpatne(int n) { for (int d = 2; d * d < n; d++) if (n % d == 0) return false; return n > 1; }
    static boolean prvo(int n) { for (int d = 2; d < n; d++) if (n % d == 0) return false; return n > 1; }

    public static void main(String[] args) {
        n("prumer I X SOUCET"); int s = 0; int[] v = { 3, 8, 5, 6 };
        for (int i = 1; i <= 4; i++) { s += v[i - 1]; r(i, v[i - 1], s); }
        r("prumer", s / 4.0, "celociselne", s / 4);

        n("maximum I Pole[I] podminka MAX"); int[] p = { -7, -3, -9, -2, -12 }; int max = p[0];
        for (int i = 1; i < p.length; i++) { boolean b = p[i] > max; if (b) max = p[i]; r(i, p[i], b ? "+" : "-", max); }
        r("od nuly by vyslo", maxOdNuly(p));

        n("ciferny soucet C cislice SOUCET nove C"); int c = 4825; s = 0;
        while (c > 0) { int d = c % 10; s += d; r(c, d, s, c / 10); c /= 10; }

        n("faktorial I F"); long f = 1; for (int i = 2; i <= 5; i++) { f *= i; r(i, f); }
        int g = 1; for (int i = 2; i <= 13; i++) g *= i; r("13! v int", g, "max int", Integer.MAX_VALUE);

        n("collatz 6"); int a = 6, k = 0;
        while (a > 1) { int st = a; boolean e = a % 2 == 0; a = e ? a / 2 : 3 * a + 1; k++; r(k, st, e ? "+" : "-", a); }
        a = 1025; k = 0; int mx = a; while (a > 1) { a = a % 2 == 0 ? a / 2 : 3 * a + 1; k++; mx = Math.max(mx, a); } r("1025: kroku", k, "nejvyssi", mx);

        n("prvocislo 49 a 9 a 13");
        for (int q : new int[] { 49, 9, 13, 2 }) {
            boolean pr = q >= 2; int d = 2; System.out.println("-- N = " + q);
            while (pr && d * d <= q) { int zb = q % d; if (zb == 0) pr = false; r(d, d * d, zb, pr ? 1 : 0); d++; }
            r("konec D", d, "PRVO", pr ? 1 : 0);
        }
        StringBuilder sp = new StringBuilder(); for (int q = 1; q <= 130; q++) if (prvo(q) != prvoSpatne(q)) sp.append(q).append(' ');
        r("s ostrou nerovnosti spatne", sp);

        n("obrat 358 C V"); c = 358; int o = 0; while (c > 0) { o = o * 10 + c % 10; r(c, c % 10, o, c / 10); c /= 10; }

        n("hledani 1 a 5 bez zarazky I NALEZENO na zacatku, podminka, Pole[I]"); int[] pole = { 4, 7, 1, 9 };
        for (int h : new int[] { 1, 5 }) {
            boolean nal = false; int i = 0; System.out.println("-- " + h); int testy = 0;
            while (true) { testy++; boolean pok = !nal && i < 4; if (!pok) { r(i, nal ? 1 : 0, "-", "konec"); break; } boolean t = pole[i] == h; r(i, nal ? 1 : 0, "+", pole[i], t ? "+" : "-"); if (t) nal = true; i++; }
        }

        n("bubble 5 2 4 1: I J dvojice vymena pole"); int[] b = { 5, 2, 4, 1 }; int por = 0, vym = 0;
        for (int i = 0; i <= 2; i++) for (int j = 0; j <= 2 - i; j++) { por++; String dv = b[j] + ", " + b[j + 1]; boolean w = b[j] > b[j + 1]; if (w) { int t = b[j]; b[j] = b[j + 1]; b[j + 1] = t; vym++; } r(i, j, dv, w ? "+" : "-", b[0] + " " + b[1] + " " + b[2] + " " + b[3]); }
        r("porovnani", por, "vymen", vym);

        n("nsd 48 36 a 36 48"); for (int[] x : new int[][] { { 48, 36 }, { 36, 48 } }) { int A = x[0], B = x[1]; while (B != 0) { int z = A % B; r(A, B, z); A = B; B = z; } r("vysledek", A); }

        n("co vypise a"); int x = 1; s = 0; while (x < 10) { int ox = x; s += x; x *= 2; r(ox, s, x); }
        n("for s krokem"); int po = 0; for (int i = 1; i <= 10; i += 3) { po++; System.out.print(i + " "); } System.out.println("pocet " + po);
        n("druhe nejvetsi 7 3 9 9 5"); int m1 = Integer.MIN_VALUE, m2 = m1; for (int y : new int[] { 7, 3, 9, 8, 5 }) { if (y > m1) { m2 = m1; m1 = y; } else if (y > m2) m2 = y; r(y, m1, m2 == Integer.MIN_VALUE ? "zadne" : m2); }

        n("skolni tabulka slev (list slevy, vzor slevy): cena, dni, sleva podle vzoru");
        double[][] t = { {6.5,11,0},{12.8,17,0},{15,4,6},{11.5,8,2.3},{8.5,42,0},{14.8,25,0},{14,10,2.8},{11.5,12,0},{3.5,3,1.4},{7,81,0},
            {12,11,0},{14,18,0},{8,4,3.2},{8.5,9,1.7},{14.8,42,0},{14,22,0},{8,10,1.6},{11.5,12,0},{12,5,4.8},{7.8,82,0} };
        int ok = 0; for (double[] q : t) { double sl = q[1] <= 5 ? 0.4 * q[0] : q[1] <= 10 ? 0.2 * q[0] : 0; if (Math.abs(sl - q[2]) < 1e-9) ok++; } r("souhlasi", ok, "z", t.length);
        int spatne = 0; for (double[] q : t) { double sl = q[1] <= 10 ? 0.2 * q[0] : q[1] <= 5 ? 0.4 * q[0] : 0; if (Math.abs(sl - q[2]) >= 1e-9) spatne++; } r("pri obracenem poradi spatne", spatne);

        n("kvadraticka rovnice"); for (double[] q : new double[][] { {1,-5,6},{1,2,1},{1,0,1},{0,2,-4} }) { double D = q[1]*q[1]-4*q[0]*q[2]; r(q[0], q[1], q[2], "D", D, q[0]==0 ? "x=" + (-q[2]/q[1]) : D < 0 ? "nema" : (-q[1]+Math.sqrt(D))/(2*q[0]) + " " + (-q[1]-Math.sqrt(D))/(2*q[0])); }
        n("prazdne pole u binarniho: STRED"); r((0 + -1) / 2);
    }
}
