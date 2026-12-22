public class ZasobnikSeznam {
    private static class Node {
        int value;                  // uložená hodnota
        Node next;                  // odkaz na prvek pod ním
        Node(int value) { this.value = value; }
    }

    private Node vrchol;            // null = prázdný zásobník

    public boolean isEmpty() {
        return vrchol == null;
    }

    public void push(int value) {
        Node tmp = new Node(value);
        tmp.next = vrchol;          // 1. nový prvek ukáže na starý vrchol
        vrchol = tmp;               // 2. teprve potom se přesune vrchol
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Zásobník je prázdný");
        }
        int value = vrchol.value;   // 1. zapamatuj hodnotu
        vrchol = vrchol.next;       // 2. vrcholem je prvek pod ním
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Zásobník je prázdný");
        }
        return vrchol.value;
    }

    public static void main(String[] args) {
        ZasobnikSeznam z = new ZasobnikSeznam();
        z.push(10);
        z.push(20);
        z.push(30);
        System.out.println(z.pop() + " " + z.peek() + " " + z.pop() + " " + z.pop());
        try {
            z.pop();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
