public class Vypocet {
    public static void main(String[] args) {
        // Počáteční hodnota výsledku
        int vysledek = 1;

        // Cyklus pro výpočet součinu čísel 10 až 1
        for (int i = 10; i >= 1; i--) {
            vysledek *= i;
        }

        // Výsledek
        System.out.println(vysledek);
        //System.out.println(10*9*8*7*6*5*4*3*2*1); 
    }
}
