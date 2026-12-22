public class VojakVRade {
    private String jmeno;
    private VojakVRade dalsi;               // voják za mnou, null = nikdo

    public VojakVRade(String jmeno, VojakVRade dalsi) {
        this.jmeno = jmeno;
        this.dalsi = dalsi;
    }

    public int pocetOdMe() {
        if (dalsi == null) {
            return 1;                       // poslední počítá jen sebe
        }
        return 1 + dalsi.pocetOdMe();       // zeptá se toho za sebou
    }

    public static void main(String[] args) {
        VojakVRade katz = new VojakVRade("Katz", null);
        VojakVRade lukas = new VojakVRade("Lukáš", katz);
        VojakVRade svejk = new VojakVRade("Švejk", lukas);
        System.out.println(svejk.pocetOdMe() + " " + katz.pocetOdMe());
    }
}
