public class SudeLiche {
    static boolean jeSude(int n) {
        if (n == 0) return true;
        return jeLiche(n - 1);
    }

    static boolean jeLiche(int n) {
        if (n == 0) return false;
        return jeSude(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("5 je sudé: " + jeSude(5));
        System.out.println("8 je sudé: " + jeSude(8));
    }
}
