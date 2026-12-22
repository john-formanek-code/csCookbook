import java.util.HashMap;
import java.util.Map;

public class Morse {
    static final String[] KODY = {              // index 0 = A, 1 = B, … 25 = Z
        ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---",
        "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-",
        "..-", "...-", ".--", "-..-", "-.--", "--.." };

    static final Map<String, Character> PISMENA = new HashMap<>();
    static {
        for (int i = 0; i < KODY.length; i++) PISMENA.put(KODY[i], (char) ('A' + i));
    }

    static String naMorse(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toUpperCase().toCharArray()) {
            if (c >= 'A' && c <= 'Z') sb.append(KODY[c - 'A']).append('/');
            else if (c == ' ') sb.append('/');  // druhé lomítko = konec slova
        }
        return sb.toString();
    }

    static String naText(String morse) {
        StringBuilder sb = new StringBuilder();
        for (String kod : morse.split("/")) {
            if (kod.isEmpty()) sb.append(' ');  // mezi dvěma lomítky nic není
            else sb.append(PISMENA.getOrDefault(kod, '?'));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(naMorse("Ahoj"));
        System.out.println(naMorse("To je on"));
        System.out.println(naText("-/---//.---/.//---/-./"));
        System.out.println(naText(".-/......./-..."));
    }
}
