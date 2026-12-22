public class Caesar {
    static char posun(char c, int k) {
        if (c >= 'A' && c <= 'Z') return (char) (Math.floorMod(c - 'A' + k, 26) + 'A');
        if (c >= 'a' && c <= 'z') return (char) (Math.floorMod(c - 'a' + k, 26) + 'a');
        return c;                               // mezery, číslice a tečky zůstanou
    }

    static String sifruj(String text, int k) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) sb.append(posun(c, k));
        return sb.toString();
    }

    static String desifruj(String text, int k) {
        return sifruj(text, -k);                // zpět = stejný posun s opačným znaménkem
    }

    public static void main(String[] args) {
        System.out.println(sifruj("Zitra v osm.", 3));
        System.out.println(desifruj("Clwud y rvp.", 3));
        System.out.println(desifruj(sifruj("Zitra v osm.", 100), 100));
        System.out.println((-3 % 26) + " " + Math.floorMod(-3, 26));
    }
}
