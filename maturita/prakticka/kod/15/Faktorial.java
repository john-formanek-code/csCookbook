public class Faktorial {
    static int faktorial(int n) {
        if (n <= 1) return 1;              // ukončovací podmínka
        return n * faktorial(n - 1);       // menší zadání
    }

    static int faktorialCyklem(int n) {
        int vysledek = 1;
        for (int i = 2; i <= n; i++) {
            vysledek = vysledek * i;
        }
        return vysledek;
    }

    static int sVypisem(int n, String odsazeni) {
        System.out.println(odsazeni + "volám faktorial(" + n + ")");
        int vysledek = n <= 1 ? 1 : n * sVypisem(n - 1, odsazeni + "  ");
        System.out.println(odsazeni + "vracím " + vysledek);
        return vysledek;
    }

    public static void main(String[] args) {
        sVypisem(4, "");
        System.out.println("10! = " + faktorial(10) + ", cyklem " + faktorialCyklem(10));
        System.out.println("12! = " + faktorial(12));
        System.out.println("13! = " + faktorial(13) + "  (přetekl int)");
    }
}
