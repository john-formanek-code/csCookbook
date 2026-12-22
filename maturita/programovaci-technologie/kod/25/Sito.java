public class Sito {
    static boolean[] sito(int n) {
        boolean[] skrtnute = new boolean[n + 1];    // na začátku samé false
        for (int i = 2; i * i <= n; i++) {
            if (skrtnute[i]) continue;              // složené, násobky už jsou škrtnuté
            for (int j = i * i; j <= n; j += i) {
                skrtnute[j] = true;
            }
        }
        return skrtnute;
    }

    public static void main(String[] args) {
        boolean[] skrtnute = sito(50);
        for (int i = 2; i <= 50; i++) {
            if (!skrtnute[i]) System.out.print(i + " ");
        }
        System.out.println();
    }
}
