import java.util.Locale;

public class Newton {
    static final double PRESNOST = 0.0001;
    static final int MAX_PRUCHODU = 1000;
    static int pocet;                           // kolik průchodů bylo potřeba

    static double f(double x)  { return Math.pow(2, x) + 4 * x - 3; }
    static double df(double x) { return Math.pow(2, x) * Math.log(2) + 4; }

    static double koren(double x) {
        for (int pruchod = 1; pruchod <= MAX_PRUCHODU; pruchod++) {
            double dalsi = x - f(x) / df(x);
            if (Math.abs(dalsi - x) < PRESNOST) {
                pocet = pruchod;
                return dalsi;
            }
            x = dalsi;
        }
        throw new ArithmeticException("Kořen se nenašel, zkus jiný start.");
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("cs"));
        for (double start : new double[] { 4, 88, 500, -500, -40 }) {
            double x = koren(start);
            System.out.printf("start %4.0f: %3d průchodů, x = %.6f, f(x) = %.1e%n",
                    start, pocet, x, f(x));
        }
    }
}
