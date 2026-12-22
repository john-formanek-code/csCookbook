public class Poradi {
    static void zpracuj(String text) {
        try {
            System.out.print("1 ");
            int cislo = Integer.parseInt(text);
            System.out.print("2 ");
            int podil = 100 / cislo;
            System.out.print("3 ");
        } catch (NumberFormatException e) {
            System.out.print("4 ");
        } finally {
            System.out.print("5 ");
        }
        System.out.print("6 ");
    }

    public static void main(String[] args) {
        for (String text : new String[] { "20", "abc", "0" }) {
            System.out.print("\"" + text + "\": ");
            try {
                zpracuj(text);
                System.out.println("konec");
            } catch (ArithmeticException e) {
                System.out.println("výjimka došla do main");
            }
        }
    }
}
