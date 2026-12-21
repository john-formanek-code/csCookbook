public class Posloupnost {
    public static void main(String[] args) {
        int clen = 3; // intial value

        for (int i = 1; i <= 10; i++) {
            System.out.println(i + ". " + clen);
            clen = -2 * clen + 3;
        }
    }
}
