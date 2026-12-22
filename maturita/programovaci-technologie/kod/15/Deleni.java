public class Deleni {
    public static void main(String[] args) {
        System.out.println(7 / 2);
        System.out.println(7 % 2);
        System.out.println(7 / 2.0);
        System.out.println((double) 7 / 2);
        System.out.println((double) (7 / 2));
        System.out.println(-7 / 2 + " " + -7 % 2);

        System.out.println(5.0 / 0 + " " + 0.0 / 0);
        try {
            System.out.println(5 / 0);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        int armor = 10;
        System.out.println(armor * 5 / 4 + " " + 5 / 4 * armor);
    }
}
