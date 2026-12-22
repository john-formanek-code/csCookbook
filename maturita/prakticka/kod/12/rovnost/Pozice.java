import java.util.Objects;

public class Pozice {
    private int radek;
    private int sloupec;

    public Pozice(int radek, int sloupec) {
        this.radek = radek;
        this.sloupec = sloupec;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                     // tentýž objekt
        if (o == null || getClass() != o.getClass()) return false;
        Pozice jina = (Pozice) o;                       // teď už bezpečné
        return radek == jina.radek && sloupec == jina.sloupec;
    }

    @Override
    public int hashCode() {
        return Objects.hash(radek, sloupec);            // stejné atributy
    }
}
