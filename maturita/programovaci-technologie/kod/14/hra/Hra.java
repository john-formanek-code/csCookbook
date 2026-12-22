public class Hra {
    public static void main(String[] args) {
        Drak drak = new Drak("Šmak", 100, 40);
        Vojak svejk = new Vojak("Švejk", 60, 10);
        Postava[] postavy = { svejk, drak };
        Letajici[] letci = { drak, new Balon() };

        for (Letajici l : letci) {
            l.vzletni();
        }
        for (Postava p : postavy) {
            System.out.println(p + ", útok " + p.utok());
        }
        svejk.zautoc(drak);
        drak.zautoc(svejk);
        System.out.println(svejk + ", " + drak);
        letci[1].preleti();
    }
}
