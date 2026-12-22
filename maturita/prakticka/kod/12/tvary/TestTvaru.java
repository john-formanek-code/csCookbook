public class TestTvaru {
    static double soucetObsahu(Tvar[] tvary) {
        double soucet = 0;
        for (Tvar t : tvary) {
            soucet += t.obsah();        // rozhodne skutečný objekt
        }
        return soucet;
    }

    static void zapis(Zapisovatelny[] data) {
        for (Zapisovatelny z : data) {
            System.out.println(z.naRadek());
        }
    }

    public static void main(String[] args) {
        Tvar[] tvary = { new Obdelnik(3, 4), new Trojuhelnik(6, 5) };
        System.out.println(soucetObsahu(tvary));

        zapis(new Zapisovatelny[] { tvary[0], tvary[1], new Mereni("Praha", 12.5) });
    }
}
