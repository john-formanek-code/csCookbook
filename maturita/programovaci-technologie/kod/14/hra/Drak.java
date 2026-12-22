public class Drak extends Postava implements Letajici {
    private int sila;
    private boolean leti = false;

    public Drak(String jmeno, int zivoty, int sila) {
        super(jmeno, zivoty);
        this.sila = sila;
    }

    @Override
    public int utok() {
        return leti ? sila / 2 : sila;      // v letu poloviční
    }

    @Override
    public void vzletni() {
        leti = true;
    }

    @Override
    public void pristan() {
        leti = false;
    }
}
