public class Podminky {
    static int utok(String druh, int sila, int presnost, boolean leti) {
        if (druh.equals("voják")) {
            return sila;
        } else if (druh.equals("střelec")) {
            return sila * presnost / 100;
        } else if (druh.equals("drak")) {
            return leti ? sila / 2 : sila;
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(utok("voják", 10, 0, false));
        System.out.println(utok("střelec", 30, 80, false));
        System.out.println(utok("drak", 40, 0, true));
        System.out.println(utok("kopiník", 25, 0, false));
    }
}
