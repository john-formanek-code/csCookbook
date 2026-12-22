public class Collatz {
    public static void main(String[] args) throws Exception {
        int a = 1025;

        while (a > 1) {
            if ((a % 2) == 0) {
                a = a/2;                        // a /= 2
            } else {
                a = 3*a + 1;
            }
            System.out.print(a + ",");
        }
    }
}
