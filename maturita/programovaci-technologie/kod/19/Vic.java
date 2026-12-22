import java.util.HashMap;
import java.util.Map;

public class Vic {
    static final Map<Character, String> KOD = new HashMap<>();
    static final Map<String, Character> ZNAK = new HashMap<>();
    static String radky = "";                   // číslice nad mezerami v klíči

    static void pridej(char znak, String kod) {
        KOD.put(znak, kod);
        ZNAK.put(kod, znak);
    }

    static void sestav(String hlavicka, String klic) {
        for (int i = 0; i < 10; i++) {          // první řádek: jednomístné kódy
            if (klic.charAt(i) == ' ') radky += hlavicka.charAt(i);
            else pridej(klic.charAt(i), "" + hlavicka.charAt(i));
        }
        int n = 0;                              // kolikátý zbylý znak ukládám
        for (char c : "ABCDEFGHIJKLMNOPQRSTUVWXYZ_*".toCharArray()) {
            if (KOD.containsKey(c)) continue;
            pridej(c, "" + radky.charAt(n / 10) + hlavicka.charAt(n % 10));
            n++;
        }
    }

    static String sifruj(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) sb.append(KOD.get(c));
        return sb.toString();
    }

    static String desifruj(String cislice) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cislice.length(); i++) {
            String kod = "" + cislice.charAt(i);
            if (radky.contains(kod)) {          // číslo řádku: patří k němu ještě sloupec
                i++;
                kod += cislice.charAt(i);
            }
            sb.append(ZNAK.get(kod));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        sestav("4719036285", "KDO JE TAM");
        for (String text : new String[] { "*AHOJ*", "*AHOJ_SVETE*", "*MAM_CAS*" }) {
            String s = sifruj(text);
            System.out.println(text + " = " + s + " = " + desifruj(s));
        }
    }
}
