import java.util.Arrays;

public class Znamky {
    private int[] znamky = { 1, 2, 2 };

    public int[] getZnamky() {
        return znamky;                  // vydá skutečné pole
    }

    public int[] getKopie() {
        return Arrays.copyOf(znamky, znamky.length);
    }

    public static void main(String[] args) {
        Znamky z = new Znamky();
        z.getKopie()[0] = 5;
        System.out.println(Arrays.toString(z.znamky));
        z.getZnamky()[0] = 5;
        System.out.println(Arrays.toString(z.znamky));
    }
}
