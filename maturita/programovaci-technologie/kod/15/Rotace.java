public class Rotace {
    static String doprava(String s) {
        int posledni = s.length() - 1;
        return s.charAt(posledni) + s.substring(0, posledni);
    }

    static boolean jePalindrom(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(doprava("ABCDE"));
        System.out.println(jePalindrom("krk") + " " + jePalindrom("kroky"));
        System.out.println(new StringBuilder("ABCDE").reverse());
    }
}
