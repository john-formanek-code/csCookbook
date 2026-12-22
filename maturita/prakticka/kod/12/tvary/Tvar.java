public abstract class Tvar implements Zapisovatelny {
    private String nazev;

    public Tvar(String nazev) {
        this.nazev = nazev;
    }

    public abstract double obsah();     // bez těla, každý tvar počítá jinak

    @Override
    public String naRadek() {           // společné pro všechny tvary
        return nazev + ";" + obsah();
    }
}
