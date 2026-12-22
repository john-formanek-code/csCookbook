public class Fibonacci {
    static long volani;

    static long rekurzivne(int n) {
        volani++;
        if (n <= 1) return n;
        return rekurzivne(n - 1) + rekurzivne(n - 2);
    }

    static long sPameti(int n, long[] pamet) {
        volani++;
        if (n <= 1) return n;
        if (pamet[n] == 0) {                                   // ještě to neznám
            pamet[n] = sPameti(n - 1, pamet) + sPameti(n - 2, pamet);
        }
        return pamet[n];
    }

    static long tabulkou(int n) {
        long[] f = new long[n + 2];
        f[1] = 1;
        for (int i = 2; i <= n; i++) {
            f[i] = f[i - 1] + f[i - 2];
        }
        return f[n];
    }

    public static void main(String[] args) {
        System.out.printf("%4s %12s %14s %12s%n", "n", "F(n)", "volání holá", "s pamětí");
        for (int n : new int[] { 5, 10, 20, 30, 40 }) {
            volani = 0;
            long f = rekurzivne(n);
            long hola = volani;
            volani = 0;
            sPameti(n, new long[n + 1]);
            System.out.printf("%4d %12d %14d %12d%n", n, f, hola, volani);
            if (f != tabulkou(n)) System.out.println("nesouhlasí");
        }
    }
}
