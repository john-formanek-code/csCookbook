public class Vazba {
    static void popis(Vojak v) {
        System.out.println("voják " + v.utok());
    }

    static void popis(Strelec s) {
        System.out.println("střelec " + s.utok());
    }

    public static void main(String[] args) {
        Vojak v = new Strelec("Katz", 30, 80);
        System.out.println(v.getJmeno());
        System.out.println(v.utok());
        System.out.println(v);
        popis(v);
        if (v instanceof Strelec) {
            Strelec s = (Strelec) v;
            s.zamir();
        }
        System.out.println(v.utok());
        Vojak w = new Vojak("Švejk", 10);
        System.out.println(w instanceof Strelec);
        try {
            Strelec s = (Strelec) w;
        } catch (ClassCastException e) {
            System.out.println("voják není střelec");
        }
    }
}
