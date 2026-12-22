public class Pretizeni {
    static int soucet(int a, int b) {
        return a + b;
    }

    static double soucet(double a, double b) {
        return a + b;
    }

    static int soucet(int a, int b, int c) {
        return soucet(a, b) + c;
    }

    public static void main(String[] args) {
        System.out.println(soucet(5, 2));
        System.out.println(soucet(5, 2.0));
        System.out.println(soucet(5, 2, 1));
        System.out.println(soucet('A', 1));
    }
}
