public class Zamestnanec {
    private String jmeno;
    private int vek;
    private double plat;

    public Zamestnanec(String jmeno, int vek, double plat) {
        this.jmeno = jmeno;
        this.vek = vek;
        this.plat = plat;
    }

    public String getJmeno() {
        return jmeno;
    }

    public void vypisInfo() {
        System.out.println(jmeno + ", " + vek + " let, " + plat + " Kč");
    }
}
