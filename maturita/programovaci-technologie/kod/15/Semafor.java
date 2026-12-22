public enum Semafor {
    CERVENA(30), ZELENA(25), ZLUTA(3);

    private final int sekundy;              // údaj ke každé hodnotě

    private Semafor(int sekundy) {
        this.sekundy = sekundy;
    }

    public int getSekundy() {
        return sekundy;
    }

    public Semafor dalsi() {
        switch (this) {
            case CERVENA: return ZELENA;
            case ZELENA:  return ZLUTA;
            default:      return CERVENA;
        }
    }

    public static void main(String[] args) {
        int cyklus = 0;
        for (Semafor s : Semafor.values()) {
            System.out.println(s + " " + s.getSekundy() + " s, pak " + s.dalsi());
            cyklus += s.getSekundy();
        }
        System.out.println("celkem " + cyklus + " s");
    }
}
