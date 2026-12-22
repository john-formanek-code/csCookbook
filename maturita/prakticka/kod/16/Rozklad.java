public class Rozklad {
    static String rozloz(int n) {               // n >= 2
        StringBuilder sb = new StringBuilder();
        for (int i = 2; i <= n / i; i++) {
            while (n % i == 0) {                // stejný dělitel může být vícekrát
                sb.append(i).append(" * ");
                n = n / i;
            }
        }
        if (n > 1) sb.append(n);                // zbytek je prvočíslo
        else sb.setLength(sb.length() - 3);     // umaž poslední " * "
        return sb.toString();
    }

    static int nsd(int a, int b) {
        while (b != 0) {
            int zbytek = a % b;
            a = b;
            b = zbytek;
        }
        return a;
    }

    public static void main(String[] args) {
        for (int n : new int[] { 360, 5000, 97, 8, 2 }) System.out.println(n + " = " + rozloz(n));
        System.out.println(nsd(778, 84) + " " + nsd(84, 778) + " " + 778 / nsd(778, 84) * 84);
    }
}
