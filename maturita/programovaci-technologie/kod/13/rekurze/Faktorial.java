public class Faktorial {
    static int faktorial(int n) {
        if (n <= 1) return 1;               // ukončovací podmínka
        return n * faktorial(n - 1);        // menší zadání
    }

    static int faktorialCyklem(int n) {
        int vysledek = 1;
        for (int i = 2; i <= n; i++) {
            vysledek = vysledek * i;
        }
        return vysledek;
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 12; n++) {
            if (faktorial(n) != faktorialCyklem(n)) System.out.println("nesouhlasí " + n);
        }
        System.out.println(faktorial(4) + " " + faktorialCyklem(4));
    }
}
