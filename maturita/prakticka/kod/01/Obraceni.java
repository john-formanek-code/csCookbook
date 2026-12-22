public class Obraceni {
    static int obrat(int c) {
        int v = 0;
        while (c > 0) {
            v = v * 10 + c % 10;
            c = c / 10;
        }
        return v;
    }

    public static void main(String[] args) {
        int pocet = 0;
        for (int i = 100; i <= 999; i++) {
            int obr = obrat(i);
            if (obr == i) {
                if (pocet < 12) System.out.print(i + " ");
                pocet++;
            }
        }
        System.out.println("celkem " + pocet);
        System.out.println(obrat(358) + " " + obrat(120));
    }
}
