// Kontrolní výpočty k ručním příkladům tématu 16 (v textu se nevypisují).
import java.util.*;

public class Overeni16 {
    // převzaté chybné metody, jen k ověření popsaných chyb
    static boolean h7Prvocislo(int v) { if (v <= 1) return false; for (int i = 2; i < Math.sqrt(v); i++) if (v % i == 0) return false; return true; }
    static String h7Rozklad(int v) { int t = v; String s = ""; for (int i = 2; i <= Math.sqrt(t); i++) while (t % i == 0) { t /= i; s += i + " * "; } if (t > 1) s += t; return s; }
    static int h7Desifruj(int z, int p) { return (((z - 'A') + (26 - p)) % 26) + 'A'; }
    static int h7Sifruj(int z, int p) { return (((z - 'A') + p) % 26) + 'A'; }
    static boolean doPulky(int n) { for (int i = 2; i < n / 2; i++) if (n % i == 0) return false; return true; }

    static String klic(String hlava, String klic) {          // tabulka VIC jako text
        StringBuilder r = new StringBuilder(), zb = new StringBuilder(); Map<Character, String> m = new TreeMap<>();
        for (int i = 0; i < 10; i++) if (klic.charAt(i) == ' ') r.append(hlava.charAt(i)); else m.put(klic.charAt(i), "" + hlava.charAt(i));
        int n = 0; for (char c : "ABCDEFGHIJKLMNOPQRSTUVWXYZ_*".toCharArray()) if (!m.containsKey(c)) { m.put(c, "" + r.charAt(n / 10) + hlava.charAt(n % 10)); n++; }
        return m.toString();
    }
    static String vic(String hlava, String klic, String text) {
        String t = klic(hlava, klic); StringBuilder s = new StringBuilder();
        for (char c : text.toCharArray()) { int i = t.indexOf(c + "="); int j = i + 2; while (Character.isDigit(t.charAt(j))) s.append(t.charAt(j++)); s.append(' '); }
        return s.toString();
    }
    static void rekurzivne(int[] p, int i, Map<String, Integer> m) {      // výměna s libovolnou pozicí, všechny možnosti
        if (i == p.length) { m.merge(Arrays.toString(p), 1, Integer::sum); return; }
        for (int j = 0; j < p.length; j++) { int[] q = p.clone(); int t = q[i]; q[i] = q[j]; q[j] = t; rekurzivne(q, i + 1, m); }
    }
    static void fisher(int[] p, int i, Map<String, Integer> m) {
        if (i == 0) { m.merge(Arrays.toString(p), 1, Integer::sum); return; }
        for (int j = 0; j <= i; j++) { int[] q = p.clone(); int t = q[i]; q[i] = q[j]; q[j] = t; fisher(q, i - 1, m); }
    }
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (int n : new int[] { 4, 9, 25, 49, 6, 15, 7 }) sb.append(n).append('=').append(h7Prvocislo(n)).append(' ');
        System.out.println("H7 prvočíslo: " + sb);
        System.out.println("H7 rozklad 8: [" + h7Rozklad(8) + "] 12: [" + h7Rozklad(12) + "]");
        System.out.println("H7 dešifruj A,30: " + (char) h7Desifruj('A', 30) + "  šifruj A,-3: " + (char) h7Sifruj('A', -3));
        sb.setLength(0); for (int n = 2; n < 100; n++) if (doPulky(n) != Prvek.je(n)) sb.append(n).append(' ');
        System.out.println("i < n/2 selže pro: " + sb);
        System.out.println("VIC absolvent: " + klic("0123456789", "JDU NA SEX"));
        System.out.println("  " + vic("0123456789", "JDU NA SEX", "*EIS_WAS_HERE*"));
        System.out.println("VIC příklad: " + klic("4719036285", "KDO JE TAM"));
        System.out.println("  " + vic("4719036285", "KDO JE TAM", "*AHOJ_SVETE*"));
        List<Integer> r = new ArrayList<>(List.of(3, 9, 6, 4)); for (int i = 0; r.size() < 14; i++) r.add((r.get(i) + r.get(i + 1)) % 10);
        System.out.println("řetězové sčítání: " + r);
        Map<String, Integer> a = new TreeMap<>(), b = new TreeMap<>(); rekurzivne(new int[] { 1, 2, 3 }, 0, a); fisher(new int[] { 1, 2, 3 }, 2, b);
        System.out.println("libovolná pozice: " + a + "\nFisher-Yates:     " + b);
        int[] c = new int[19]; for (int x = 1; x < 7; x++) for (int y = 1; y < 7; y++) for (int z = 1; z < 7; z++) c[x + y + z]++;
        System.out.println("tři kostky z 216: " + Arrays.toString(Arrays.copyOfRange(c, 3, 19)));
        for (int n : new int[] { 10, 100, 255, 1000 }) { double s = 0; for (int k = 1; k <= n; k++) s += (double) n / k; System.out.printf(Locale.ROOT, "průměr losování n=%d: %.1f%n", n, s); }
        int x = 7; sb.setLength(0); for (int i = 0; i < 17; i++) { sb.append(x).append(' '); x = (5 * x + 3) % 16; }
        System.out.println("LCG: " + sb);
        long f = 1; for (int n = 1; n <= 20; n++) { f *= n; if (n == 3 || n == 5 || n == 10 || n == 12 || n == 13 || n == 20) System.out.print(n + "!=" + f + " "); }
        System.out.println(" 46341^2 v int: " + 46341 * 46341);
        System.out.println("po složkách čísla 97: " + (int) Math.sqrt(97) + ", 91=7*13: " + 7 * 13);
        System.out.println("100 prvočísel: " + java.util.stream.IntStream.rangeClosed(2, 100).filter(Prvek::je).count());
        int[] kr = new int[4]; Random rn = new Random(1); int N = 4_000_000;
        for (int i = 0; i < N; i++) { double t = Math.round((5 + rn.nextDouble() * 40) * 10) / 10.0; if (t == 5.0) kr[0]++; if (t == 5.1) kr[1]++; if (t == 45.0) kr[2]++; if (t == 44.9) kr[3]++; }
        System.out.println("okraje při zaokrouhlení: " + Arrays.toString(kr));
    }
    static class Prvek { static boolean je(int n) { if (n < 2) return false; for (int i = 2; i * i <= n; i++) if (n % i == 0) return false; return true; } }
}
