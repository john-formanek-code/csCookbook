public class Vetveni {
    static double sleva(double cena, int dni) {
        double sleva;
        if (dni <= 5) {
            sleva = 0.4 * cena;
        } else if (dni <= 10) {
            sleva = 0.2 * cena;
        } else {
            sleva = 0;
        }
        return sleva;
    }

    static String delitelnost(int a, int d) {
        if (d == 0) {
            return "nulou dělit nelze";
        }
        return a % d == 0 ? "je dělitelné" : "není dělitelné";
    }

    public static void main(String[] args) {
        for (int dni : new int[] { 4, 5, 6, 10, 11 }) {
            System.out.printf("%2d dní: sleva %.2f Kč%n", dni, sleva(10, dni));
        }
        System.out.println("12 a 4: " + delitelnost(12, 4));
        System.out.println("12 a 5: " + delitelnost(12, 5));
        System.out.println("12 a 0: " + delitelnost(12, 0));
        System.out.println("0 a 5: " + delitelnost(0, 5));
    }
}
