import java.util.Arrays;

public class Mince {
    static int hladove(int castka, int[] hodnoty) {     // hodnoty sestupně
        int kusu = 0;
        for (int hodnota : hodnoty) {
            kusu += castka / hodnota;
            castka = castka % hodnota;
        }
        return kusu;
    }

    static int[] nejmenePocty(int castka, int[] hodnoty) {
        int[] pocet = new int[castka + 1];              // pocet[0] = 0
        for (int c = 1; c <= castka; c++) {
            pocet[c] = castka + 1;                      // zatím nejde složit
            for (int hodnota : hodnoty) {
                if (hodnota <= c && pocet[c - hodnota] + 1 < pocet[c]) {
                    pocet[c] = pocet[c - hodnota] + 1;
                }
            }
        }
        return pocet;
    }

    public static void main(String[] args) {
        int[] podivne = { 4, 3, 1 };
        System.out.println("hladově 6 = " + hladove(6, podivne) + " kusy");
        System.out.println("tabulka   = " + Arrays.toString(nejmenePocty(6, podivne)));

        int[] ceske = { 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 };
        System.out.println("hladově 1238 Kč = " + hladove(1238, ceske) + " kusů");
        int[] nejmene = nejmenePocty(20000, ceske);
        int chyb = 0;
        for (int c = 1; c <= 20000; c++) {
            if (hladove(c, ceske) != nejmene[c]) chyb++;
        }
        System.out.println("české hodnoty, částky 1 až 20000: hladový postup horší v " + chyb + " případech");
    }
}
