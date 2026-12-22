public class Predavani {
    static void zvys(int cislo) {
        cislo = cislo + 10;
    }

    static void pripis(Ucet u) {
        u.vloz(10);             // mění objekt, na který obě reference ukazují
    }

    static void vymen(Ucet u) {
        u = new Ucet(999);      // přepíše jen vlastní kopii reference
    }

    static void nuluj(int[] pole) {
        pole[0] = 0;            // pole je taky objekt
    }

    public static void main(String[] args) {
        int cislo = 5;
        Ucet ucet = new Ucet(100);
        int[] pole = { 7, 8 };

        zvys(cislo);
        pripis(ucet);
        vymen(ucet);
        nuluj(pole);

        System.out.println(cislo);
        System.out.println(ucet.getZustatek());
        System.out.println(pole[0] + " " + pole[1]);
    }
}
