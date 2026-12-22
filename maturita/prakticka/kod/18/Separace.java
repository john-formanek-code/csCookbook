public class Separace {
    static double f(double x) { return x * x * x - 4 * x + 1; }

    /** Vypíše úseky, na jejichž krajích má funkce opačné znaménko. */
    static void hledej(double od, int pocetKroku, double krok) {
        for (int i = 0; i < pocetKroku; i++) {
            double a = od + i * krok;           // ne a += krok, chyba by se sčítala
            double b = a + krok;
            if (f(a) == 0) {
                System.out.println("kořen přesně v " + a);
            } else if (f(a) * f(b) < 0) {
                System.out.println("kořen mezi " + a + " a " + b);
            }
        }
    }

    public static void main(String[] args) {
        hledej(-3, 6, 1);
    }
}
