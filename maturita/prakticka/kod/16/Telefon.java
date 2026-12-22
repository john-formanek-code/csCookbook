public class Telefon {
    static final String[] KLAVESY = { "ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ" };

    static String zakoduj(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toUpperCase().toCharArray()) {
            for (int k = 0; k < KLAVESY.length; k++) {
                int poradi = KLAVESY[k].indexOf(c);
                if (poradi >= 0) {              // první skupina je na klávese 2
                    sb.append(String.valueOf(k + 2).repeat(poradi + 1));
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(zakoduj("AHOJ"));
    }
}
