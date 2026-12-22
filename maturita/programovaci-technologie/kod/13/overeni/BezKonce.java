public class BezKonce {
    static int hloubka = 0;

    static void callSelf(int count) {
        hloubka++;                          // počítadlo jen pro pokus
        callSelf(count + 1);                // chybí ukončovací podmínka
    }

    static int faktorial(int n) {
        if (n == 0) return 1;
        return n * faktorial(n - 1);
    }

    static int spatne(int n) {
        if (n <= 1) return 1;
        return n * spatne(n--);             // předá se ještě staré n
    }

    static void zkus(String co, Runnable r) {
        try {
            r.run();
            System.out.println(co + ": skončí");
        } catch (StackOverflowError e) {
            System.out.println(co + ": StackOverflowError");
        }
    }

    public static void main(String[] args) {
        zkus("callSelf(0)", () -> callSelf(0));
        System.out.println("vnoření přes tisíc: " + (hloubka > 1000));
        zkus("faktorial(-1)", () -> faktorial(-1));
        zkus("spatne(3)", () -> spatne(3));
    }
}
