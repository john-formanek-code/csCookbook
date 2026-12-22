public class Rozbal {
    static String rozbal(String s) {
        StringBuilder vysledek = new StringBuilder();
        int uroven = 0;
        int zacatek = 0;
        for (int i = 0; i < s.length(); i++) {
            char znak = s.charAt(i);
            if (Character.isDigit(znak)) {
                if (uroven == 0) zacatek = i;       // tady začíná vnější blok
                uroven++;
            } else if (znak == ';') {
                uroven--;
                if (uroven == 0) {                  // vnější blok skončil
                    String vnitrek = rozbal(s.substring(zacatek + 1, i));
                    vysledek.append(vnitrek.repeat(s.charAt(zacatek) - '0'));
                }
            } else if (uroven == 0) {
                vysledek.append(znak);
            }
        }
        return vysledek.toString();
    }

    public static void main(String[] args) {
        System.out.println(rozbal("2a;"));
        System.out.println(rozbal("32ab;c;"));
        System.out.println(rozbal("A69A49A;;;;").length());
    }
}
