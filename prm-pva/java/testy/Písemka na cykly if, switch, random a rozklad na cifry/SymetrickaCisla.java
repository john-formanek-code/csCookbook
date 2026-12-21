public class SymetrickaCisla {
    public static void main(String[] args) {
        for (int cislo = 100; cislo <= 999; cislo++) {
            int stovky = cislo / 100;
            int jednotky = cislo % 10;

            if (stovky == jednotky) {
                System.out.print(cislo + " ");
            }
        }
    }
}
