public class Prolomeni {
    static int odhadPosunu(String sifra) {
        int[] pocet = new int[26];
        for (char c : sifra.toCharArray()) {
            if (c >= 'A' && c <= 'Z') pocet[c - 'A']++;
        }
        int nej = 0;                            // index nejčastějšího písmene
        for (int i = 1; i < 26; i++) {
            if (pocet[i] > pocet[nej]) nej = i;
        }
        return Math.floorMod(nej - ('E' - 'A'), 26);   // předpoklad: je to zašifrované E
    }

    public static void main(String[] args) {
        String kratka = "ZYHG QL C WHYRB";
        for (int k = 1; k < 26; k++) {          // hrubá síla: všech 25 posunů
            System.out.printf("%2d %s%n", k, Caesar.desifruj(kratka, k));
        }
        String delsi = "FO CDBONE YNZYVONXO CO COTNOWO E CDKBORY WVIXK";
        int k = odhadPosunu(delsi);
        System.out.println("posun " + k + ": " + Caesar.desifruj(delsi, k));
        System.out.println("krátká šifra podle četností: posun " + odhadPosunu(kratka));
    }
}
