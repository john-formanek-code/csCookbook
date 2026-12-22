public class Vojak extends Postava {
    private int sila;

    public Vojak(String jmeno, int zivoty, int sila) {
        super(jmeno, zivoty);
        this.sila = sila;
    }

    @Override
    public int utok() {
        return sila;
    }
}
