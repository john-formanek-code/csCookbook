public class Vojak {
    private static int pocet = 0;       // jeden společný pro celou třídu

    private String jmeno;               // tohle má každý voják svoje
    private int sila;
    private int zbroj;
    private int zivoty;

    public Vojak(String jmeno, int sila, int zbroj, int zivoty) {
        if (sila < 0 || zbroj < 0) {
            throw new IllegalArgumentException("Síla a zbroj nesmí být záporné");
        }
        this.jmeno = jmeno;
        this.sila = sila;
        this.zbroj = zbroj;
        this.zivoty = zivoty;
        pocet++;
    }

    public Vojak(String jmeno) {        // nováček se základní výbavou
        this(jmeno, 10, 5, 20);
    }

    public int getZivoty() {
        return zivoty;
    }

    public int getSila() {
        return sila;
    }

    public void setSila(int sila) {
        if (sila >= 0) {                // zápornou hodnotu nepustí dovnitř
            this.sila = sila;
        }
    }

    public static int getPocet() {
        return pocet;
    }

    public void lec() {
        lec(5);
    }

    public void lec(int kolik) {
        zivoty += kolik;
    }

    public void bojuj(Vojak nepritel) {
        if (zivoty <= 0 || nepritel.zivoty <= 0) {
            System.out.println("Nelze bojovat");
            return;
        }
        int zasah = sila - nepritel.zbroj;
        if (zasah > 0) {
            nepritel.zivoty -= zasah;
        }
        zasah = nepritel.sila - zbroj;
        if (zasah > 0) {
            zivoty -= zasah;
        }
    }

    @Override
    public String toString() {
        return jmeno + ": " + zivoty;
    }
}
