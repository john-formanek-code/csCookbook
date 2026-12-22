public class Skryti {
    static class Vojak {
        String druh = "voják";
        String getDruh() { return druh; }
        static String popis() { return "voják"; }
    }
    static class Strelec extends Vojak {
        String druh = "střelec";            // druhý atribut stejného jména
        @Override
        String getDruh() { return druh; }
        static String popis() { return "střelec"; }
    }
    public static void main(String[] args) {
        Vojak v = new Strelec();
        System.out.println(v.druh + ", " + v.popis() + ", " + v.getDruh());
    }
}
