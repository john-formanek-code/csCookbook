import java.util.Locale;

public class Puleni {
    static final double PRESNOST = 0.0001;

    static double f(double x) { return Math.pow(2, x) + 4 * x - 3; }

    static double koren(double a, double b) {
        if (f(a) * f(b) > 0) {
            throw new IllegalArgumentException("Na krajích je stejné znaménko.");
        }
        int pruchod = 0;
        while (b - a > PRESNOST) {
            double s = (a + b) / 2;
            pruchod++;
            System.out.printf("%2d  %.6f  %.6f  %.6f  %9.6f%n", pruchod, a, b, s, f(s));
            if (f(a) * f(s) <= 0) b = s;        // znaménko se mění vlevo
            else a = s;                         // znaménko se mění vpravo
        }
        return (a + b) / 2;
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("cs"));
        System.out.printf("kořen %.4f%n", koren(0, 1));
    }
}
