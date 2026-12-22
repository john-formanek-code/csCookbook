public class Nsd {
    static int nsd(int a, int b) {
        while (b != 0) {
            int zb = a % b;
            a = b;
            b = zb;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(nsd(48, 36) + " " + nsd(36, 48) + " " + nsd(7, 5) + " " + nsd(9, 0));
    }
}
