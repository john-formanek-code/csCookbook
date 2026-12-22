// Kontrolní výpočty k okruhu 19 (v textu se nevypisují).
import java.util.*;

public class Overeni19 {
    static String kod(int i) { return "ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(i) + ""; }
    static String transpozice(String s, int... klic) {
        StringBuilder sb = new StringBuilder();
        for (int k = 1; k <= klic.length; k++) {
            int sl = 0; while (klic[sl] != k) sl++;
            for (int i = sl; i < s.length(); i += klic.length) sb.append(s.charAt(i));
            sb.append(' ');
        }
        return sb.toString();
    }
    static String vigenere(String t, String k) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t.length(); i++) sb.append((char) ((t.charAt(i) - 'A' + k.charAt(i % k.length()) - 'A') % 26 + 'A'));
        return sb.toString();
    }
    // tabulka absolventa: hlavička 0 až 9, klíč JDU NA SEX
    static Map<Character, String> tabulka(String hlava, String klic) {
        Map<Character, String> m = new LinkedHashMap<>(); String r = "";
        for (int i = 0; i < 10; i++) if (klic.charAt(i) == ' ') r += hlava.charAt(i); else m.put(klic.charAt(i), "" + hlava.charAt(i));
        int n = 0;
        for (char c : "ABCDEFGHIJKLMNOPQRSTUVWXYZ_*".toCharArray()) if (!m.containsKey(c)) { m.put(c, "" + r.charAt(n / 10) + hlava.charAt(n % 10)); n++; }
        return m;
    }
    static String vic(Map<Character, String> m, String t) { StringBuilder s = new StringBuilder(); for (char c : t.toCharArray()) s.append(m.get(c)).append(' '); return s.toString(); }

    public static void main(String[] args) {
        double s = 0; for (int i = 1; i <= 26; i++) s += i;
        System.out.println("průměr kroků hledání v tabulce 26: " + s / 26);
        System.out.println("znaků v tabulce VIC: " + (8 + 2 * 10));
        Map<Character, String> m = tabulka("0123456789", "JDU NA SEX"), n = tabulka("4719036285", "KDO JE TAM");
        System.out.println("absolvent " + m + "\n  " + vic(m, "*EIS_WAS_HERE*"));
        System.out.println("nase " + n + "\n  " + vic(n, "*AHOJ_SVETE*") + "| " + vic(n, "*MAM_CAS*") + "| " + vic(n, "*AHOJ*"));
        Set<String> kody = new HashSet<>(n.values()); boolean prefix = false;
        for (String a : kody) for (String b : kody) if (!a.equals(b) && b.startsWith(a)) prefix = true;
        System.out.println("různých kódů " + kody.size() + ", některý je začátkem jiného: " + prefix);
        System.out.println("transpozice: " + transpozice("658901068676", 3, 1, 4, 2) + " | " + transpozice("658901065", 2, 3, 1));
        System.out.println("Vigenère AHOJ/KLIC: " + vigenere("AHOJ", "KLIC"));
        List<Integer> r = new ArrayList<>(List.of(3, 9, 6, 4)); for (int i = 0; r.size() < 14; i++) r.add((r.get(i) + r.get(i + 1)) % 10);
        System.out.println("řetězové sčítání: " + r);
        System.out.println("Base64 AHOJ: " + Base64.getEncoder().encodeToString("AHOJ".getBytes()));
        for (String t : new String[] { "AHOJ", "ZITRA V OSM" }) { StringBuilder b = new StringBuilder(); for (char c : t.toCharArray()) b.append(c == ' ' ? ' ' : (char) ((c - 'A' + 3) % 26 + 'A')); System.out.println(t + " +3 = " + b); }
        // ztracená číslice: z 658901068676932365 vypadne třetí (8)
        Map<String, Character> z = new HashMap<>(); n.forEach((a, b) -> z.put(b, a));
        for (String c : new String[] { "658901068676932365", "65901068676932365", "65801068676932365" }) {
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < c.length(); i++) { String k = "" + c.charAt(i); if ("96".contains(k)) { i++; k += i < c.length() ? c.charAt(i) : '-'; } b.append(z.getOrDefault(k, '?')); }
            System.out.println(c + " = " + b);
        }
    }
}
