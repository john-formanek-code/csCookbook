import java.util.Locale;

public class Secny {
    static final double PRESNOST = 0.0001;
    static final int MAX_PRUCHODU = 1000;

    static double f(double x) { return Math.pow(2, x) + 4 * x - 3; }

    static double secny(double x0, double x1) {
        for (int pruchod = 1; pruchod <= MAX_PRUCHODU; pruchod++) {
            double x2 = x1 - f(x1) * (x1 - x0) / (f(x1) - f(x0));
            System.out.printf("%d  %.6f  %9.6f%n", pruchod, x2, f(x2));
            if (Math.abs(x2 - x1) < PRESNOST) return x2;
            x0 = x1;                            // nejstarší bod se zahodí
            x1 = x2;
        }
        throw new ArithmeticException("Kořen se nenašel.");
    }

    static double regulaFalsi(double a, double b) {
        double minule = a;
        for (int pruchod = 1; pruchod <= MAX_PRUCHODU; pruchod++) {
            double s = a - f(a) * (b - a) / (f(b) - f(a));
            System.out.printf("%d  %.6f  %9.6f%n", pruchod, s, f(s));
            if (Math.abs(s - minule) < PRESNOST) return s;
            if (f(a) * f(s) <= 0) b = s;        // kořen zůstává mezi a a b
            else a = s;
            minule = s;
        }
        throw new ArithmeticException("Kořen se nenašel.");
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("cs"));
        System.out.println("metoda sečen");
        secny(0, 1);
        System.out.println("regula falsi");
        regulaFalsi(0, 1);
    }
}
