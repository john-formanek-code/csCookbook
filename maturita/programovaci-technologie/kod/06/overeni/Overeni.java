/** Kontrolní přepis ukázek z kapitoly VBA do Javy. VBA samo spustit nejde. */
public class Overeni {
    static String znamka(int b) { return b >= 90 ? "výborný" : b >= 75 ? "chvalitebný" : b >= 50 ? "dobrý" : "nedostatečný"; }
    static String vek(int v) { return v < 15 ? "dítě" : v < 30 ? "mlaďoch" : v < 60 ? "nejlepší léta" : "téměř v důchodu"; }

    static void ciferny(long n) {
        long s = 0; int k = 0;
        while (n > 0) { long c = n % 10; s += c; n /= 10; System.out.println("  " + ++k + ": cislice " + c + " soucet " + s + " n " + n); }
        System.out.println("  vysledek " + s);
    }
    static String prvocislo(int n) {
        if (n < 2) return n + " neni";
        StringBuilder b = new StringBuilder(n + ":");
        for (int d = 2; d <= (int) Math.sqrt(n); d++) { b.append(" ").append(d).append("->").append(n % d); if (n % d == 0) return b + " neni"; }
        return b + " je";
    }
    static double maximum(double[] p) { double m = p[0]; for (int i = 1; i < p.length; i++) { if (p[i] > m) m = p[i]; System.out.println("  i " + (i + 1) + " prvek " + p[i] + " max " + m); } return m; }
    static double fakFor(int n) { double f = 1; for (int i = 2; i <= n; i++) f *= i; return f; }
    static double fakDo(int n) { double f = 1; int i = 2; while (i <= n) { f *= i; i++; } return f; }

    public static void main(String[] a) {
        for (int b : new int[]{92, 90, 89, 75, 74, 50, 49, 0}) System.out.println(b + " " + znamka(b));
        for (int v : new int[]{14, 15, 29, 30, 60}) System.out.println("vek " + v + " " + vek(v));
        ciferny(5273);
        System.out.println(prvocislo(1) + ", " + prvocislo(2) + ", " + prvocislo(91) + ", " + prvocislo(97));
        int i, s = 0; for (i = 1; i <= 10; i += 3) s += i; System.out.println("krok po cyklu: " + s + " a " + i);
        System.out.println("max " + maximum(new double[]{7, 3, 12, 9}));
        for (int n : new int[]{0, 1, 5}) System.out.println(n + "! = " + fakFor(n) + " = " + fakDo(n));
        System.out.println("vyrazy: " + 17 / 5 + " " + 17 % 5 + " " + (2 + (3 * 4) % 5) + " " + 10 % (4 * 2) + " " + (17 / 5) * 5 + " " + 13 % 5);
        System.out.println("double 0.1+0.2==0.3: " + (0.1 + 0.2 == 0.3));
        System.out.println("Integer 2000*365=" + 2000 * 365 + " > " + Short.MAX_VALUE);
        int p = 0; while (p <= 40) p++; System.out.println("while <= 40 skonci na " + p);
        for (int c : new int[]{8, 9, 10, 11, 20}) System.out.println("Case Is > (8 And " + c + "<11): " + (c > (8 & (c < 11 ? -1 : 0))));
        for (int x : new int[]{-5, 5, 50}) System.out.println("1 < " + x + " < 10 jako (1 < x) < 10: " + ((1 < x ? -1 : 0) < 10));
        System.out.println("prvku pole Dim p(9): " + (9 - 0 + 1) + ", UBound-LBound+1 pro 1 To 10: " + (10 - 1 + 1));
    }
}
