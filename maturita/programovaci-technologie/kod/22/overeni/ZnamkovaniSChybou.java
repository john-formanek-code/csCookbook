public class ZnamkovaniSChybou {
    /** Záměrná chyba: ostrá nerovnost u jedničky. */
    static int znamka(int body) {
        if (body > 90) return 1;
        if (body >= 75) return 2;
        return 3;
    }
}
