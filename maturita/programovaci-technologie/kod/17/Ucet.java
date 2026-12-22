public class Ucet {
    static class MaloPenezException extends Exception {     // kontrolovaná
        MaloPenezException(String zprava) {
            super(zprava);                                  // zprávu uloží předek
        }
    }

    private int zustatek = 500;

    void vyber(int castka) throws MaloPenezException {      // oznamuje
        if (castka > zustatek) {
            throw new MaloPenezException("chybí " + (castka - zustatek) + " Kč");
        }
        zustatek -= castka;         // sem se program dostane, jen když peníze stačí
    }

    public static void main(String[] args) {
        Ucet ucet = new Ucet();
        try {
            ucet.vyber(200);
            ucet.vyber(400);
            System.out.println("obojí vybráno");
        } catch (MaloPenezException e) {
            System.out.println("Výběr se nepovedl: " + e.getMessage());
        }
        System.out.println("Zůstatek: " + ucet.zustatek);
    }
}
