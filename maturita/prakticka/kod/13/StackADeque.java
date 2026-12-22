import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class StackADeque {
    public static void main(String[] args) {
        Stack<Integer> stary = new Stack<>();
        Deque<Integer> novy = new ArrayDeque<>();
        for (int i = 1; i <= 3; i++) {
            stary.push(i);
            novy.push(i);
        }
        System.out.println(stary + " " + novy);
        System.out.println(stary.pop() + " " + novy.pop());
    }
}
