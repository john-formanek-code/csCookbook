public class Rada {
    public static void main(String[] args) {
        Vojak[] rada = {
            new Vojak("Švejk", 10),
            new Strelec("Katz", 30, 80)
        };
        for (Vojak v : rada) {
            System.out.println(v.utok());
        }
    }
}
