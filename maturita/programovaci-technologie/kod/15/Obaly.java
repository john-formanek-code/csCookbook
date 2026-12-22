public class Obaly {
    public static void main(String[] args) {
        Integer a = 100, b = 100;
        Integer c = 1000, d = 1000;
        System.out.println((a == b) + " " + (c == d) + " " + c.equals(d));

        Integer nic = null;
        try {
            int x = nic;                    // rozbalení hodnoty null
            System.out.println(x);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException");
        }
    }
}
