public class Kratke {
    static int f(int n) {
        if (n == 0) return 0;
        return n + f(n - 1);
    }

    static int g(int n) {
        if (n == 0) return 1;
        return n * g(n - 1);
    }

    static int soucet(int[] p, int i) {
        if (i == p.length) return 0;
        return p[i] + soucet(p, i + 1);
    }

    static String otoc(String s) {
        if (s.isEmpty()) return "";
        return otoc(s.substring(1)) + s.charAt(0);
    }

    static void posloupnost() {
        int clen = 3;
        for (int i = 1; i <= 10; i++) {
            System.out.print(clen + " ");
            clen = -2 * clen + 3;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("f(4) = " + f(4) + ", g(4) = " + g(4));
        try {
            g(-1);
        } catch (StackOverflowError e) {
            System.out.println("g(-1): StackOverflowError");
        }
        System.out.println("soucet = " + soucet(new int[] {5, 2, 8}, 0) + ", otoc = " + otoc("abc"));
        posloupnost();
    }
}
