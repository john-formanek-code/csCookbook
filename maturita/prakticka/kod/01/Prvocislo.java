public class Prvocislo {
    static boolean jePrvocislo(int n) {
        boolean prvo = true;                // příznak: zatím nic nevyvrátilo opak
        int d = 2;
        if (n < 2) {
            prvo = false;
        }
        while (prvo && d * d <= n) {
            if (n % d == 0) {
                prvo = false;               // našel se dělitel
            }
            d++;
        }
        return prvo;
    }

    public static void main(String[] args) {
        for (int n = -3; n <= 50; n++) {
            if (jePrvocislo(n)) System.out.print(n + " ");
        }
        System.out.println();
    }
}
