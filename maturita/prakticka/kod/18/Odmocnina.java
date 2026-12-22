import java.util.Locale;

public class Odmocnina {
    static final double EPSILON = 0.000001;

    static double f(double x)  { return x * x - 2; }
    static double df(double x) { return 2 * x; }

    static double newton(double x0) {
        double x1 = x0 - f(x0) / df(x0);
        while (Math.abs(x1 - x0) >= EPSILON) {
            System.out.printf("%.8f%n", x1);
            x0 = x1;
            x1 = x0 - f(x0) / df(x0);
        }
        return x1;
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("cs"));
        System.out.printf("výsledek %.8f, Math.sqrt %.8f%n", newton(8), Math.sqrt(2));
    }
}
