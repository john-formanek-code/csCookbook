public class Rle {
    static String zkomprimuj(String s) {
        StringBuilder v = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            int j = i;                       // najdi konec úseku stejných znaků
            while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            v.append(j - i).append(s.charAt(i));
            i = j;
        }
        return v.toString();
    }

    public static void main(String[] args) {
        System.out.println(zkomprimuj("BBBBBBBBCCCBBBBB"));
        System.out.println(zkomprimuj("maturita"));
    }
}
