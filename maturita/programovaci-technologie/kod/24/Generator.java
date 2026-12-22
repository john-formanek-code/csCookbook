public class Generator {
    static int stav;                            // seed je první hodnota stavu

    static int dalsi() {
        stav = (5 * stav + 3) % 16;             // násobit, přičíst, zbytek po dělení
        return stav;
    }

    public static void main(String[] args) {
        for (int seed : new int[] { 7, 7, 10 }) {
            stav = seed;
            System.out.printf("seed %2d:", seed);
            for (int i = 0; i < 17; i++) System.out.print(" " + dalsi());
            System.out.println();
        }
    }
}
