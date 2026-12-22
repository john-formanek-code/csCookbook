import java.util.Arrays;
import java.util.Locale;
import java.util.function.DoubleUnaryOperator;

/** Kontrolní výpočty k číslům v textu okruhu 21 (v textu se nevypisuje). */
public class Overeni {
    static double[] horner(double x, double... a) {
        double[] b = a.clone();
        for (int i = 1; i < a.length; i++) b[i] = b[i - 1] * x + a[i];
        return b;
    }
    static int newton(DoubleUnaryOperator f, DoubleUnaryOperator df, double x, double eps, int max, boolean vypis) {
        for (int n = 1; n <= max; n++) {
            double d = x - f.applyAsDouble(x) / df.applyAsDouble(x);
            if (vypis) System.out.printf("  %d x=%.10f f=%.6f f'=%.6f -> %.12f rozdil %.2e%n", n, x, f.applyAsDouble(x), df.applyAsDouble(x), d, Math.abs(d - x));
            if (Math.abs(d - x) < eps) return n;
            x = d;
        }
        return -1;
    }
    static int puleni(DoubleUnaryOperator f, double a, double b, double eps, boolean vypis) {
        int n = 0;
        while (b - a > eps && n < 5000) {
            double s = (a + b) / 2; n++;
            if (vypis) System.out.printf("  %d a=%.6f b=%.6f s=%.6f f=%.6f%n", n, a, b, s, f.applyAsDouble(s));
            if (f.applyAsDouble(a) * f.applyAsDouble(s) <= 0) b = s; else a = s;
        }
        if (vypis) System.out.printf("  zbyl %.6f az %.6f, stred %.6f%n", a, b, (a + b) / 2);
        return n;
    }
    static int secny(DoubleUnaryOperator f, double x0, double x1, double eps, boolean vypis) {
        for (int n = 1; n < 1000; n++) {
            double x2 = x1 - f.applyAsDouble(x1) * (x1 - x0) / (f.applyAsDouble(x1) - f.applyAsDouble(x0));
            if (vypis) System.out.printf("  %d %.8f%n", n, x2);
            if (Math.abs(x2 - x1) < eps) return n;
            x0 = x1; x1 = x2;
        }
        return -1;
    }
    static int regula(DoubleUnaryOperator f, double a, double b, double eps) {
        double minule = a;
        for (int n = 1; n < 5000; n++) {
            double s = a - f.applyAsDouble(a) * (b - a) / (f.applyAsDouble(b) - f.applyAsDouble(a));
            if (Math.abs(s - minule) < eps) { System.out.printf("  regula odhad %.6f%n", s); return n; }
            if (f.applyAsDouble(a) * f.applyAsDouble(s) <= 0) b = s; else a = s;
            minule = s;
        }
        return -1;
    }
    public static void main(String[] args) {
        Locale.setDefault(Locale.ROOT);
        System.out.println("Horner");
        System.out.println(" 2x^3-6x^2+2x-1 v 3 " + Arrays.toString(horner(3, 2, -6, 2, -1)));
        System.out.println(" 5x^5.. v 3 " + Arrays.toString(horner(3, 5, -3, 2, 7, -1, 2)));
        System.out.println(" VP7 v 2 od nejvyssi " + Arrays.toString(horner(2, -3, 5, -11, 4, -2, 0)) + " od nejnizsi " + Arrays.toString(horner(2, 0, -2, 4, -11, 5, -3)));
        for (int x = -3; x <= 3; x++) System.out.println(" x^3-4x+1 v " + x + " " + Arrays.toString(horner(x, 1, 0, -4, 1)));
        System.out.println(" bez nuly v 2 " + Arrays.toString(horner(2, 1, -4, 1)));
        System.out.println(" derivace x^3-4x+1 v 2 " + Arrays.toString(horner(2, 1, 2, 0)));
        System.out.println(" 2563 osm. " + Arrays.toString(horner(8, 2, 5, 6, 3)) + " 11010 " + Arrays.toString(horner(2, 1, 1, 0, 1, 0)));
        for (int n : new int[] { 3, 5, 10, 100 }) System.out.println(" nasobeni st. " + n + ": znovu " + n * (n + 1) / 2 + " pamatuje " + (2 * n - 1) + " horner " + n);

        DoubleUnaryOperator o = x -> x * x - 2, dO = x -> 2 * x;
        System.out.println("odmocnina ze 2, puleni 1..2 presnost 0.1: " + puleni(o, 1, 2, 0.1, true));
        System.out.println("odmocnina ze 2, puleni 1..2 presnost 0.0001: " + puleni(o, 1, 2, 0.0001, false));
        System.out.println("newton start 2: " + newton(o, dO, 2, 1e-4, 100, true));
        System.out.println("newton start 3: " + newton(o, dO, 3, 1e-4, 100, true));
        System.out.println("newton start 1: " + newton(o, dO, 1, 1e-4, 100, true));
        System.out.println("newton start -1: " + newton(o, dO, -1, 1e-4, 100, true));
        System.out.println("newton start 1e6: " + newton(o, dO, 1e6, 1e-4, 100, false));
        System.out.println("secny 1,2: " + secny(o, 1, 2, 1e-4, true));
        System.out.println("regula 1..2: " + regula(o, 1, 2, 1e-4));
        System.out.printf("chyby newton: %.3e %.3e %.3e %.3e%n", 1.5 - Math.sqrt(2), 17.0 / 12 - Math.sqrt(2), 577.0 / 408 - Math.sqrt(2), 665857.0 / 470832 - Math.sqrt(2));
        for (double e : new double[] { 0.1, 0.01, 0.001, 0.0001, 0.000001 }) System.out.println(" puleni delka 1 presnost " + e + ": " + (int) Math.ceil(Math.log(1 / e) / Math.log(2)));
        System.out.println(" delka 4 presnost 0.001: " + puleni(o, 0, 4, 0.001, false) + " " + Math.ceil(Math.log(4000) / Math.log(2)));

        DoubleUnaryOperator p = x -> Math.pow(2, x) + 4 * x - 3, dp = x -> Math.pow(2, x) * Math.log(2) + 4;
        System.out.println("pisemka start 4: " + newton(p, dp, 4, 1e-4, 1000, true));
        System.out.println("pisemka start -500: " + newton(p, dp, -500, 1e-4, 1000, true));
        System.out.println("pisemka puleni 0..1: " + puleni(p, 0, 1, 1e-4, false) + ", newton ze startu 1: " + newton(p, dp, 1, 1e-4, 100, false) + ", secny 0,1: " + secny(p, 0, 1, 1e-4, false));
        DoubleUnaryOperator l = x -> 6 * x - 3, dl = x -> 6;
        System.out.println("linearni start 88: " + newton(l, dl, 88, 1e-4, 100, true));
        System.out.printf("krok zprava 1/ln2 = %.4f%n", 1 / Math.log(2));

        DoubleUnaryOperator c = x -> x * x * x - 2 * x + 2, dc = x -> 3 * x * x - 2;
        System.out.println("zacykleni start 0: " + newton(c, dc, 0, 1e-4, 4, true));
        System.out.printf("  skutecny koren: "); puleni(c, -2, -1, 1e-7, false);
        double a = -2, b = -1; while (b - a > 1e-9) { double s = (a + b) / 2; if (c.applyAsDouble(a) * c.applyAsDouble(s) <= 0) b = s; else a = s; } System.out.printf("%.4f%n", a);
        DoubleUnaryOperator w = x -> Math.exp(x) - 2 * x - 2, dw = x -> Math.exp(x) - 2;
        for (double s : new double[] { 0.7, 0.69 }) System.out.printf(" W3 start %.2f -> %.4f, pruchodu %d%n", s, s - w.applyAsDouble(s) / dw.applyAsDouble(s), newton(w, dw, s, 1e-4, 1000, false));
        System.out.println("newton derivace 0: " + (0 - o.applyAsDouble(0) / dO.applyAsDouble(0)));
        double inf = Double.POSITIVE_INFINITY; System.out.println("  a dalsi: " + (inf - o.applyAsDouble(inf) / dO.applyAsDouble(inf)));
        DoubleUnaryOperator r = x -> 1 / x;
        System.out.println("1/x puleni -1..2: " + puleni(r, -1, 2, 1e-4, true));

        System.out.println("doplnujici");
        DoubleUnaryOperator d = x -> (x - 1) * (x - 1), dd = x -> 2 * (x - 1);
        newton(d, dd, 2, 1e-4, 5, true);
        DoubleUnaryOperator t = x -> Math.pow(x, 10) - 1;
        System.out.println(" x^10-1 na 0..1.3: regula " + regula(t, 0, 1.3, 1e-4) + " puleni " + puleni(t, 0, 1.3, 1e-4, false));
        for (double h : new double[] { 0.1, 0.001, 1e-5, 1e-15 }) System.out.printf(" num. derivace x^2-2 v 3, h=%.0e: %.12f%n", h, (o.applyAsDouble(3 + h) - o.applyAsDouble(3 - h)) / (2 * h));
        double x = 0.5; double[] sin = { 1.0 / 120, 0, -1.0 / 6, 0, 1, 0 };
        System.out.printf(" sin 0.5: x %.6f, x-x3/6 %.6f, +x5/120 %.8f, Math.sin %.8f%n", x, x - x * x * x / 6, horner(x, sin)[5], Math.sin(x));
        double B = 1e8, D = B * B - 4; System.out.println(" x^2-1e8x+1: vzorec " + (B - Math.sqrt(D)) / 2 + ", pres soucin " + 1 / ((B + Math.sqrt(D)) / 2));
        for (int n : new int[] { 4, 1000 }) { double s = 0, h = 2.0 / n; for (int i = 0; i < n; i++) { double m = (i + 0.5) * h; s += m * m * h; } System.out.printf(" plocha x^2 0..2, %d obdelniku: %.6f%n", n, s); }
        java.util.Random rnd = new java.util.Random(1); int pod = 0, N = 100000; for (int i = 0; i < N; i++) { double u = rnd.nextDouble() * 2, v = rnd.nextDouble() * 4; if (v < u * u) pod++; } System.out.printf(" monte carlo %.4f%n", 8.0 * pod / N);
        System.out.println(" 0.1+0.2 = " + (0.1 + 0.2) + ", odmocnina^2-2 = " + (Math.sqrt(2) * Math.sqrt(2) - 2) + ", dalsi double dolu " + (Math.nextDown(Math.sqrt(2)) * Math.nextDown(Math.sqrt(2)) - 2) + ", ulp(0.4) " + Math.ulp(0.4) + ", ulp(1.4) " + Math.ulp(1.4));
    }
}
