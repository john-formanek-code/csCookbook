public class Strelec extends Vojak {
    private int presnost;

    public Strelec(String jmeno, int presnost) {
        super(jmeno);
        this.presnost = presnost;
    }

    @Override
    public String toString() {
        return super.toString() + ", přesnost " + presnost + " %";
    }

    public static void main(String[] args) {
        System.out.println(new Vojak("Švejk"));
        System.out.println(new Strelec("Katz", 80));
    }
}
