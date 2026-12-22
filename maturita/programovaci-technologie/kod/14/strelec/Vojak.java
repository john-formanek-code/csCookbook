public class Vojak {
    private String jmeno;
    private int sila;

    public Vojak(String jmeno, int sila) {
        this.jmeno = jmeno;
        this.sila = sila;
    }

    public String getJmeno() {
        return jmeno;
    }

    public int utok() {                 // kolik zranění způsobí
        return sila;
    }

    @Override
    public String toString() {
        return jmeno + ", útok " + utok();
    }
}
