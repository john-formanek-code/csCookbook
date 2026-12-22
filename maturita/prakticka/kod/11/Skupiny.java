import java.util.*;

public class Skupiny {
    static class Souhrn {
        int pocet = 0;
        double soucet = 0;
        double min = Double.POSITIVE_INFINITY;      // cokoli je menší
        double max = Double.NEGATIVE_INFINITY;      // cokoli je větší

        void pridej(double t) {
            pocet++;
            soucet += t;
            if (t < min) min = t;
            if (t > max) max = t;
        }

        double prumer() {
            return soucet / pocet;
        }
    }

    static void pridej(Map<String, Souhrn> mapa, String mesto, double teplota) {
        Souhrn s = mapa.get(mesto);
        if (s == null) {                            // město vidím poprvé
            s = new Souhrn();
            mapa.put(mesto, s);
        }
        s.pridej(teplota);
    }

    public static void main(String[] args) {
        Map<String, Souhrn> mapa = new TreeMap<>(); // klíče seřazené
        pridej(mapa, "Praha", -3.5);
        pridej(mapa, "Dakar", 31.0);
        pridej(mapa, "Praha", 4.5);
        pridej(mapa, "Dakar", 28.4);
        pridej(mapa, "Nagano", -12.0);

        Locale cs = Locale.forLanguageTag("cs-CZ");
        System.out.printf("%-8s%6s%8s%8s%8s%n", "město", "počet", "min", "průměr", "max");
        for (Map.Entry<String, Souhrn> z : mapa.entrySet()) {
            Souhrn s = z.getValue();
            System.out.printf(cs, "%-8s%6d%8.1f%8.1f%8.1f%n",
                    z.getKey(), s.pocet, s.min, s.prumer(), s.max);
        }
    }
}
