public class Pretizeni {
    static int secti(int a, int b) {
        return a + b;
    }

    static double secti(double a, double b) {
        return a + b;
    }

    static int secti(int a, int b, int c) {
        return secti(a, b) + c;
    }

    static int sectiVse(int... cisla) {
        int soucet = 0;
        for (int c : cisla) {
            soucet += c;
        }
        return soucet;
    }

    public static void main(String[] args) {
        System.out.println(secti(5, 2));
        System.out.println(secti(5, 2.0));
        System.out.println(secti(5, 2, 1));
        System.out.println(sectiVse(5, 6, 8, 12));
        System.out.println(sectiVse());
    }
}
