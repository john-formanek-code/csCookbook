import java.util.HashMap;
import java.util.Map;

public class Morse {
    static final String[] PISMENA = {           // index 0 = A, 1 = B, ... 25 = Z
        ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---",
        "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-",
        "..-", "...-", ".--", "-..-", "-.--", "--.." };

    static String naMorse(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toUpperCase().toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                sb.append(PISMENA[c - 'A']).append('/');
            } else if (c == ' ') {
                sb.append('/');                 // druhé lomítko = konec slova
            }
        }
        return sb.toString();
    }

    static String naText(String morse) {
        Map<String, Character> mapa = new HashMap<>();
        for (int i = 0; i < PISMENA.length; i++) {
            mapa.put(PISMENA[i], (char) ('A' + i));
        }
        StringBuilder sb = new StringBuilder();
        for (String kod : morse.split("/")) {
            if (kod.isEmpty()) sb.append(' ');  // mezi dvěma lomítky nic není
            else sb.append(mapa.getOrDefault(kod, '?'));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(naMorse("AHOJ"));
        System.out.println(naMorse("Sejdeme se v pet"));
        System.out.println(naText("./../...//.--/.-/...//...././.-././"));
        System.out.println(naText(".-/......./-..."));
    }
}
