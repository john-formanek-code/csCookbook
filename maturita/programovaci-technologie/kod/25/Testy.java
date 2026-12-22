public class Testy {
    static boolean hrubaSila(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;       // našel se dělitel
        }
        return true;                            // nedělil žádný
    }

    static boolean jePrvocislo(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;          // sudá: jen dvojka
        for (int i = 3; i <= n / i; i += 2) {   // i * i <= n bez přetečení
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        for (int n : new int[] { 0, 1, 2, 4, 9, 49, 91, 97 }) {
            System.out.println(n + " " + hrubaSila(n) + " " + jePrvocislo(n));
        }
    }
}
