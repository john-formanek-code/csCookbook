public class VlastniVyjimka {
    static class ChybaDatException extends Exception {
        ChybaDatException(int radek, String popis) {
            super("řádek " + radek + ": " + popis);
        }
    }

    static int vek(String text, int radek) throws ChybaDatException {
        int vek;
        try {
            vek = Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new ChybaDatException(radek, "věk není celé číslo: " + text);
        }
        if (vek < 0) {
            throw new ChybaDatException(radek, "věk je záporný: " + vek);
        }
        return vek;
    }

    public static void main(String[] args) {
        String[] radky = { "18", "x", "-4" };
        for (int i = 0; i < radky.length; i++) {
            try {
                System.out.println("věk " + vek(radky[i], i + 1));
            } catch (ChybaDatException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
