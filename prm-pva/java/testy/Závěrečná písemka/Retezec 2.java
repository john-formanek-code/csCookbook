public class Retezec {
    public static void main(String[] args) {
        String text = "ABCDE";
        int delka = text.length();

        for (int i = 0; i < delka; i++) {
            System.out.println((i + 1) + ". " + text);
            text = text.charAt(delka - 1) + text.substring(0, delka - 1);
        }
    }
}
