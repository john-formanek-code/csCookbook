import java.util.HashSet;
import java.util.Set;

public class KlicObjekt {
    static class Znak {                     // má equals, ale chybí hashCode
        final char znak;
        Znak(char znak) { this.znak = znak; }
        @Override
        public boolean equals(Object o) {
            return o instanceof Znak && ((Znak) o).znak == znak;
        }
    }

    static class LepsiZnak extends Znak {
        LepsiZnak(char znak) { super(znak); }
        @Override
        public int hashCode() {
            return Character.hashCode(znak);    // stejný znak, stejný kód
        }
    }

    public static void main(String[] args) {
        Set<Znak> mnozina = new HashSet<>();
        mnozina.add(new Znak('A'));
        mnozina.add(new Znak('A'));
        System.out.println(mnozina.size() + " " + mnozina.contains(new Znak('A')));

        Set<Znak> opravena = new HashSet<>();
        opravena.add(new LepsiZnak('A'));
        opravena.add(new LepsiZnak('A'));
        System.out.println(opravena.size() + " " + opravena.contains(new LepsiZnak('A')));
    }
}
