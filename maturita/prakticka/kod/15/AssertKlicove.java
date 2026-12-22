public class AssertKlicove {
    static double prumer(int soucet, int pocet) {
        assert pocet > 0 : "počet musí být kladný";
        return (double) soucet / pocet;
    }

    public static void main(String[] args) {
        System.out.println(prumer(10, 0));
    }
}
