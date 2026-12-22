/** Kontrola čísel o úloze Kříž z cvičení: pět čísel 1 až 8, backtracking proti hrubé síle. */
public class KrizSkolni {
    static int[] k = new int[5];
    static int testu, reseni;

    static boolean ok(int p) {
        testu++;
        switch (p) {
            case 1: return k[0] + k[1] == 10;
            case 2: return k[0] > k[2];
            case 3: return Math.abs(k[0] - k[3]) < 4;
            case 4: return k[0] * k[4] < 40;
            default: return true;
        }
    }
    static void bt(int p) {
        if (p == 5) { reseni++; return; }
        for (int i = 1; i <= 8; i++) { k[p] = i; if (ok(p)) bt(p + 1); }
    }
    public static void main(String[] args) {
        bt(0);
        System.out.println("backtracking: řešení " + reseni + ", testů " + testu);
        int hruba = 0, r = 0;
        for (int a = 1; a <= 8; a++) for (int b = 1; b <= 8; b++) for (int c = 1; c <= 8; c++)
            for (int d = 1; d <= 8; d++) for (int e = 1; e <= 8; e++) {
                hruba++;
                if (a + b == 10 && a > c && Math.abs(a - d) < 4 && a * e < 40) r++;
            }
        System.out.println("hrubá síla: řešení " + r + ", kombinací " + hruba);
    }
}
