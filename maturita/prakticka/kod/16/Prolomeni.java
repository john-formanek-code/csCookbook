public class Prolomeni {
    static int[] cetnosti(String text) {
        int[] pocet = new int[26];
        for (char c : text.toUpperCase().toCharArray()) {
            if (c >= 'A' && c <= 'Z') pocet[c - 'A']++;
        }
        return pocet;
    }

    static int nejcastejsi(int[] pocet) {
        int nej = 0;
        for (int i = 1; i < 26; i++) {
            if (pocet[i] > pocet[nej]) nej = i;
        }
        return nej;
    }

    public static void main(String[] args) {
        String sifra = "ZYHG QL C WHYRB";
        for (int k = 1; k < 26; k++) {          // hrubá síla: všech 25 posunů
            System.out.printf("%2d %s%n", k, Caesar.desifruj(sifra, k));
        }

        String delsi = "FO CDBONE YNZYVONXO CO COTNOWO E CDKBORY WVIXK";
        int nej = nejcastejsi(cetnosti(delsi));
        int k = Math.floorMod(nej - ('E' - 'A'), 26);   // předpoklad: nejčastější je E
        System.out.println((char) (nej + 'A') + " " + cetnosti(delsi)[nej] + "x, posun " + k);
        System.out.println(Caesar.desifruj(delsi, k));
    }
}
