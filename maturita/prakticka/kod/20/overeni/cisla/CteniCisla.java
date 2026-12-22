public class CteniCisla {
    static String zkus(String text) {
        try {
            return Double.toString(Double.parseDouble(text.trim().replace(',', '.')));
        } catch (NumberFormatException e) {
            return "NumberFormatException";
        }
    }

    public static void main(String[] args) {
        String[] vstupy = {"3.5", "3,5", " 7 ", "-2", "", "abc", "1 000"};
        for (String v : vstupy) {
            System.out.println("[" + v + "] -> " + zkus(v));
        }
        System.out.println(5.0 / 0);
        System.out.println(0.0 / 0);
        try {
            System.out.println(5 / 0);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
        try {
            Double.parseDouble("3,5");
        } catch (NumberFormatException e) {
            System.out.println(e);
        }
        try {
            Integer.parseInt("3.5");
        } catch (NumberFormatException e) {
            System.out.println(e);
        }
    }
}
