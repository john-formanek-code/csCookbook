public class Potomek extends Predek {
    private int cislo = 7;

    @Override
    public void vypis() {
        System.out.println("číslo " + cislo);
    }

    public static void main(String[] args) {
        Potomek p = new Potomek();
        p.vypis();
    }
}
