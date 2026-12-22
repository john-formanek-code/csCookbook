import java.util.Arrays;

public class Horner {
    /** Hodnota polynomu v bodě x0, koeficienty jdou od nejvyšší mocniny. */
    static double hodnota(double[] a, double x0) {
        double s = a[0];
        for (int i = 1; i < a.length; i++) {
            s = s * x0 + a[i];          // vynásob bodem, přičti další koeficient
        }
        return s;
    }

    /** Celý třetí řádek schématu: koeficienty podílu a na konci hodnota. */
    static double[] tretiRadek(double[] a, double x0) {
        double[] b = new double[a.length];
        b[0] = a[0];
        for (int i = 1; i < a.length; i++) {
            b[i] = b[i - 1] * x0 + a[i];
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println(hodnota(new double[] { 2, -6, 2, -1 }, 3));
        System.out.println(hodnota(new double[] { 3, 2, -2, 5 }, 2));
        System.out.println(Arrays.toString(tretiRadek(new double[] { 1, 0, -4, 1 }, -2)));
        System.out.println(Arrays.toString(tretiRadek(new double[] { 1, -6, 11, -6 }, 1)));
    }
}
