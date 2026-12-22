public class Vypocty {
    /** Faktoriál. Pro záporné n a při přetečení vyhodí výjimku. */
    public static int faktorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n nesmí být záporné: " + n);
        }
        if (n <= 1) return 1;
        return Math.multiplyExact(n, faktorial(n - 1));
    }
}
