import java.util.Arrays;

public class ZasobnikPole {
    private int[] data = new int[4];
    private int pocet = 0;          // počet prvků a zároveň index prvního volného místa

    public boolean isEmpty() {
        return pocet == 0;
    }

    public void push(int value) {
        if (pocet == data.length) {
            data = Arrays.copyOf(data, 2 * data.length);    // plno, vezmi dvakrát větší
        }
        data[pocet] = value;
        pocet++;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Zásobník je prázdný");
        }
        pocet--;
        return data[pocet];
    }

    public static void main(String[] args) {
        ZasobnikPole z = new ZasobnikPole();
        for (int i = 1; i <= 5; i++) z.push(10 * i);
        System.out.println("velikost pole: " + z.data.length);
        while (!z.isEmpty()) System.out.print(z.pop() + " ");
        System.out.println();
    }
}
