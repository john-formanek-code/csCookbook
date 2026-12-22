public class Vojak {
    private String jmeno;
    private int sila;
    private int zbroj;
    private int zivoty;

    public Vojak(String jmeno, int sila, int zbroj, int zivoty) {
        this.jmeno = jmeno;
        this.sila = sila;
        this.zbroj = zbroj;
        this.zivoty = zivoty;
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

    public static void main(String[] args) {
        Vojak a = new Vojak("A", 25, 10, 30);
        Vojak b = new Vojak("B", 15, 5, 40);
        for (int kolo = 1; kolo <= 3; kolo++) {
            a.bojuj(b);
            System.out.println(a + ", " + b);
        }
    }
}
