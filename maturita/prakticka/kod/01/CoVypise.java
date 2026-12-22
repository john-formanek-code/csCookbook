public class CoVypise {
    static void a() {
        int x = 1;
        int s = 0;
        while (x < 10) {
            s = s + x;
            x = x * 2;
        }
        System.out.println(s + " " + x);
    }

    static void b() {
        int p = 0;
        for (int i = 1; i <= 3; i++) {
            for (int j = i; j <= 3; j++) {
                p++;
            }
        }
        System.out.println(p);
    }

    static void c() {
        int x = 10;
        do {
            x = x - 3;
        } while (x > 5);
        System.out.println(x);
    }

    static void d() {
        int x = 3;
        int y = 8;
        x = y;
        y = x;
        System.out.println(x + " " + y);
    }

    static void e() {
        int pocitadlo = 0;
        while (pocitadlo <= 40) {
            pocitadlo = pocitadlo + 1;
        }
        System.out.println(pocitadlo);
    }

    static void f() {
        int n = 7;
        if (n > 0) {
            n = n - 10;
        }
        if (n < 0) {
            n = n + 1;
        }
        System.out.println(n);
    }

    public static void main(String[] args) {
        a();
        b();
        c();
        d();
        e();
        f();
    }
}
