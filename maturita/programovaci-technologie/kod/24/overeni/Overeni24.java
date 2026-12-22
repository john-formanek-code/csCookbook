// Kontrolní výpočty k okruhu 24 (v textu se nevypisují).
import java.util.*;

public class Overeni24 {
    static void naivne(int[] p, int i, int kol, Map<String, Integer> m) {
        if (i == p.length) { if (kol == 1) m.merge(Arrays.toString(p), 1, Integer::sum); else naivne(p, 0, kol - 1, m); return; }
        for (int j = 0; j < p.length; j++) { int[] q = p.clone(); int t = q[i]; q[i] = q[j]; q[j] = t; naivne(q, i + 1, kol, m); }
    }
    static void fisher(int[] p, int i, Map<String, Integer> m, boolean sattolo) {
        if (i == 0) { m.merge(Arrays.toString(p), 1, Integer::sum); return; }
        for (int j = 0; j <= (sattolo ? i - 1 : i); j++) { int[] q = p.clone(); int t = q[i]; q[i] = q[j]; q[j] = t; fisher(q, i - 1, m, sattolo); }
    }
    static String meze(java.util.function.Supplier<Number> s) {
        double a = 1e9, b = -1e9; for (int i = 0; i < 400_000; i++) { double x = s.get().doubleValue(); a = Math.min(a, x); b = Math.max(b, x); } return a + " až " + b;
    }
    public static void main(String[] args) {
        for (int kol = 1; kol <= 2; kol++) { Map<String, Integer> m = new TreeMap<>(); naivne(new int[] { 1, 2, 3 }, 0, kol, m); System.out.println("naivně " + kol + "x: " + m); }
        Map<String, Integer> f = new TreeMap<>(), s = new TreeMap<>(); fisher(new int[] { 1, 2, 3 }, 2, f, false); fisher(new int[] { 1, 2, 3 }, 2, s, true);
        System.out.println("Fisher-Yates: " + f + "\nbez sebe: " + s);
        for (int n : new int[] { 5, 10, 100 }) { double x = 0; for (int k = 1; k <= n; k++) x += (double) n / k; System.out.printf(Locale.ROOT, "průměr losování n=%d: %.2f%n", n, x); }
        Random r = new Random(1);
        System.out.println("nextInt(6)+1: " + meze(() -> r.nextInt(6) + 1));
        System.out.println("nextInt(1001)-500: " + meze(() -> r.nextInt(1001) - 500));
        System.out.println("nextInt(10001)-5000: " + meze(() -> r.nextInt(10001) - 5000));
        System.out.println("nextInt(499)+1: " + meze(() -> r.nextInt(499) + 1));
        System.out.println("nextInt(471)-120 /10: " + meze(() -> (r.nextInt(471) - 120) / 10.0));
        System.out.println("nextInt(401)+50 /10: " + meze(() -> (r.nextInt(401) + 50) / 10.0));
        System.out.println("(int)(Math.random()*9)+1: " + meze(() -> (int) (Math.random() * 9) + 1));
        System.out.println("(int)Math.random()*9+1: " + meze(() -> (int) Math.random() * 9 + 1));
        System.out.println("nextInt()%6: " + meze(() -> r.nextInt() % 6));
        System.out.println("nextInt(-500,501): " + meze(() -> r.nextInt(-500, 501)));
        System.out.println("nextInt(5)*2+1: " + meze(() -> r.nextInt(5) * 2 + 1));
        System.out.println("Random(5).nextInt(100): " + new Random(5).nextInt(100));
        StringBuilder sb = new StringBuilder(); Random a = new Random(2027), b = new Random(2027);
        for (int i = 0; i < 6; i++) sb.append(a.nextInt(6) + 1).append(' ');
        sb.append("| "); for (int i = 0; i < 6; i++) { if (i == 2) b.nextInt(100); sb.append(b.nextInt(6) + 1).append(' '); }
        System.out.println("stejný seed, volání navíc: " + sb);
        int[] c = new int[19]; for (int x = 1; x < 7; x++) for (int y = 1; y < 7; y++) for (int z = 1; z < 7; z++) c[x + y + z]++;
        System.out.println("tři kostky z 216: " + Arrays.toString(Arrays.copyOfRange(c, 3, 19)));
        long fak = 1; for (int n = 1; n <= 20; n++) { fak *= n; if (n == 3 || n == 5 || n == 10 || n == 15 || n == 20) System.out.print(n + "!=" + fak + " "); }
        System.out.println();
        System.out.println("52! = " + java.util.stream.IntStream.rangeClosed(1, 52).mapToObj(java.math.BigInteger::valueOf).reduce(java.math.BigInteger::multiply).get() + "  2^48=" + (1L << 48));
        for (int seed : new int[] { 0, 1, 7 }) { int x = seed; Set<Integer> v = new HashSet<>(); while (v.add(x)) x = (5 * x + 3) % 16; System.out.println("LCG seed " + seed + " perioda " + v.size()); }
        int[] st = new int[4]; for (int x = 0; x < 8; x++) st[x % 3]++; System.out.println("0 až 7 % 3: " + Arrays.toString(st));
        for (int n : new int[] { 100, 10_000, 1_000_000 }) { Random q = new Random(1); int u = 0; for (int i = 0; i < n; i++) { double x = q.nextDouble(), y = q.nextDouble(); if (x * x + y * y < 1) u++; } System.out.println("pí " + n + ": " + 4.0 * u / n); }
        int[] h = new int[7]; Random q = new Random(6); for (int i = 0; i < 600; i++) h[q.nextInt(6) + 1]++; System.out.println("600 hodů: " + Arrays.toString(h));
        List<Integer> l1 = new ArrayList<>(List.of(1, 2, 3, 4, 5)), l2 = new ArrayList<>(l1); Collections.shuffle(l1, new Random(3)); Collections.shuffle(l2, new Random(3)); System.out.println("shuffle: " + l1 + l2);
        int[] mm = { 1, 2, 3, 4, 5 }; Random z = new Random(3); for (int i = 4; i > 0; i--) { int j = z.nextInt(i + 1), t = mm[i]; mm[i] = mm[j]; mm[j] = t; } System.out.println("vlastní: " + Arrays.toString(mm));
        System.out.printf(Locale.ROOT, "P(5 šestek po sobě) = 1/%d%n", 6 * 6 * 6 * 6 * 6);
    }
}
