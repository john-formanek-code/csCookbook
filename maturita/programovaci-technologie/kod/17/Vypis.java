public class Vypis {
    public static void main(String[] args) {
        String[] znamky = { "1", "2", "x" };
        System.out.println(prumer(znamky));
    }

    static double prumer(String[] znamky) {
        int soucet = 0;
        for (String z : znamky) {
            soucet += Integer.parseInt(z);
        }
        return (double) soucet / znamky.length;
    }
}
