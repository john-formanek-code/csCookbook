public class Balon implements Letajici {
    @Override
    public void vzletni() {
        System.out.println("balón stoupá");
    }

    @Override
    public void pristan() {
        System.out.println("balón klesá");
    }
}
