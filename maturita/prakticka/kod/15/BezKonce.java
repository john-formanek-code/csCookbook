public class BezKonce {
    static int hloubka = 0;

    static int faktorial(int n) {
        hloubka++;                          // počítadlo jen pro pokus
        return n * faktorial(n - 1);        // chybí ukončovací podmínka
    }

    public static void main(String[] args) {
        try {
            faktorial(5);
        } catch (StackOverflowError e) {
            System.out.println("zachyceno: " + e.getClass().getName());
            System.out.println("vnoření přes tisíc: " + (hloubka > 1000));
        }
    }
}
