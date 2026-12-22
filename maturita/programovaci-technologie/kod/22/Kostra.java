public class Kostra {
    public static void main(String[] args) {
        int[] znamky = nactiZnamky("1 2 2 3 5");
        double prumer = spoctiPrumer(znamky);
        vypis(prumer);
    }

    static int[] nactiZnamky(String radek) {
        return new int[] { 1, 2, 3 };       // náhradní obsah
    }

    static double spoctiPrumer(int[] znamky) {
        return 0;                           // náhradní obsah
    }

    static void vypis(double prumer) {
        System.out.println("Průměr: " + prumer);
    }
}
