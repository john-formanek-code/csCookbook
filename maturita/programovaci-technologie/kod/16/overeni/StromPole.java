public class StromPole {
    // index 0 se nepoužívá, 0 v políčku = uzel chybí
    static int[] strom = { 0, 50, 30, 70, 20, 40, 60, 0 };

    static boolean obsahuje(int x) {
        int i = 1;                                  // kořen
        while (i < strom.length && strom[i] != 0) {
            if (x == strom[i]) return true;
            i = x < strom[i] ? 2 * i : 2 * i + 1;   // levý, nebo pravý potomek
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(obsahuje(40) + " " + obsahuje(65));
        System.out.println("rodič čísla " + strom[5] + " je " + strom[5 / 2]);
    }
}
