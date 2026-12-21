public class Deleni {
    public static void main(String[] args) {
        int zaklad = 1;
        int delitel = 7;
        int zbytek = zaklad;
        String vysledek = "0,"; //format

        for (int i = 0; i < 500; i++) {
            zbytek *= 10;
            int cifra = zbytek / delitel;
            vysledek += cifra;
            zbytek %= delitel;
        }

        System.out.println(vysledek); 
        //perioda,by mela byt..
    }
}
