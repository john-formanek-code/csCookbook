public class Kniha implements Comparable<Kniha> {
    private final String nazev;
    private final int cena;

    public Kniha(String nazev, int cena) {
        this.nazev = nazev;
        this.cena = cena;
    }

    public String getNazev() { return nazev; }
    public int getCena() { return cena; }

    // záporné číslo: this patří před jina, nula: nastejno, kladné: za ni
    @Override
    public int compareTo(Kniha jina) {
        return Integer.compare(this.cena, jina.cena);
    }

    @Override
    public String toString() { return nazev + " " + cena; }
}
