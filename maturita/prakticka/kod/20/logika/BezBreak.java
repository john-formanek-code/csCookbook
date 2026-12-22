public class BezBreak {
    static int klik(String id, int pocet) {
        switch (id) {
            case "btn_pridej":
                pocet++;
            case "btn_uber":
                pocet--;
                break;
            case "btn_reset":
                pocet = 0;
        }
        return pocet;
    }

    public static void main(String[] args) {
        System.out.println(klik("btn_pridej", 5));
        System.out.println(klik("btn_uber", 5));
        System.out.println(klik("btn_reset", 5));
    }
}
