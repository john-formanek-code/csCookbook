public class CoVypise {
    static void a(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        a(n - 1);
    }

    static void b(int n) {
        if (n == 0) return;
        b(n - 1);
        System.out.print(n + " ");
    }

    static void c(int n) {
        if (n == 0) return;
        c(n - 1);
        System.out.print(n + " ");
        c(n - 1);
    }

    static void dvojkove(int n) {
        if (n >= 2) dvojkove(n / 2);
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        a(4);
        System.out.println();
        b(4);
        System.out.println();
        c(3);
        System.out.println();
        dvojkove(13);
        System.out.println();
    }
}
