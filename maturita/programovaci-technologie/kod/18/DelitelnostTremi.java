public class DelitelnostTremi {
    // řádek = stav (zbytek po dělení 3), sloupec = přečtený bit
    static final int[][] PRECHOD = {
        { 0, 1 },
        { 2, 0 },
        { 1, 2 }
    };

    static int zbytek(String bity) {
        int stav = 0;
        for (int i = 0; i < bity.length(); i++) {
            stav = PRECHOD[stav][bity.charAt(i) - '0'];
        }
        return stav;
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 1000; n++) {          // kontrola proti operátoru %
            if (zbytek(Integer.toBinaryString(n)) != n % 3) {
                System.out.println("nesouhlasí " + n);
            }
        }
        System.out.println("110  -> " + zbytek("110"));
        System.out.println("1101 -> " + zbytek("1101"));
    }
}
