public class Presnost {
    static final double EPSILON = 1e-9;

    static boolean rovno(double a, double b) {
        return Math.abs(a - b) < EPSILON;
    }

    public static void main(String[] args) {
        double soucet = 0;
        for (int i = 0; i < 10; i++) soucet += 0.1;

        System.out.println(0.1 + 0.2);
        System.out.println(0.1 + 0.2 == 0.3);
        System.out.println(rovno(0.1 + 0.2, 0.3));
        System.out.println(soucet);
        System.out.println(1 / 7 + " " + 1.0 / 7);
        System.out.println(1e16 + 1 - 1e16);
    }
}
