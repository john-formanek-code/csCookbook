public class Vojak {
    int zivoty = 20;
    int[] naboje = { 5, 5 };            // náboje ve dvou zásobnících

    Vojak() {
    }

    Vojak(Vojak vzor) {                 // kopírovací konstruktor
        zivoty = vzor.zivoty;
        naboje = vzor.naboje;           // zkopíruje se jen odkaz na pole
    }

    public static void main(String[] args) {
        Vojak a = new Vojak();
        Vojak b = new Vojak(a);
        b.zivoty = 1;
        b.naboje[0] = 0;
        System.out.println(a.zivoty + " " + a.naboje[0]);
    }
}
