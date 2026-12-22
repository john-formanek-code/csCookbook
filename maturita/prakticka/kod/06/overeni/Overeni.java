import java.util.*;

/** Kontrolní přepis funkcí z kapitoly VBA do Javy: výsledky a tabulky krokování. */
public class Overeni {
    static long cs(long n, boolean v) {
        long s = 0; n = Math.abs(n); int k = 0;
        while (n > 0) {
            long c = n % 10; s += c; n /= 10;
            if (v) System.out.println("  pruchod " + ++k + ": cislice " + c + ", soucet " + s + ", n " + n);
        }
        return s;
    }
    static boolean prv(long n) {
        if (n < 2) return false;
        for (long d = 2; d <= (long) Math.sqrt(n); d++) if (n % d == 0) return false;
        return true;
    }
    static boolean prvNaivne(long n) {
        int p = 0; for (long d = 1; d <= n; d++) if (n % d == 0) p++;
        return p == 2;
    }
    public static void main(String[] a) {
        System.out.println("ciferny soucet 5273:"); System.out.println("  = " + cs(5273, true));
        boolean ok = true; for (int i = -5; i < 3000; i++) if (prv(i) != prvNaivne(i)) ok = false;
        System.out.println("prvocisla do 3000 souhlasi: " + ok);
        for (int n : new int[]{91, 97}) {
            StringBuilder b = new StringBuilder("zbytky " + n + ":");
            for (int d = 2; d <= (int) Math.sqrt(n); d++) { b.append(" ").append(d).append("->").append(n % d); if (n % d == 0) break; }
            System.out.println(b);
        }
        System.out.printf(Locale.US, "DPH 3 x 249.90, 21 %%: %.4f%n", 3 * 249.90 * 1.21);
        double D = 25 - 24; System.out.println("kvadraticka 1 -5 6: D=" + D + " x1=" + (5 + Math.sqrt(D)) / 2 + " x2=" + (5 - Math.sqrt(D)) / 2);
        System.out.println("kvadraticka 1 2 5: D=" + (4 - 20) + ", 1 -4 4: D=" + (16 - 16));
        System.out.println("Integer: 200^2-4*1*(-3)=" + (200 * 200 + 12) + " > " + Short.MAX_VALUE);
        System.out.println("1000 dni: " + 1000 / 365 + " r " + 1000 % 365 / 7 + " t " + 1000 % 365 % 7 + " d, zbytek " + 1000 % 365);
        System.out.println("7384 s: " + 7384 / 3600 + " h " + 7384 % 3600 / 60 + " min " + 7384 % 60 + " s");
        int[] p = {5, 2, 8, 1, 4};
        for (int i = p.length - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) if (p[j] > p[j + 1]) { int t = p[j]; p[j] = p[j + 1]; p[j + 1] = t; }
            System.out.println("bubble po pruchodu: " + Arrays.toString(p));
        }
        int[][] m = {{1, 2, 0}, {3, -1, 4}}, n = {{2, 1}, {0, 5}, {1, -2}}; int[][] c = new int[2][2];
        for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) for (int k = 0; k < 3; k++) c[i][j] += m[i][k] * n[k][j];
        System.out.println("soucin matic: " + Arrays.deepToString(c));
        String v = "VBA není Java"; int poc = 0; for (char z : v.toLowerCase().toCharArray()) if (z == 'a') poc++;
        System.out.println("znak a: " + poc + " z " + v.length());
        for (int cislo : new int[]{8, 9, 11, 20}) { // Case Is > 8 And Cislo < 11: And pocita po bitech, True = -1
            int mez = 8 & (cislo < 11 ? -1 : 0);
            System.out.println("Case Is > (8 And " + cislo + " < 11) = Is > " + mez + ": " + (cislo > mez));
        }
        System.out.println("komplexni (2+3i)^2 = " + (4 - 9) + " + " + 2 * 2 * 3 + "i");
        System.out.println("RGB(255, 128, 0) = " + (255 + 256 * 128 + 65536 * 0));
        System.out.println("while <= 40 skonci na " + konec());
    }
    static int konec() { int p = 0; while (p <= 40) p++; return p; }
}
