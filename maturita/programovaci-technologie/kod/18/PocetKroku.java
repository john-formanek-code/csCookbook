public class PocetKroku {
    static int jedenCyklus(int n) {
        int kroky = 0;
        for (int i = 0; i < n; i++) kroky++;
        return kroky;
    }

    static int trojuhelnik(int n) {
        int kroky = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) kroky++;
        }
        return kroky;
    }

    static int puleni(int n) {
        int kroky = 0;
        while (n > 1) {
            n = n / 2;
            kroky++;
        }
        return kroky;
    }

    public static void main(String[] args) {
        System.out.printf("%8s %8s %14s %8s%n", "n", "cyklus", "dva cykly", "půlení");
        for (int n : new int[] { 8, 16, 1024, 2048 }) {
            System.out.printf("%8d %8d %14d %8d%n", n, jedenCyklus(n), trojuhelnik(n), puleni(n));
        }
    }
}
