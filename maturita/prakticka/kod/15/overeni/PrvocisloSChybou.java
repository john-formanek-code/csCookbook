public class PrvocisloSChybou {
    /** Stejná chyba jako v dochované sbírce Numbers: ostrá nerovnost u odmocniny. */
    static boolean jePrvocislo(int n) {
        if (n <= 1) return false;
        for (int d = 2; d < Math.sqrt(n); d++) {
            if (n % d == 0) return false;
        }
        return true;
    }
}
