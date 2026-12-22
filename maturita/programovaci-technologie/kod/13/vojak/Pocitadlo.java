public class Pocitadlo {
    public static void main(String[] args) {
        System.out.println(Vojak.getPocet());
        Vojak a = new Vojak("Švejk");
        Vojak b = new Vojak("Lukáš");
        Vojak c = a;
        a.setSila(30);
        System.out.println(Vojak.getPocet());
        System.out.println(a.getSila() + " " + b.getSila() + " " + c.getSila());
    }
}
