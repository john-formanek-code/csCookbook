public class Sachovnice {
    static int[] naIndexy(String pole) {            // například "a8"
        int sloupec = pole.charAt(0) - 'a';         // a -> 0, h -> 7
        int radek = 8 - (pole.charAt(1) - '0');     // 8 -> 0, 1 -> 7
        return new int[] { radek, sloupec };
    }

    public static void main(String[] args) {
        for (String p : new String[] { "a8", "h1", "e2" }) {
            int[] i = naIndexy(p);
            System.out.println(p + " -> [" + i[0] + "][" + i[1] + "]");
        }
    }
}
