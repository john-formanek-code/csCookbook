public class Soustavy {
    /** Číslice jsou koeficienty polynomu, základ je bod, do kterého se dosazuje. */
    static int naCislo(String zapis, int zaklad) {
        int s = 0;
        for (int i = 0; i < zapis.length(); i++) {
            s = s * zaklad + Character.digit(zapis.charAt(i), zaklad);
        }
        return s;
    }

    public static void main(String[] args) {
        System.out.println(naCislo("11010", 2) + " " + naCislo("2F", 16));
    }
}
