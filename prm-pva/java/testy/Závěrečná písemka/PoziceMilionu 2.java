public class PoziceMilionu {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        int cislo = 0;

        while (sb.length() <= 1_000_000) {
            sb.append(cislo);
            cislo++;
        }

        // Výpis miliontého znaku
        char znak = sb.charAt(1_000_000);
        System.out.println("Pozice 1M: " + znak);
    }
}
