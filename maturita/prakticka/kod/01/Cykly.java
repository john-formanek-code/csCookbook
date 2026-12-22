public class Cykly {
    static double prumer(double[] cisla) {
        int n = cisla.length;
        double soucet = 0;                  // sčítač začíná na nule
        for (int i = 1; i <= n; i++) {      // I = 1, N, 1
            double x = cisla[i - 1];        // Čti X
            soucet = soucet + x;
        }
        return soucet / n;                  // až za cyklem
    }

    static int maximum(int[] pole) {
        int max = pole[0];
        for (int i = 1; i <= pole.length - 1; i++) {
            if (pole[i] > max) {
                max = pole[i];
            }
        }
        return max;
    }

    static int cifernySoucet(int c) {
        c = Math.abs(c);
        int soucet = 0;
        while (c > 0) {
            soucet = soucet + c % 10;       // přičti poslední číslici
            c = c / 10;                     // a zahoď ji
        }
        return soucet;
    }

    static long faktorial(int n) {
        long f = 1;                         // součin začíná na jedničce
        for (int i = 2; i <= n; i++) {
            f = f * i;
        }
        return f;
    }

    public static void main(String[] args) {
        System.out.println("průměr 3, 8, 5, 6: " + prumer(new double[] { 3, 8, 5, 6 }));
        System.out.println("maximum: " + maximum(new int[] { -7, -3, -9, -2, -12 }));
        for (int c : new int[] { 4825, 7, 0, -4825, 1000 }) {
            System.out.println("ciferný součet " + c + ": " + cifernySoucet(c));
        }
        for (int n : new int[] { 0, 1, 5, 10, 12, 13, 20 }) {
            System.out.println(n + "! = " + faktorial(n));
        }
    }
}
