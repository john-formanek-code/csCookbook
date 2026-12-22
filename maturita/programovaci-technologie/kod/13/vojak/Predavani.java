public class Predavani {
    static void posil(int sila) {
        sila = sila + 10;               // mění jen vlastní kopii čísla
    }

    static void osetri(Vojak v) {
        v.lec(10);                      // mění objekt, na který odkaz vede
    }

    static void vymen(Vojak v) {
        v = new Vojak("Náhradník", 1, 1, 99);   // mění jen vlastní kopii odkazu
    }

    public static void main(String[] args) {
        int sila = 5;
        Vojak svejk = new Vojak("Švejk", 10, 5, 20);

        posil(sila);
        System.out.println(sila);
        osetri(svejk);
        System.out.println(svejk);
        vymen(svejk);
        System.out.println(svejk);
    }
}
