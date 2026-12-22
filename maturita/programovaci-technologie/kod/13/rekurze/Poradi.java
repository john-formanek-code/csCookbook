public class Poradi {
    static void pred(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        pred(n - 1);
    }

    static void za(int n) {
        if (n == 0) return;
        za(n - 1);
        System.out.print(n + " ");
    }

    static void dvojkove(int n) {
        if (n >= 2) dvojkove(n / 2);
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        pred(3);
        System.out.println();
        za(3);
        System.out.println();
        dvojkove(13);
        System.out.println();
    }
}
