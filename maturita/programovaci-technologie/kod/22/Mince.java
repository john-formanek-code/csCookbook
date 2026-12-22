import java.util.*;
import java.util.function.IntUnaryOperator;

public class Mince {
    static final int[] MINCE = { 4, 3, 1 };             // od největší
    static long kroku;                                  // kolik práce to dalo

    static int hrubaSila(int castka) {
        int nejmene = castka;                           // samé jedničky
        for (int ctyrky = 0; ctyrky <= castka / 4; ctyrky++) {
            for (int trojky = 0; trojky <= castka / 3; trojky++) {
                for (int jednicky = 0; jednicky <= castka; jednicky++) {
                    kroku++;
                    if (4 * ctyrky + 3 * trojky + jednicky == castka) {
                        nejmene = Math.min(nejmene, ctyrky + trojky + jednicky);
                    }
                }
            }
        }
        return nejmene;
    }

    static List<Integer> vybrane = new ArrayList<>();   // rozdělané řešení
    static List<Integer> nejlepsi;                      // zatím nejlepší hotové

    static void zkousej(int zbyva, int odKtere) {
        kroku++;
        if (zbyva == 0) {                               // zaplaceno
            nejlepsi = new ArrayList<>(vybrane);
            return;
        }
        for (int i = odKtere; i < MINCE.length; i++) {
            if (MINCE[i] > zbyva) continue;             // přeplatek, zkus menší
            if (nejlepsi != null && vybrane.size() + 1 >= nejlepsi.size()) return;
            vybrane.add(MINCE[i]);                      // zkus minci
            zkousej(zbyva - MINCE[i], i);
            vybrane.remove(vybrane.size() - 1);         // vrať ji zpátky
        }
    }

    static int hladove(int castka) {
        int pocet = 0;
        for (int mince : MINCE) {
            kroku++;
            pocet += castka / mince;                    // kolik se jich vejde
            castka %= mince;                            // kolik zbývá
        }
        return pocet;
    }

    static int rozdel(int castka) {
        kroku++;
        for (int mince : MINCE) {
            if (castka == mince) return 1;              // stačí jedna mince
        }
        int nejmene = castka;
        for (int cast = 1; cast <= castka / 2; cast++) {
            nejmene = Math.min(nejmene, rozdel(cast) + rozdel(castka - cast));
        }
        return nejmene;
    }

    static int tabulka(int castka) {
        int[] pocet = new int[castka + 1];              // pocet[0] = 0
        for (int c = 1; c <= castka; c++) {
            pocet[c] = c;                               // samé jedničky
            for (int mince : MINCE) {
                kroku++;
                if (mince <= c) {
                    pocet[c] = Math.min(pocet[c], pocet[c - mince] + 1);
                }
            }
        }
        return pocet[castka];
    }

    static int backtrack(int castka) {
        nejlepsi = null;
        zkousej(castka, 0);
        return nejlepsi.size();
    }

    static String mer(IntUnaryOperator postup, int castka) {
        kroku = 0;
        return postup.applyAsInt(castka) + " / " + kroku;
    }

    public static void main(String[] args) {
        for (int c : new int[] { 6, 12, 18, 24 })
            System.out.println(c + ": " + mer(Mince::hrubaSila, c) + "   " + mer(Mince::backtrack, c) + "   "
                + mer(Mince::hladove, c) + "   " + mer(Mince::rozdel, c) + "   " + mer(Mince::tabulka, c));
        System.out.println("96: backtrack " + mer(Mince::backtrack, 96) + ", tabulka " + mer(Mince::tabulka, 96));
    }
}
