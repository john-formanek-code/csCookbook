public class KontrolaCisla {
    enum Stav { START, ZNAMENKO, CISLO, CHYBA }

    static Stav dalsi(Stav stav, char znak) {
        boolean cislice = znak >= '0' && znak <= '9';
        boolean znamenko = znak == '+' || znak == '-';

        switch (stav) {
            case START:
                if (znamenko) return Stav.ZNAMENKO;
                return cislice ? Stav.CISLO : Stav.CHYBA;
            case ZNAMENKO:
            case CISLO:
                return cislice ? Stav.CISLO : Stav.CHYBA;
            default:
                return Stav.CHYBA;      // z chyby už cesta nevede
        }
    }

    static boolean jeCeleCislo(String vstup) {
        Stav stav = Stav.START;
        for (int i = 0; i < vstup.length(); i++) {
            stav = dalsi(stav, vstup.charAt(i));
        }
        return stav == Stav.CISLO;      // jediný přijímající stav
    }

    public static void main(String[] args) {
        String[] testy = { "42", "-7", "+", "", "4a2", "--5" };
        for (String t : testy) {
            System.out.println("\"" + t + "\" -> " + jeCeleCislo(t));
        }
    }
}
