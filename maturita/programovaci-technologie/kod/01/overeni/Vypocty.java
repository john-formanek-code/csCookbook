import java.nio.charset.Charset;
import java.util.*;

/** Přepočet všech čísel, která jsou v otázce 1. */
public class Vypocty {
    static final double MI = 1024 * 1024;
    static void p(String f, Object... a) { System.out.println(String.format(Locale.ROOT, f, a)); }

    record Uzel(int c, String z, Uzel l, Uzel r) {}
    static void kody(Uzel u, String k, Map<String, String> m) {
        if (u.l == null) { m.put(u.z, k); return; }
        kody(u.l, k + "0", m); kody(u.r, k + "1", m);
    }

    public static void main(String[] a) {
        long fhd = 1920L * 1080 * 24 / 8;
        p("FHD obrázek: %d B = %.2f MB = %.2f MiB; pixelů %d", fhd, fhd / 1e6, fhd / MI, 1920 * 1080);
        p("FHD 8 bitů: %d B, 32 bitů: %d B, 4K 24 b: %d B, pixelů 4K/FHD %d", 1920L * 1080, 1920L * 1080 * 4,
                3840L * 2160 * 3, 3840L * 2160 / (1920 * 1080));
        long x = Math.round(10 / 2.54 * 300), y = Math.round(15 / 2.54 * 300);
        p("10x15 cm na 300 DPI: %d x %d = %d px, %d B = %.2f MB", x, y, x * y, x * y * 3, x * y * 3 / 1e6);
        p("150 DPI: %d x %d, poměr pixelů %.2f", Math.round(10 / 2.54 * 150), Math.round(15 / 2.54 * 150), 4.0);
        p("FHD na 300 DPI: %.1f x %.1f cm; na 72 DPI: %.1f cm", 1920 / 300.0 * 2.54, 1080 / 300.0 * 2.54, 1920 / 72.0 * 2.54);
        long cd = 44100L * 16 * 2;
        p("CD: %d b/s, 3 minuty %d B = %.2f MB = %.2f MiB", cd, cd * 180 / 8, cd * 180 / 8 / 1e6, cd * 180 / 8 / MI);
        p("MP3 128: %d B = %.2f MB, poměr %.2f; 192: %.2f", 128000L * 180 / 8, 128000L * 180 / 8 / 1e6, cd / 128000.0, cd / 192000.0);
        p("80 minut CD: %.1f MB; 6,5 h WAV: %.2f GiB", cd * 80 * 60 / 8 / 1e6, cd * 6.5 * 3600 / 8 / MI / 1024);
        long s24 = 48000L * 24 * 2 * 60 / 8;
        p("24 bit 48 kHz stereo minuta: %d B = %.2f MB = %.2f MiB", s24, s24 / 1e6, s24 / MI);
        for (int f : new int[] {25, 50}) p("FHD video %d sn/s: %d B/s = %.2f Gb/s, minuta %.2f GB, hodina %.1f GB", f, fhd * f, fhd * f * 8 / 1e9, fhd * f * 60 / 1e9, fhd * f * 3600 / 1e9);
        p("8 Mb/s: minuta %.0f MB, hodina %.1f GB, poměr k 25 sn/s %.1f", 8e6 * 60 / 8 / 1e6, 8e6 * 3600 / 8 / 1e9, fhd * 25 * 8 / 8e6);
        p("5 Mb/s, 90 min: %.3f GB", 5e6 * 90 * 60 / 8 / 1e9);
        for (int n : new int[] {8, 10, 16, 24}) p("SNR %d b: %.2f dB, úrovní %d", n, 6.02 * n + 1.76, 1L << n);
        p("alias 34100 při 44100: %d; 5000 při 8000: %d; perioda 44,1 kHz %.1f us", 44100 - 34100, 8000 - 5000, 1e6 / 44100);
        p("vzorků na periodu: 100 Hz %.0f, 1 kHz %.1f, 10 kHz %.2f, 20 kHz %.3f", 441.0, 44.1, 4.41, 2.205);
        p("500 GB = %.1f GiB; 1 TB = %.0f GiB", 500e9 / MI / 1024, 1e12 / MI / 1024);
        p("352,8 / 44,1 = %.0f; 96/44,1 = %.3f", 352.8 / 44.1, 96 / 44.1);
        for (int n : new int[] {1, 4, 8, 16, 24, 32, 48}) p("2^%d = %d", n, 1L << n);
        p("barvy 10 b na složku: %d", 1L << 30);
        p("4:4:4 = %d, 4:2:2 = %d, 4:2:0 = %d vzorků na 8 px", 24, 16, 12);
        String cz = "ščťžýáíéěřďňúůóŠČŤŽÝÁÍÉĚŘĎŇÚŮÓ"; StringBuilder d = new StringBuilder();
        for (char c : cz.toCharArray()) {
            String t = "" + c; byte w = t.getBytes(Charset.forName("windows-1250"))[0], i = t.getBytes(Charset.forName("ISO-8859-2"))[0];
            if (w != i) d.append(String.format("%s w=%02X iso=%02X; ", t, w, i));
            if (t.getBytes(Charset.forName("UTF-8")).length != 2) d.append("NENI 2 B ");
        }
        p("rozdíly windows-1250 a ISO 8859-2: %s", d);
        p("€ v UTF-8 %d B, emoji %d B", "€".getBytes(Charset.forName("UTF-8")).length, new String(Character.toChars(0x1F600)).getBytes(Charset.forName("UTF-8")).length);
        // Huffman podle dat z P79, s. 35
        Map<String, Integer> c = new TreeMap<>(Map.of("a", 4, "b", 7, "c", 12, "d", 9, "e", 10));
        List<Uzel> q = new ArrayList<>(); c.forEach((k, v) -> q.add(new Uzel(v, k, null, null)));
        while (q.size() > 1) {
            q.sort(Comparator.comparingInt(Uzel::c)); Uzel l = q.remove(0), r = q.remove(0);
            p("spoj %s %d + %s %d = %d", l.z, l.c, r.z, r.c, l.c + r.c); q.add(new Uzel(l.c + r.c, l.z + r.z, l, r));
        }
        Map<String, String> h = new TreeMap<>(); kody(q.get(0), "", h);
        Map<String, String> u = Map.of("a", "111", "b", "110", "c", "0", "d", "101", "e", "100");
        int sh = 0, su = 0; for (String k : c.keySet()) { sh += c.get(k) * h.get(k).length(); su += c.get(k) * u.get(k).length(); }
        StringBuilder t1 = new StringBuilder(), t2 = new StringBuilder(); for (char z : "abeced".toCharArray()) { t1.append(h.get("" + z)); t2.append(u.get("" + z)); }
        p("Huffman %s, všech 42 znaků %d b; tabulka P79 %d b; pevné 3 bity %d b", h, sh, su, 42 * 3);
        p("abeced: Huffman %s = %d b, P79 %s = %d b", t1, t1.length(), t2, t2.length());
    }
}
