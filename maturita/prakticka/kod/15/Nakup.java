public class Nakup {
    public static void main(String[] args) {
        int penize = 206;
        int pokusu = 0;
        for (int housky = 0; housky <= penize / 11; housky++) {
            for (int zvykacky = 0; zvykacky <= penize / 5; zvykacky++) {
                pokusu++;
                if (housky * 11 + zvykacky * 5 == penize) {
                    System.out.println("housky " + housky + ", žvýkačky " + zvykacky);
                }
            }
        }
        System.out.println("pokusů: " + pokusu);

        pokusu = 0;
        for (int housky = 0; housky <= penize / 11; housky++) {
            pokusu++;
            int zbyva = penize - housky * 11;
            if (zbyva % 5 == 0) {
                System.out.println("housky " + housky + ", žvýkačky " + zbyva / 5);
            }
        }
        System.out.println("pokusů: " + pokusu);
    }
}
