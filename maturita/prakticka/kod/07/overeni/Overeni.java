import java.util.Locale;

/** Kontrolní výpočty k tématu 07: součty tabulky, čísla stran po oddílech, počty dopisů a štítků. */
public class Overeni {
    public static void main(String[] args) {
        Locale cz = new Locale("cs", "CZ");
        String[] provoz = {"A", "B", "C", "D"};
        double[][] vynosy = {
            {25.6, 89.95, 105.1, 57.22},
            {100.2, 25.6, 105, 45.63},
            {56, 89.3, 78.6, 123.01},
            {105.2, 99.9, 45.2, 58}};
        for (int i = 0; i < provoz.length; i++) {
            double soucet = 0;
            for (double v : vynosy[i]) soucet += v;
            System.out.printf(cz, "%s: soucet %.2f, prumer %.2f, s rokem 2002 %.2f%n",
                provoz[i], soucet, soucet / 4, soucet + 2002);
        }

        // titulní list, obsah, text, přílohy; true = číslování začíná znovu od 1
        String[] oddil = {"titul", "obsah", "text", "prilohy"};
        int[] stran = {1, 2, 10, 3};
        boolean[] znovu = {true, true, true, false};
        int celkem = 0;
        for (int s : stran) celkem += s;
        int fyzicka = 0, cislo = 0;
        for (int i = 0; i < oddil.length; i++) {
            if (znovu[i]) cislo = 0;
            int odF = fyzicka + 1, odC = cislo + 1;
            fyzicka += stran[i];
            cislo += stran[i];
            System.out.printf("%s: listy %d-%d, PAGE %d-%d, SECTIONPAGES %d, NUMPAGES %d%n",
                oddil[i], odF, fyzicka, odC, cislo, stran[i], celkem);
        }
        System.out.println("NUMPAGES - 3 = " + (celkem - 3));

        // hromadná korespondence
        int prijemcu = 100, naArchu = 24;
        int archu = (prijemcu + naArchu - 1) / naArchu;
        System.out.println("archu: " + archu + ", na poslednim: " + (prijemcu - (archu - 1) * naArchu));

        // šířka textu na A4 s okraji 2,5 cm
        System.out.printf(cz, "sirka textu: na vysku %.1f cm, na sirku %.1f cm%n", 21 - 5.0, 29.7 - 5.0);
    }
}
