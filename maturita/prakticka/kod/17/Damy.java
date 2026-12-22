public class Damy {
    static final int N = 4;
    static int[] sloupec = new int[N];      // sloupec[r] = kde stojí dáma na řádku r
    static int pocet = 0;

    static void bt(int radek) {
        if (radek == N) {                   // všechny řádky obsazené = řešení
            pocet++;
            for (int s : sloupec) {
                System.out.print((s + 1) + " ");
            }
            System.out.println();
            return;
        }
        for (int s = 0; s < N; s++) {
            sloupec[radek] = s;             // zkus
            if (test(radek)) {
                bt(radek + 1);              // vyhovuje: jdi o řádek dál
            }
        }                                   // došly sloupce: návrat o řádek zpět
    }

    static boolean test(int radek) {        // ohrožuje novou dámu některá předchozí?
        for (int r = 0; r < radek; r++) {
            if (sloupec[r] == sloupec[radek]
                    || Math.abs(sloupec[r] - sloupec[radek]) == radek - r) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        bt(0);
        System.out.println("počet řešení " + pocet);
    }
}
