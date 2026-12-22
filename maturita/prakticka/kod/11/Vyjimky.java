public class Vyjimky {
    static int podil(int a, int b) {
        try {
            System.out.print("A ");
            int v = a / b;
            System.out.print("B ");
            return v;
        } catch (ArithmeticException e) {
            System.out.print("C ");
            return -1;
        } finally {
            System.out.print("D ");
        }
    }

    public static void main(String[] args) {
        System.out.println(podil(6, 2));
        System.out.println(podil(6, 0));
    }
}
