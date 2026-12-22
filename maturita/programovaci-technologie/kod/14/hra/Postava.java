public abstract class Postava {
    private String jmeno;
    private int zivoty;

    public Postava(String jmeno, int zivoty) {
        this.jmeno = jmeno;
        this.zivoty = zivoty;
    }

    public abstract int utok();             // každá postava útočí jinak

    public void zautoc(Postava cil) {       // hotová metoda pro všechny
        cil.zivoty -= utok();
    }

    @Override
    public String toString() {
        return jmeno + ": " + zivoty;
    }
}
