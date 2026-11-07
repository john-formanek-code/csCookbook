public class KrizBT {
    static int level;
    static int[] kriz = new int[5];
    static int pocetTestu = 0;

    static void bt() {
        level++;

        // v urovni 3 projdi 1-8 - pokud 3 splnuje pokracuje dal
        for(int i=1; i<=8;i++){
            kriz[level] = i;
            if (test()) {
                bt();
            }
        }

        level--;
    }

    private static boolean test() {
        pocetTestu++;

        switch (level){
            case 0: return true;
            case 1: return (kriz[0] + kriz[1] == 10);
            case 2: return (kriz[0] > kriz[2]);
            case 3: return (Math.abs(kriz[0]-kriz[3])<4);
            case 4: {
                System.out.println(kriz[0] + " " + kriz[1] + " " + kriz[2] + " " + kriz[3] + " " + kriz[4]);
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){
    level = -1;
    bt();

    System.out.println("Pocet testu = " + pocetTestu);
    }
}
// dodelat vypisy a dodelat kolik testu bylo