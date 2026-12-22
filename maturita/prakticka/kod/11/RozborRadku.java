public class RozborRadku {
    /** Z řádku "město;teplota" vrátí teplotu, vadný řádek ohlásí výjimkou. */
    static double teplota(String radek) {
        String[] casti = radek.split(";", -1);
        if (casti.length != 2) {
            throw new IllegalArgumentException("čekám 2 položky, je jich " + casti.length);
        }
        if (casti[0].isBlank()) {
            throw new IllegalArgumentException("chybí město");
        }
        String cislo = casti[1].trim().replace(',', '.');
        return Double.parseDouble(cislo);       // nečíslo: NumberFormatException
    }

    public static void main(String[] args) {
        String[] testy = { "Praha;-3,5", "Praha; 7", "Praha", "Praha;1;2", ";5", "Praha;", "Praha;abc" };
        for (String t : testy) {
            try {
                System.out.println(t + " -> " + teplota(t));
            } catch (IllegalArgumentException e) {
                System.out.println(t + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}
