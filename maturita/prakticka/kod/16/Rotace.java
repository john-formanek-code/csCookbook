public class Rotace {
    static String doprava(String s) {
        int posledni = s.length() - 1;
        return s.charAt(posledni) + s.substring(0, posledni);
    }

    public static void main(String[] args) {
        String s = "ABCDE";
        for (int i = 0; i < 5; i++) {
            System.out.print(s + " ");
            s = doprava(s);
        }
        System.out.println(s);
    }
}
