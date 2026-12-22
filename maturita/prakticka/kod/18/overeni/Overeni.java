import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.function.DoubleUnaryOperator;

/** Kontrolní výpočty k tabulkám a číslům v textu tématu 18 (v textu se nevypisuje). */
public class Overeni {
    static double[] horner(double x, double... a) {
        double[] b = a.clone();
        for (int i = 1; i < a.length; i++) b[i] = b[i - 1] * x + a[i];
        return b;
    }
    /** Newton: vrátí {výsledek, počet průchodů}. podleF = zastavit podle |f(x)| místo podle rozdílu. */
    static double[] newton(DoubleUnaryOperator f, DoubleUnaryOperator df, double x, double eps, boolean podleF, boolean vypis) {
        for (int n = 1; n <= 5000; n++) {
            double d = x - f.applyAsDouble(x) / df.applyAsDouble(x);
            if (vypis) System.out.printf("   %d  x=%.6f f=%.6f f'=%.6f -> %.6f rozdil %.6f%n", n, x, f.applyAsDouble(x), df.applyAsDouble(x), d, Math.abs(d - x));
            if (podleF ? Math.abs(f.applyAsDouble(d)) < eps : Math.abs(d - x) < eps) return new double[] { d, n };
            x = d;
        }
        return new double[] { x, -1 };
    }
    static int puleni(DoubleUnaryOperator f, double a, double b, double eps) {
        int n = 0;
        while (b - a > eps && n < 5000) {
            double s = (a + b) / 2; n++;
            if (f.applyAsDouble(a) * f.applyAsDouble(s) <= 0) b = s; else a = s;
        }
        return n;
    }
    static void regula(DoubleUnaryOperator f, double a, double b, double eps) {
        double minule = a;
        for (int n = 1; n < 5000; n++) {
            double s = a - f.applyAsDouble(a) * (b - a) / (f.applyAsDouble(b) - f.applyAsDouble(a));
            if (n < 4 || Math.abs(s - minule) < eps) System.out.printf("   %d  %.6f rozdil %.6f%n", n, s, Math.abs(s - minule));
            if (Math.abs(s - minule) < eps) return;
            if (f.applyAsDouble(a) * f.applyAsDouble(s) <= 0) b = s; else a = s;
            minule = s;
        }
    }
    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.ROOT);
        System.out.println("Horner");
        for (double x : new double[] { 2, -2 }) System.out.println(" " + x + " " + Arrays.toString(horner(x, -3, 5, -11, 4, -2, 0)));
        System.out.println(" opacne poradi v 2: " + horner(2, 0, -2, 4, -11, 5, -3)[5]);
        System.out.println(" " + Arrays.toString(horner(2, 3, 2, -2, 5)) + Arrays.toString(horner(3, 5, -3, 2, 7, -1, 2)));
        for (int x = -3; x <= 3; x++) System.out.println(" x^3-4x+1 v " + x + ": " + Arrays.toString(horner(x, 1, 0, -4, 1)));
        System.out.println(" derivace v 2: " + Arrays.toString(horner(2, 1, 2, 0)) + " zapomenuta nula: " + Arrays.toString(horner(2, 1, -4, 1)));
        System.out.println(" 2x^3-6x^2+2x-1 v -3: " + Arrays.toString(horner(-3, 2, -6, 2, -1)));

        DoubleUnaryOperator f = x -> Math.pow(2, x) + 4 * x - 3, df = x -> Math.pow(2, x) * Math.log(2) + 4;
        DoubleUnaryOperator g = x -> 2 * x + 4 * x - 3, dg = x -> 6;
        System.out.println("Pisemka: start, 2^x podle rozdilu, podle |f|, linearni podle rozdilu, podle |f|");
        for (double s : new double[] { 4, 88, 500, -500, -40, 4.88 })
            System.out.printf(" %6.2f %.0f %.0f %.0f %.0f  koren %.6f a %.6f%n", s, newton(f, df, s, 1e-4, false, false)[1], newton(f, df, s, 1e-4, true, false)[1],
                newton(g, dg, s, 1e-4, false, false)[1], newton(g, dg, s, 1e-4, true, false)[1], newton(f, df, s, 1e-4, false, false)[0], newton(g, dg, s, 1e-4, false, false)[0]);
        System.out.println(" start 4:"); newton(f, df, 4, 1e-4, false, true);
        System.out.println(" start -40:"); newton(f, df, -40, 1e-4, false, true);
        System.out.println(" start 1:"); newton(f, df, 1, 1e-4, false, true);
        System.out.println(" start 0: " + newton(f, df, 0, 1e-4, false, false)[1]);
        System.out.println(" krok pro velke x: " + 1 / Math.log(2) + ", 2^2000 = " + Math.pow(2, 2000) + ", krok " + f.applyAsDouble(2000) / df.applyAsDouble(2000) + ", 1023: " + newton(f, df, 1020, 1e-4, false, false)[1] + ", 2000: " + newton(f, df, 2000, 1e-4, false, false)[1]);

        System.out.println("Rucni priklad x^3-4x+1");
        DoubleUnaryOperator p = x -> x * x * x - 4 * x + 1, dp = x -> 3 * x * x - 4;
        newton(p, dp, 2, 1e-4, false, true);
        double a = 1, b = 2;
        for (int i = 1; i <= 4; i++) { double s = (a + b) / 2; System.out.printf("   %d  %.4f %.4f %.4f %.4f%n", i, a, b, s, p.applyAsDouble(s)); if (p.applyAsDouble(a) * p.applyAsDouble(s) < 0) b = s; else a = s; }
        System.out.println("   zbyva " + a + " az " + b);
        System.out.printf("   ostatni koreny %.6f %.6f%n", newton(p, dp, -3, 1e-9, false, false)[0], newton(p, dp, 0, 1e-9, false, false)[0]);

        System.out.println("Pocty puleni pro delku 1 a 5:");
        for (double eps : new double[] { 0.1, 0.01, 0.001, 0.0001, 0.000001 })
            System.out.println(" " + eps + ": " + puleni(f, 0, 1, eps) + " vzorec " + (int) Math.ceil(Math.log(1 / eps) / Math.log(2)) + "; delka 5: " + (int) Math.ceil(Math.log(5 / eps) / Math.log(2)));
        System.out.println(" delka 4, 0.001: " + puleni(f, -2, 2, 0.001) + ", log2(10) = " + Math.log(10) / Math.log(2));

        System.out.println("Selhani Newtona");
        DoubleUnaryOperator c = x -> x * x * x - 2 * x + 2, dc = x -> 3 * x * x - 2;
        double x = 0; for (int i = 0; i < 4; i++) { double d = x - c.applyAsDouble(x) / dc.applyAsDouble(x); System.out.print(" " + x + "->" + d); x = d; }
        System.out.println();
        DoubleUnaryOperator e = t -> Math.exp(t) - 2 * t - 2, de = t -> Math.exp(t) - 2;
        for (double s : new double[] { 2, 1, 0.7, 0.69 }) { double[] r = newton(e, de, s, 1e-4, false, false); System.out.printf(" e^x-2x-2 start %.2f: prvni %.3f, koren %.6f, pruchodu %.0f%n", s, s - e.applyAsDouble(s) / de.applyAsDouble(s), r[0], r[1]); }
        System.out.println(" x^2-2 start 0: " + (0 - (0.0 * 0 - 2) / (2 * 0.0)) + ", dalsi " + (Double.POSITIVE_INFINITY - Double.POSITIVE_INFINITY / Double.POSITIVE_INFINITY));
        System.out.println(" x^2-2 start -8: " + newton(t -> t * t - 2, t -> 2 * t, -8, 1e-6, false, false)[0] + " pruchodu " + newton(t -> t * t - 2, t -> 2 * t, 8, 1e-6, false, false)[1]);
        System.out.println(" dvojnasobny koren (x-1)^2 od 2:"); newton(t -> (t - 1) * (t - 1), t -> 2 * (t - 1), 2, 0.05, false, true);

        System.out.println("Regula falsi pro x^10-1 na <0; 1,3>");
        regula(t -> Math.pow(t, 10) - 1, 0, 1.3, 1e-4);
        System.out.println("   puleni: " + puleni(t -> Math.pow(t, 10) - 1, 0, 1.3, 1e-4));

        System.out.println("Presnost double");
        System.out.println(" ulp(0.4) " + Math.ulp(0.4) + ", ulp(1e12) " + Math.ulp(1e12) + ", (1.09-1)^4 = " + Math.pow(0.09, 4));
        System.out.println(" puleni s presnosti 1e-20 po 5000 krocich: " + puleni(f, 0, 1, 1e-20) + ", s 1e-15: " + puleni(f, 0, 1, 1e-15));
        System.out.println(" koren 0.41636: f = " + f.applyAsDouble(0.41636) + ", f(0.4163) " + f.applyAsDouble(0.4163) + ", f(0.4164) " + f.applyAsDouble(0.4164));
        System.out.println(" new BigDecimal(0.1) = " + new BigDecimal(0.1));
        BigDecimal dva = BigDecimal.valueOf(2), y = BigDecimal.ONE; MathContext mc = new MathContext(60);
        BigDecimal presne = dva.sqrt(mc);
        for (int i = 1; i <= 5; i++) { y = y.add(dva.divide(y, mc), mc).divide(dva, mc); System.out.println(" odmocnina 2, krok " + i + ": " + y.round(new MathContext(16)) + " chyba " + y.subtract(presne).abs().round(new MathContext(2))); }

        System.out.println("Pocet nasobeni pro stupen 5: umocnovani od nuly " + 5 * 6 / 2 + ", s pamatovanou mocninou " + (2 * 5 - 1) + ", Horner " + 5);
        double pi = 0; int n = 1000; for (int i = 0; i < n; i++) { double t = (i + 0.5) / n * 2; pi += t * t * 2.0 / n; }
        System.out.println("Integral x^2 na <0; 2>: obdelniky n=4 " + obd(4) + ", n=1000 " + pi + ", presne " + 8 / 3.0);
        java.util.Random r = new java.util.Random(1); int pod = 0; for (int i = 0; i < 100000; i++) { double t = r.nextDouble() * 2, v = r.nextDouble() * 4; if (v < t * t) pod++; }
        System.out.println("Monte Carlo 100000 bodu: " + pod / 100000.0 * 8);
        double z = 3; StringBuilder sb = new StringBuilder(); for (int i = 0; i < 6; i++) { sb.append(z).append(' '); z = -2 * z + 3; } System.out.println("novy = -2*stary+3: " + sb);
        System.out.println("Obmeny rovnic (Newton, 0.0001)");
        String[] jm = { "x^3+x-1 od 1", "cos x - x od 1", "e^x-3x od 0", "e^x-3x od 2", "ln x+x-2 od 1", "x^2-10 od 4" };
        DoubleUnaryOperator[] fo = { t -> t * t * t + t - 1, t -> Math.cos(t) - t, t -> Math.exp(t) - 3 * t, t -> Math.exp(t) - 3 * t, t -> Math.log(t) + t - 2, t -> t * t - 10 };
        DoubleUnaryOperator[] dfo = { t -> 3 * t * t + 1, t -> -Math.sin(t) - 1, t -> Math.exp(t) - 3, t -> Math.exp(t) - 3, t -> 1 / t + 1, t -> 2 * t };
        double[] st = { 1, 1, 0, 2, 1, 4 };
        for (int i = 0; i < jm.length; i++) { double[] w = newton(fo[i], dfo[i], st[i], 1e-4, false, false); System.out.printf(" %s: %.6f pruchodu %.0f%n", jm[i], w[0], w[1]); }
        System.out.printf(" e^x-3x v 0, 1, 2: %.2f %.2f %.2f; ln x+x-2 v 1, 2: %.2f %.2f%n", fo[2].applyAsDouble(0), fo[2].applyAsDouble(1), fo[2].applyAsDouble(2), fo[4].applyAsDouble(1), fo[4].applyAsDouble(2));

        System.out.println("Caste chyby");
        DoubleUnaryOperator spatna = t -> t * Math.pow(2, t - 1) + 4;
        for (double s : new double[] { 4, 88 }) System.out.println(" spatna derivace, start " + s + ": " + Arrays.toString(newton(f, spatna, s, 1e-4, false, false)));
        double bez = 4 - f.applyAsDouble(4) / df.applyAsDouble(4);
        System.out.println(" bez Math.abs od 4: rozdil " + (bez - 4) + " < 0.0001, vrati " + bez);
        System.out.println(" 2 ^ 3 = " + (2 ^ 3) + ", (0 + 1) / 2 = " + (0 + 1) / 2);
        System.out.println(" float: " + (2f / 3) + ", double: " + 2.0 / 3);
        System.out.println(" 1/x puleni od -1 do 1.5: " + pul(t -> 1 / t, -1, 1.5));

        System.out.println("Doplnujici");
        for (double h : new double[] { 0.1, 1e-3, 1e-5, 1e-15 }) System.out.println(" derivace v 1, h = " + h + ": " + (f.applyAsDouble(1 + h) - f.applyAsDouble(1 - h)) / (2 * h) + " presne " + df.applyAsDouble(1));
        double B = 1e8, D = Math.sqrt(B * B - 4);
        System.out.println(" x^2 - 10^8 x + 1: vzorec " + (B - D) / 2 + ", pres soucin " + 1 / ((B + D) / 2) + ", vetsi " + (B + D) / 2);
        System.out.println(" 0.1 dvojkove: " + dvojkove(0.1, 20) + ", 0.625: " + dvojkove(0.625, 20));
    }
    static double pul(DoubleUnaryOperator f, double a, double b) { while (b - a > 1e-4) { double s = (a + b) / 2; if (f.applyAsDouble(a) * f.applyAsDouble(s) <= 0) b = s; else a = s; } System.out.print(" f(vysledku) = " + f.applyAsDouble((a + b) / 2)); return (a + b) / 2; }
    static String dvojkove(double x, int mist) { StringBuilder s = new StringBuilder("0."); for (int i = 0; i < mist && x > 0; i++) { x *= 2; if (x >= 1) { s.append(1); x -= 1; } else s.append(0); } return s.toString(); }
    static double obd(int n) { double h = 2.0 / n, s = 0; for (int i = 0; i < n; i++) { double t = (i + 0.5) * h; s += t * t * h; } return s; }
}
