public class Puleni {
    static final double PRESNOST = 0.0001;

    static double f(double x) { return x * x - 2; }

    static double koren(double a, double b) {
        if (f(a) * f(b) > 0) {
            throw new IllegalArgumentException("Na krajích je stejné znaménko.");
        }
        while (b - a > PRESNOST) {
            double s = (a + b) / 2;
            if (f(a) * f(s) <= 0) b = s;    // znaménko se mění vlevo
            else a = s;                     // znaménko se mění vpravo
        }
        return (a + b) / 2;
    }

    public static void main(String[] args) {
        System.out.println(Math.round(koren(1, 2) * 10_000) / 10_000.0);
    }
}
