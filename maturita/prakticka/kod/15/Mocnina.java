public class Mocnina {
    static int nasobeni = 0;

    static long mocnina(long a, int n) {
        if (n == 0) return 1;
        long polovina = mocnina(a, n / 2);      // jen jedno volání
        nasobeni++;
        long vysledek = polovina * polovina;
        if (n % 2 == 1) {
            nasobeni++;
            vysledek = vysledek * a;            // lichý exponent: jedno a navíc
        }
        return vysledek;
    }

    public static void main(String[] args) {
        System.out.println("3^13 = " + mocnina(3, 13) + ", násobení " + nasobeni);
        nasobeni = 0;
        System.out.println("2^62 = " + mocnina(2, 62) + ", násobení " + nasobeni);
    }
}
