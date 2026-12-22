public class Drak {
    private int sila;               // vždycky základní hodnota
    private boolean leti = false;

    public Drak(int sila) {
        this.sila = sila;
    }

    public int getSila() {
        if (leti) {
            return sila / 2;        // v letu poloviční, atribut se nemění
        }
        return sila;
    }

    public void setSila(int sila) {
        if (sila >= 0) {
            this.sila = sila;
        }
    }

    public void prepniLet() {
        leti = !leti;
    }

    public static void main(String[] args) {
        Drak d = new Drak(15);
        d.prepniLet();
        System.out.println(d.getSila());
        d.prepniLet();
        System.out.println(d.getSila());

        d.prepniLet();
        d.setSila(d.getSila() + 2);     // chyba: zapíše se letová hodnota
        d.prepniLet();
        System.out.println(d.getSila());
    }
}
