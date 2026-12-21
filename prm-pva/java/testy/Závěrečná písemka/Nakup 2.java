public class Nakup {
    public static void main(String[] args) {
        int penize = 206;
        int cenaHousky = 11;
        int cenaZvykacky = 5;

        System.out.println("Maximální suma nákupu " + penize + " Kč:");


        for (int housky = 0; housky <= penize / cenaHousky; housky++) {
            int zbytek = penize - housky * cenaHousky;

            if (zbytek % cenaZvykacky == 0) {
                int zvykacky = zbytek / cenaZvykacky;

                System.out.printf("Housky: %2d, Žvýkačky: %2d -> Suma: %3d Kč\n", housky, zvykacky, penize);
            }
        }


    }
}
