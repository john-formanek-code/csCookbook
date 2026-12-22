import java.util.Arrays;
import java.util.Locale;

public class NejvzdalenejsiBod {
    static double vzdalenost(String radek) {
        String[] casti = radek.split(",");
        int x = Integer.parseInt(casti[0].trim());
        int y = Integer.parseInt(casti[1].trim());
        return Math.sqrt((double) x * x + (double) y * y);  // Pythagorova věta
    }

    static String nejdal(String[] radky) {
        String nejBod = null;
        double nej = -1;                    // vzdálenost nikdy není záporná
        for (String radek : radky) {
            double d = vzdalenost(radek);
            if (d > nej) {
                nej = d;                    // ulož hodnotu
                nejBod = radek;             // i to, k čemu patří
            }
        }
        return nejBod;                      // null, když nepřišel žádný bod
    }

    public static void main(String[] args) {
        String[] radky = { "-7,-10", "7,9", "16,-6", "7,-12", "13,13", "-1,-15" };
        System.out.printf("%-10s%10s%14s%10s%n", "bod", "d", "nejBod", "nej");
        for (int i = 0; i < radky.length; i++) {
            String nejBod = nejdal(Arrays.copyOf(radky, i + 1));
            System.out.printf(Locale.US, "%-10s%10.2f%14s%10.2f%n",
                    radky[i], vzdalenost(radky[i]), nejBod, vzdalenost(nejBod));
        }
    }
}
