public class Vojak {
    private Zbran zbran;                // voják zbraň má

    public Vojak(Zbran zbran) {
        this.zbran = zbran;
    }

    public void setZbran(Zbran zbran) { // přezbrojení za běhu
        this.zbran = zbran;
    }

    public int utok() {
        return zbran.poskozeni();       // rozhodne zbraň
    }

    public static void main(String[] args) {
        Vojak svejk = new Vojak(new Luk());
        System.out.println(svejk.utok() + " " + svejk.utok());
        svejk.setZbran(new Mec());
        System.out.println(svejk.utok());
    }
}
