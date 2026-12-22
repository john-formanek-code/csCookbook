public class Luk implements Zbran {
    private int sipy = 1;

    @Override
    public int poskozeni() {
        return sipy-- > 0 ? 20 : 0;
    }
}
