public class Nsd {
    static int nsd(int a, int b) {
        if (b == 0) return a;
        return nsd(b, a % b);
    }

    static int nsdCyklem(int a, int b) {
        while (b != 0) {
            int zbytek = a % b;
            a = b;
            b = zbytek;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println("nsd(778, 84) = " + nsd(778, 84) + ", cyklem " + nsdCyklem(778, 84));
        System.out.println("nsd(84, 778) = " + nsd(84, 778));
    }
}
