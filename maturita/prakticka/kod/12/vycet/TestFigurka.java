public class TestFigurka {
    public static void main(String[] args) {
        String[] radky = { "Vez:a8", "pesec:b7", "Zirafa:c1" };
        for (String radek : radky) {
            String[] casti = radek.split(":");
            Figurka f = Figurka.zTextu(casti[0]);
            if (f == null) {
                System.out.println("neznámá figurka: " + casti[0]);
                continue;
            }
            System.out.println(casti[1] + " " + f.getZnak() + " " + f);
        }
    }
}
