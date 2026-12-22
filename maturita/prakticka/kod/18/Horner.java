import java.util.Arrays;

public class Horner {
    /** Hodnota polynomu v bodě x0, koeficienty jdou od nejvyšší mocniny. */
    static double hodnota(double[] a, double x0) {
        double s = a[0];
        for (int i = 1; i < a.length; i++) {
            s = s * x0 + a[i];
        }
        return s;
    }

    /** Třetí řádek schématu: koeficienty podílu, na konci zbytek. */
    static double[] tretiRadek(double[] a, double x0) {
        double[] b = new double[a.length];
        b[0] = a[0];
        for (int i = 1; i < a.length; i++) {
            b[i] = b[i - 1] * x0 + a[i];
        }
        return b;
    }

    public static void main(String[] args) {
        double[] p = { 2, -6, 2, -1 };          // 2x^3 - 6x^2 + 2x - 1
        System.out.println(hodnota(p, 3) + "  " + Arrays.toString(tretiRadek(p, 3)));

        double[] q = { 1, -6, 11, -6 };         // x^3 - 6x^2 + 11x - 6
        System.out.println(hodnota(q, 1) + "  " + Arrays.toString(tretiRadek(q, 1)));
    }
}
