import java.io.*;
import java.nio.charset.*;
import java.nio.file.*;
import java.util.*;

/** Kontrola tvrzení z kapitoly 11, výstup se nesází. */
public class Overeni {
    interface Pokus { Object proved() throws Exception; }
    static void zkus(String co, Pokus p) {
        try { System.out.println(co + " => " + p.proved()); }
        catch (Throwable e) { System.out.println(co + " => " + e.getClass().getName() + ": " + String.valueOf(e.getMessage()).replace("\uFEFF", "<BOM>")); }
    }
    static void body(String soubor) throws IOException {
        double nej = -1; String nejB = null; int radek = 0, nejR = 0, shod = 0; double soucet = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(soubor, StandardCharsets.UTF_8))) {
            String r;
            while ((r = br.readLine()) != null) {
                radek++;
                String[] c = r.split(",");
                double x = Integer.parseInt(c[0].trim()), y = Integer.parseInt(c[1].trim());
                double d = Math.sqrt(x * x + y * y);
                soucet += d;
                if (d == nej) shod++;
                if (d > nej) { nej = d; nejB = r; nejR = radek; shod = 0; }
            }
        }
        System.out.printf(Locale.US, "%s: řádků %d, nejvzdálenější %s na řádku %d, vzdálenost %.4f, dalších shod %d, průměr %.4f%n", soubor, radek, nejB, nejR, nej, shod, soucet / radek);
    }
    public static void main(String[] args) throws Exception {
        body("body-small.txt");
        body("body-big.txt");

        // neuzavřený zápis
        FileWriter fw = new FileWriter("neuz1.txt"); fw.write("ahoj");
        System.out.println("FileWriter bez close, bajtů: " + new File("neuz1.txt").length());
        fw.flush(); System.out.println("po flush: " + new File("neuz1.txt").length()); fw.close();
        BufferedWriter bw = new BufferedWriter(new FileWriter("neuz2.txt")); for (int i = 0; i < 20000; i++) bw.write("x");
        System.out.println("BufferedWriter 20000 znaků bez close: " + new File("neuz2.txt").length()); bw.close();
        System.out.println("po close: " + new File("neuz2.txt").length());
        zkus("zápis po zavření", () -> { bw.write("x"); return "ok"; });
        zkus("dvojí close", () -> { bw.close(); return "ok"; });

        // otevření výstupu na stejný soubor smaže vstup
        Files.writeString(Path.of("stejny.txt"), "a\nb\n");
        try (BufferedReader r = new BufferedReader(new FileReader("stejny.txt")); FileWriter w = new FileWriter("stejny.txt")) {
            System.out.println("čtení ze stejného souboru: " + r.readLine());
        }

        // kódování
        Files.write(Path.of("win.txt"), "žák\n".getBytes("windows-1250"));
        zkus("FileReader UTF-8 na 1250", () -> { try (BufferedReader r = new BufferedReader(new FileReader("win.txt", StandardCharsets.UTF_8))) { return r.readLine().replace('\uFFFD', '?'); } });
        zkus("Files.readAllLines na 1250", () -> Files.readAllLines(Path.of("win.txt")));
        zkus("Files.newBufferedReader na 1250", () -> { try (BufferedReader r = Files.newBufferedReader(Path.of("win.txt"))) { return r.readLine(); } });
        zkus("FileReader 1250", () -> { try (BufferedReader r = new BufferedReader(new FileReader("win.txt", Charset.forName("windows-1250")))) { return r.readLine(); } });
        zkus("InputStreamReader 1250", () -> { try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream("win.txt"), "windows-1250"))) { return r.readLine(); } });
        Files.writeString(Path.of("bom.txt"), "\uFEFF12;3\n");
        zkus("BOM", () -> { try (BufferedReader r = new BufferedReader(new FileReader("bom.txt", StandardCharsets.UTF_8))) { return Integer.parseInt(r.readLine().split(";")[0]); } });
        zkus("BOM trim", () -> Integer.parseInt("\uFEFF12".trim()));
        System.out.println("BOM bajty: " + String.format("%02X %02X %02X", "\uFEFF".getBytes("UTF-8")[0], "\uFEFF".getBytes("UTF-8")[1], "\uFEFF".getBytes("UTF-8")[2]));
        System.out.println("délka žák: " + "žák".length() + ", bajtů UTF-8 " + "žák".getBytes("UTF-8").length + ", 1250 " + "žák".getBytes("windows-1250").length);
        System.out.println("€ UTF-8 " + "€".getBytes("UTF-8").length + ", € 1250 " + "€".getBytes("windows-1250").length);
        System.out.println("znak mimo 1250: " + new String("Ω".getBytes("windows-1250"), "windows-1250"));

        // převody
        zkus("parseInt ' 5'", () -> Integer.parseInt(" 5"));
        zkus("parseInt '5.0'", () -> Integer.parseInt("5.0"));
        zkus("parseInt '+5'", () -> Integer.parseInt("+5"));
        zkus("parseInt '007'", () -> Integer.parseInt("007"));
        zkus("parseInt ''", () -> Integer.parseInt(""));
        zkus("parseInt null", () -> Integer.parseInt(null));
        zkus("parseInt 3 mld", () -> Integer.parseInt("3000000000"));
        zkus("parseDouble ' 5 '", () -> Double.parseDouble(" 5 "));
        zkus("parseDouble '3,5'", () -> Double.parseDouble("3,5"));
        zkus("parseDouble NaN", () -> Double.parseDouble("NaN"));
        zkus("parseDouble 1e3", () -> Double.parseDouble("1e3"));
        zkus("parseDouble null", () -> Double.parseDouble(null));
        zkus("valueOf('abc') boolean", () -> Boolean.parseBoolean("ano"));
        zkus("Integer 127 ==", () -> { Integer a = 127, b = 127; return a == b; });
        zkus("Integer 1000 ==", () -> { Integer a = 1000, b = 1000; return a == b; });
        zkus("unboxing null", () -> { Integer a = null; int b = a; return b; });
        zkus("(int) 3e10", () -> (int) 3e10);
        zkus("(int) NaN", () -> (int) Double.NaN);
        zkus("byte/short/int/long", () -> Byte.MIN_VALUE + ".." + Byte.MAX_VALUE + " " + Short.MIN_VALUE + ".." + Short.MAX_VALUE + " " + Integer.MIN_VALUE + ".." + Integer.MAX_VALUE + " " + Long.MIN_VALUE + ".." + Long.MAX_VALUE);
        zkus("char", () -> (int) Character.MIN_VALUE + ".." + (int) Character.MAX_VALUE);
        zkus("Double.MIN_VALUE", () -> Double.MIN_VALUE);
        zkus("Math.round(-3.5), Math.round(3.5)", () -> Math.round(-3.5) + " " + Math.round(3.5));
        zkus("46341^2", () -> 46340 * 46340 + " " + 46341 * 46341);
        zkus("dělení nulou int", () -> 5 / (args.length));

        // řetězce
        zkus("split prázdný", () -> "".split(":").length + " " + Arrays.toString("".split(":")));
        zkus("prázdný řádek [1]", () -> "".split(":")[1]);
        zkus("split |", () -> Arrays.toString("a|b".split("|")));
        zkus("split \\\\|", () -> Arrays.toString("a|b".split("\\|")));
        zkus("split úvodní mezera", () -> Arrays.toString(" 5 7".split("\\s+")));
        zkus("Sydney,22,5", () -> Arrays.toString("Sydney,22,5".split(",")));
        zkus("substring", () -> "abc".substring(2, 5));
        zkus("charAt", () -> "abc".charAt(3));
        zkus("replace", () -> { String s = "a.b.c"; return s.replace(".", "-") + " " + s.replaceAll(".", "-") + " " + s; });
        zkus("Čech/Cyril", () -> "Čech".compareTo("Zdeněk") > 0);
        zkus("Collator", () -> java.text.Collator.getInstance(Locale.forLanguageTag("cs-CZ")).compare("Čech", "Zdeněk") < 0);
        zkus("compareTo", () -> "Adam".compareTo("Bob") + " " + "10".compareTo("9") + " " + "abc".compareTo("ab"));
        zkus("StringBuilder.equals", () -> new StringBuilder("a").equals(new StringBuilder("a")));
        zkus("null +", () -> { String s = null; return s + "a"; });

        // format
        zkus("%d s double", () -> String.format("%d", 3.5));
        zkus("%f s int", () -> String.format("%f", 3));
        zkus("%s chybí", () -> String.format("%s %s", "a"));
        zkus("%.2f 1.005", () -> String.format(Locale.US, "%.2f %.0f %.1f", 1.005, 2.5, 0.25));

        // Scanner
        zkus("Scanner nextDouble cs '3.5'", () -> new Scanner("3.5").useLocale(Locale.forLanguageTag("cs-CZ")).nextDouble());
        zkus("Scanner nextDouble cs '3,5'", () -> new Scanner("3,5").useLocale(Locale.forLanguageTag("cs-CZ")).nextDouble());
        zkus("Scanner nextDouble US '3.5'", () -> new Scanner("3.5").useLocale(Locale.US).nextDouble());
        zkus("Scanner nextInt x", () -> new Scanner("x").nextInt());
        zkus("Scanner next na konci", () -> new Scanner("").next());
        zkus("Scanner nextLine na konci", () -> new Scanner("").nextLine());
        zkus("Scanner neexistující File", () -> new Scanner(new File("neni.txt")));
        zkus("Scanner neexistující Path", () -> new Scanner(Path.of("neni.txt")));
        zkus("Scanner z řetězce místo souboru", () -> new Scanner("neni.txt").next());
        zkus("FileReader složka", () -> new FileReader("."));
        zkus("FileReader neexistuje", () -> new FileReader("neni.txt"));
        zkus("Files.readAllLines neexistuje", () -> Files.readAllLines(Path.of("neni.txt")));
        zkus("FileWriter neexistující složka", () -> new FileWriter("slozka/x.txt"));
        zkus("prázdný soubor readLine", () -> { new File("prazdny.txt").createNewFile(); try (BufferedReader r = new BufferedReader(new FileReader("prazdny.txt"))) { return r.readLine(); } });
        zkus("poslední řádek bez \\n", () -> { Files.writeString(Path.of("bez.txt"), "a\nb"); String o = ""; try (BufferedReader r = new BufferedReader(new FileReader("bez.txt"))) { String l; while ((l = r.readLine()) != null) o += "[" + l + "]"; } return o; });
        zkus("chyba dvojí readLine", () -> { String o = ""; BufferedReader r = new BufferedReader(new StringReader("1\n2\n3\n")); while (r.readLine() != null) o += "[" + r.readLine() + "]"; return o; });

        // průměr z ničeho, max od nuly
        zkus("průměr 0/0 double", () -> 0.0 / 0);
        zkus("reset min u inf", () -> Double.POSITIVE_INFINITY);

        // rychlost lepení řetězce
        long t0 = System.nanoTime(); String s = ""; for (int i = 0; i < 30000; i++) s += "x"; long t1 = System.nanoTime();
        StringBuilder sb = new StringBuilder(); for (int i = 0; i < 30000; i++) sb.append("x"); long t2 = System.nanoTime();
        System.err.println("30000x += " + (t1 - t0) / 1e6 + " ms, StringBuilder " + (t2 - t1) / 1e6 + " ms");

        // finally + potlačené výjimky
        class Zdroj implements AutoCloseable { final String n; Zdroj(String n) { this.n = n; System.out.println("otevírám " + n); } public void close() { System.out.println("zavírám " + n); throw new IllegalStateException("zavření " + n); } }
        try (Zdroj a = new Zdroj("vstup"); Zdroj b = new Zdroj("výstup")) { throw new RuntimeException("v bloku"); }
        catch (RuntimeException e) { System.out.println(e.getMessage() + " potlačené " + e.getSuppressed().length); }
        zkus("Error jde chytit", () -> { try { throw new StackOverflowError("x"); } catch (Error e) { return "chyceno " + e; } });
        try (PrintWriter pw = new PrintWriter(new FileWriter("pw.txt"))) { System.out.println("PrintWriter chyba: " + pw.checkError()); }
        System.out.println(new FileNotFoundException() instanceof IOException);
        System.out.println(new NumberFormatException() instanceof IllegalArgumentException);
        System.out.println(new InputMismatchException() instanceof NoSuchElementException);
        System.out.println(new File("data/../body-small.txt").exists());
    }
}
