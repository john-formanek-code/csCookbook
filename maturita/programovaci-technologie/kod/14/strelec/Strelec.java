public class Strelec extends Vojak {
    private int presnost;               // jen nový atribut, 0 až 100

    public Strelec(String jmeno, int sila, int presnost) {
        super(jmeno, sila);             // předek vyplní svoji část
        if (presnost < 0 || presnost > 100) {
            throw new IllegalArgumentException("Přesnost musí být 0 až 100");
        }
        this.presnost = presnost;
    }

    @Override
    public int utok() {                 // totéž po svém
        return super.utok() * presnost / 100;
    }

    public void zamir() {               // nová metoda, voják ji nezná
        presnost = 100;
    }
}
