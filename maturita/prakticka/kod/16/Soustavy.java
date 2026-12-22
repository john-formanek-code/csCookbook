public class Soustavy {
    static final String CISLICE = "0123456789ABCDEF";

    static String zDesitkove(int n, int zaklad) {
        if (n == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(CISLICE.charAt(n % zaklad));   // zbytek = další číslice
            n = n / zaklad;
        }
        return sb.reverse().toString();              // vznikaly od konce
    }

    static int doDesitkove(String zapis, int zaklad) {
        int vysledek = 0;
        for (char c : zapis.toUpperCase().toCharArray()) {
            int cislice = CISLICE.indexOf(c);
            if (cislice < 0 || cislice >= zaklad) {
                throw new NumberFormatException("znak " + c + " do soustavy nepatří");
            }
            vysledek = vysledek * zaklad + cislice;
        }
        return vysledek;
    }

    public static void main(String[] args) {
        System.out.println(zDesitkove(156, 2) + " " + zDesitkove(156, 16) + " " + zDesitkove(156, 8));
        System.out.println(doDesitkove("10011100", 2) + " " + doDesitkove("9c", 16));
        System.out.println(Integer.toString(156, 2) + " " + Integer.parseInt("9C", 16));
        System.out.println(Integer.toBinaryString(-5) + " " + Integer.toString(-5, 2));
        try {
            doDesitkove("1021", 2);
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }
    }
}
