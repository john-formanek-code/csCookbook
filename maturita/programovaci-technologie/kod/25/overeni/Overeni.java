import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/** Kontrolní výpočty k číslům v textu okruhu 25 (v textu se nevypisuje). */
public class Overeni {
    static long hruba(long n) { long k = 0; for (long i = 2; i < n; i++) { k++; if (n % i == 0) break; } return k; }
    static long doOdmocniny(long n) { long k = 0; for (long i = 2; i * i <= n; i++) { k++; if (n % i == 0) break; } return k; }
    static long licha(long n) { long k = 1; if (n % 2 == 0) return 1; for (long i = 3; i * i <= n; i += 2) { k++; if (n % i == 0) break; } return k; }
    static boolean prv(long n) { if (n < 2) return false; for (long i = 2; i * i <= n; i++) if (n % i == 0) return false; return true; }
    static long[] sito(int n, boolean odCtverce, boolean jenDoOdmocniny) {
        boolean[] s = new boolean[n + 1]; long k = 0;
        for (int i = 2; jenDoOdmocniny ? (long) i * i <= n : i <= n / 2; i++) {
            if (s[i]) continue;
            for (long j = odCtverce ? (long) i * i : 2L * i; j <= n; j += i) { s[(int) j] = true; k++; }
        }
        long p = 0; for (int i = 2; i <= n; i++) if (!s[i]) p++;
        return new long[] { k, p };
    }
    static List<Long> rozklad(long n) { List<Long> l = new ArrayList<>(); for (long i = 2; i * i <= n; i++) while (n % i == 0) { l.add(i); n /= i; } if (n > 1) l.add(n); return l; }
    public static void main(String[] args) {
        System.out.println("test jednoho cisla: n, prvocislo, hruba, do odmocniny, jen licha (vcetne delení dvema)");
        for (long n : new long[] { 97, 91, 101, 10_007, 1_000_003, 1_000_004, 100_000_007 })
            System.out.println(" " + n + " " + prv(n) + " " + hruba(n) + " " + doOdmocniny(n) + " " + licha(n));
        long m = Integer.MAX_VALUE; System.out.println(" " + m + " " + prv(m) + " (n-2=" + (m - 2) + ") " + doOdmocniny(m) + " " + licha(m));
        System.out.println("vsechna prvocisla do n: hruba, do odmocniny, licha, sito od i^2, sito od 2i do odmocniny, sito od 2i do n/2, prvocisel");
        for (int n : new int[] { 30, 50, 100, 1000, 10_000, 100_000, 1_000_000 }) {
            long h = 0, o = 0, l = 0;
            if (n <= 100_000) for (int i = 2; i <= n; i++) h += hruba(i); else h = -1;
            for (int i = 2; i <= n; i++) { o += doOdmocniny(i); l += licha(i); }
            long[] s = sito(n, true, true);
            System.out.println(" " + n + " " + h + " " + o + " " + l + " " + s[0] + " " + sito(n, false, true)[0] + " " + sito(n, false, false)[0] + " " + s[1]);
        }
        long h = 0; int N = 1_000_000; int[] spf = new int[N + 1];
        for (int i = 2; i <= N; i++) if (spf[i] == 0) for (long j = i; j <= N; j += i) if (spf[(int) j] == 0) spf[(int) j] = i;
        for (int i = 2; i <= N; i++) h += spf[i] == i ? i - 2 : spf[i] - 1; System.out.println(" hruba do 1000000 (z nejmensich delitelu): " + h);
        System.out.println("rozklady: 360 " + rozklad(360) + " 84 " + rozklad(84) + " 30031 " + rozklad(30031) + " 1001 " + rozklad(1001) + " 999999 " + rozklad(999999) + " 2047 " + rozklad(2047));
        System.out.println("NSD 360,84 " + BigInteger.valueOf(360).gcd(BigInteger.valueOf(84)) + " NSN " + 360 * 84 / 12);
        System.out.println("n^2+n+41: prvni slozene pro n = " + java.util.stream.LongStream.range(0, 100).filter(n -> !prv(n * n + n + 41)).findFirst().getAsLong() + ", " + rozklad(40 * 40 + 40 + 41));
        System.out.println("odmocnina z miliardy " + (int) Math.sqrt(1e9) + ", prvocisel do ni " + sito(31622, true, true)[1] + ", lichych delitelu " + licha(999_999_937L) + " " + prv(999_999_937L));
        System.out.println("6k+-1: prvocisla do 1000 mimo tvar: " + java.util.stream.LongStream.range(5, 1000).filter(Overeni::prv).filter(n -> n % 6 != 1 && n % 6 != 5).count());
        System.out.println("46341^2 v int: " + 46341 * 46341 + ", 46340^2 " + 46340 * 46340);
        System.out.println("podil cisel delitelnych 2: 1/2, 2 nebo 3: 2/3; poznane hned do 1000: " + java.util.stream.LongStream.rangeClosed(1, 1000).filter(n -> n % 2 == 0 || n % 3 == 0).count());
        BigInteger p = new BigInteger("1000000007"), q = new BigInteger("998244353"); System.out.println("soucin " + p.multiply(q) + " " + p.isProbablePrime(50) + q.isProbablePrime(50));
        System.out.println("Fermat 2^90 mod 91 = " + BigInteger.TWO.modPow(BigInteger.valueOf(90), BigInteger.valueOf(91)) + ", 2^96 mod 97 = " + BigInteger.TWO.modPow(BigInteger.valueOf(96), BigInteger.valueOf(97)) + ", 2^340 mod 341 = " + BigInteger.TWO.modPow(BigInteger.valueOf(340), BigInteger.valueOf(341)) + " 341 " + rozklad(341));
        long a = 84, b = 360; System.out.print("Eukleides 360,84:"); a = 360; b = 84; while (b != 0) { long z = a % b; System.out.print(" " + a + "%" + b + "=" + z); a = b; b = z; } System.out.println(" -> " + a);
        System.out.println("RSA 3*11: n=33 e=3 d=7: 4^3 mod 33 = " + 64 % 33 + ", 31^7 mod 33 = " + BigInteger.valueOf(31).modPow(BigInteger.valueOf(7), BigInteger.valueOf(33)));
        System.out.println("roky pro stomistne cislo: 10^50 deleni / 10^9 / 31557600 = " + 1e50 / 1e9 / 31557600);
    }
}
