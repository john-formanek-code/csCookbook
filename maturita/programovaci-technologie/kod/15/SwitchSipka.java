public class SwitchSipka {
    enum Barva { CERVENA, ZLUTA, ZELENA }

    static String pokyn(Barva b) {
        return switch (b) {
            case CERVENA, ZLUTA -> "stůj";
            case ZELENA -> "jeď";
        };
    }

    public static void main(String[] args) {
        System.out.println(pokyn(Barva.ZLUTA) + " " + pokyn(Barva.ZELENA));
    }
}
