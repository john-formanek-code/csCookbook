public class PrumerZnamek {
    static double spoctiPrumer(int[] znamky) {
        int soucet = 0;
        for (int znamka : znamky) {
            soucet += znamka;
        }
        return (double) soucet / znamky.length;
    }

    static int[] nactiZnamky(String radek) {
        String[] casti = radek.split(" ");
        int[] znamky = new int[casti.length];
        for (int i = 0; i < casti.length; i++) {
            znamky[i] = Integer.parseInt(casti[i]);
        }
        return znamky;
    }

    public static void main(String[] args) {
        System.out.println(spoctiPrumer(new int[] { 1, 2, 2, 3, 5 }));   // zkouška dílu
        System.out.println("Průměr: " + spoctiPrumer(nactiZnamky("1 2 2 3 5")));
    }
}
