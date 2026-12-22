public class Znamkovani {
    /** Převede 0 až 100 bodů na známku 1 až 5. */
    static int znamka(int body) {
        if (body < 0 || body > 100) {
            throw new IllegalArgumentException("body mimo rozsah: " + body);
        }
        if (body >= 90) return 1;
        if (body >= 75) return 2;
        if (body >= 60) return 3;
        if (body >= 40) return 4;
        return 5;
    }
}
