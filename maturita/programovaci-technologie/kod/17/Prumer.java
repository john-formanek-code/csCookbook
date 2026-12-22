public class Prumer {
    static double spatne(int[] znamky) {
        int soucet = 0;
        for (int z : znamky) soucet += z;
        return soucet / znamky.length;              // celočíselné dělení
    }

    static double spravne(int[] znamky) {
        int soucet = 0;
        for (int z : znamky) soucet += z;
        return (double) soucet / znamky.length;
    }

    public static void main(String[] args) {
        int[] znamky = { 1, 2, 2 };
        System.out.println(spatne(znamky) + " místo " + spravne(znamky));
    }
}
