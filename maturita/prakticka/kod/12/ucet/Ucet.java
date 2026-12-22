public class Ucet {
    private int zustatek;

    public Ucet(int zustatek) {
        this.zustatek = zustatek;
    }

    public void vloz(int castka) {
        zustatek += castka;
    }

    public int getZustatek() {
        return zustatek;
    }
}
