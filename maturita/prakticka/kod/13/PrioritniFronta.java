import java.util.PriorityQueue;

public class PrioritniFronta {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : new int[] { 40, 10, 30, 20 }) pq.add(x);
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");    // vždy nejmenší
        System.out.println();
    }
}
