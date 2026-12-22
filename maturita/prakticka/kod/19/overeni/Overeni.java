// Kontrolní výpočty k řešeným příkladům tématu 19 (v textu se nevypisuje).
public class Overeni {
    static String scitacka(String a, String b) {
        boolean prenos = false; String v = "";
        for (int i = a.length() - 1; i >= 0; i--) {
            int s = (a.charAt(i) - '0') + (b.charAt(i) - '0') + (prenos ? 1 : 0);
            v = (s % 2) + v; prenos = s > 1;
        }
        return prenos ? "1" + v : v;
    }
    static String turingPlus1(String vstup) {
        StringBuilder p = new StringBuilder("_" + vstup + "_"); int h = 1; String q = "vpravo"; int kroky = 0;
        while (!q.equals("konec")) {
            char c = p.charAt(h); kroky++;
            if (q.equals("vpravo")) { if (c == '_') { q = "pricti"; h--; } else h++; }
            else if (c == '1') { p.setCharAt(h, '0'); h--; }
            else { p.setCharAt(h, '1'); q = "konec"; }
        }
        return p.toString().replace("_", "") + " kroky " + kroky;
    }
    public static void main(String[] args) {
        System.out.println(scitacka("1011", "0110") + " " + scitacka("1111", "0001"));
        System.out.println(turingPlus1("1011") + "; " + turingPlus1("111"));
        int n = 1_000_000, k = 0; while (n > 0) { n /= 2; k++; }
        System.out.println("binarni vyhledavani max " + k);
    }
}
