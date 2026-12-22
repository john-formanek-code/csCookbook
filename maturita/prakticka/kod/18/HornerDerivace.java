import java.util.Locale;

public class HornerDerivace {
    static double[] a = { 1, 0, -4, 1 };        // x^3 - 4x + 1

    /** Jeden krok Newtonovy metody pro polynom z pole a. */
    static double krok(double x) {
        double hodnota = a[0];
        double derivace = 0;
        for (int i = 1; i < a.length; i++) {
            derivace = derivace * x + hodnota;  // druhé použití schématu
            hodnota = hodnota * x + a[i];       // první použití schématu
        }
        System.out.printf("%.6f  f = %9.6f  f' = %.6f%n", x, hodnota, derivace);
        return x - hodnota / derivace;
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("cs"));
        double x = 2;
        for (int i = 1; i <= 4; i++) x = krok(x);
        System.out.printf("%.6f%n", x);
    }
}
