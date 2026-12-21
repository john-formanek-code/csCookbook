public class Urok {
    public static void main(String[] args) {

        double cilovaCastka = 1234567; 
        double zustatek = 0;            
        double rocniVklad = 10000;
        double urok = 0.025;            
        int roky = 0;

        while (zustatek <= cilovaCastka) {
            zustatek += rocniVklad;
            zustatek *= (1 + urok);
            roky++; //s kazdym cyklem +1
            System.out.println("Rok " + roky + ": " + zustatek + " Kč");
        }
        System.out.println("Trvá " + roky + " roků, než dosáhnu " + cilovaCastka + " Kč");
    }
}
