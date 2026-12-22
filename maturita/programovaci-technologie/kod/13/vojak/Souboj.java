public class Souboj {
    public static void main(String[] args) {
        Vojak svejk = new Vojak("Švejk", 15, 5, 20);
        Vojak lukas = new Vojak("Lukáš", 12, 5, 20);
        for (int kolo = 1; kolo <= 3; kolo++) {
            svejk.bojuj(lukas);
            System.out.println(svejk + ", " + lukas);
        }
    }
}
