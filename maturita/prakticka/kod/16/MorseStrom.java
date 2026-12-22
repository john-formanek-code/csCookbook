public class MorseStrom {
    static final char[] STROM = new char[64];   // pozice 1 = kořen, nejdelší kód má 5 znaků

    static int pozice(String kod) {
        int p = 1;
        for (char c : kod.toCharArray()) {
            p = 2 * p;                          // tečka: doleva
            if (c == '-') p++;                  // čárka: doprava
        }
        return p;
    }

    static {                                    // strom se postaví ze stejné tabulky
        for (int i = 0; i < 26; i++) {
            STROM[pozice(Morse.PISMENA[i])] = (char) ('A' + i);
        }
        for (int d = 0; d <= 9; d++) {          // číslice mají pravidelný kód
            String kod = d <= 5 ? ".".repeat(d) + "-".repeat(5 - d)
                                : "-".repeat(d - 5) + ".".repeat(10 - d);
            STROM[pozice(kod)] = (char) ('0' + d);
        }
    }

    public static void main(String[] args) {
        for (String kod : new String[] { ".-", "....", "---", ".---", "..---", "-----" }) {
            int p = pozice(kod);
            System.out.printf("%-6s pozice %2d  znak %c%n", kod, p, STROM[p]);
        }
    }
}
