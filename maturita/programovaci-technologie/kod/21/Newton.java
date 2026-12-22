public class Newton {
    static final double PRESNOST = 0.0001;
    static final int MAX_PRUCHODU = 100;

    static double f(double x)  { return x * x - 2; }
    static double df(double x) { return 2 * x; }    // derivace

    static double koren(double x) {
        for (int i = 1; i <= MAX_PRUCHODU; i++) {
            double dalsi = x - f(x) / df(x);
            if (Math.abs(dalsi - x) < PRESNOST) return dalsi;
            x = dalsi;
        }
        throw new ArithmeticException("Kořen se nenašel, zkus jiný start.");
    }

    public static void main(String[] args) {
        System.out.println(Math.round(koren(2) * 10_000) / 10_000.0);
    }
}
