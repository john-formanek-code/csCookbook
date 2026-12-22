import java.util.Locale;

public class Pisemka {
    static double f(double x)  { return Math.pow(2, x) + 4 * x - 3; }
    static double df(double x) { return Math.pow(2, x) * Math.log(2) + 4; }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("cs"));
        for (double start : new double[] { 4, 88, 500, -500, -40 }) {
            double x = start, rozdil;
            int pruchodu = 0;
            do {
                double dalsi = x - f(x) / df(x);
                rozdil = Math.abs(dalsi - x);
                x = dalsi;
                pruchodu++;
            } while (rozdil >= 0.0001 && pruchodu < 1000);
            System.out.printf("start %4.0f: %3d průchodů, kořen %.4f%n", start, pruchodu, x);
        }
    }
}
