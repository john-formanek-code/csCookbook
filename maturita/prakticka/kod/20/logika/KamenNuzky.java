public class KamenNuzky {
    static final String[] HODNOTY = {"Kámen", "Nůžky", "Papír"};

    // každá hodnota poráží tu následující, papír poráží kámen
    static String vyhodnot(int hrac, int pc) {
        int rozdil = (pc - hrac + 3) % 3;
        if (rozdil == 0) return "REMÍZA";
        if (rozdil == 1) return "VÝHRA";
        return "PROHRA";
    }

    public static void main(String[] args) {
        for (int h = 0; h < 3; h++) {
            for (int p = 0; p < 3; p++) {
                System.out.println(HODNOTY[h] + " proti " + HODNOTY[p] + ": " + vyhodnot(h, p));
            }
        }
    }
}
