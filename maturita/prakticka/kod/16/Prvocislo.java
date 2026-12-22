public class Prvocislo {
    static long deleni = 0;                     // počítadlo pro porovnání

    static boolean hrubaSila(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n; i++) {
            deleni++;
            if (n % i == 0) return false;
        }
        return true;
    }

    static boolean jePrvocislo(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;          // jediné sudé prvočíslo
        for (int i = 3; i <= n / i; i += 2) {   // totéž co i * i <= n, ale bez přetečení
            deleni++;
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(hrubaSila(1_000_003) + " " + deleni);
        deleni = 0;
        System.out.println(jePrvocislo(1_000_003) + " " + deleni);
        System.out.println(jePrvocislo(1) + " " + jePrvocislo(2) + " " + jePrvocislo(9)
            + " " + jePrvocislo(Integer.MAX_VALUE));
    }
}
