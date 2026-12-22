public class Zasobnik<T> {                  // T se určí až při použití
    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T value, Node<T> next) { this.value = value; this.next = next; }
    }

    private Node<T> vrchol;

    public void push(T value) {
        vrchol = new Node<>(value, vrchol);
    }

    public T pop() {
        if (vrchol == null) throw new IllegalStateException("Zásobník je prázdný");
        T value = vrchol.value;
        vrchol = vrchol.next;
        return value;
    }

    public static void main(String[] args) {
        Zasobnik<String> slova = new Zasobnik<>();
        slova.push("ahoj");
        slova.push("svete");
        String s = slova.pop();             // bez přetypování
        Zasobnik<Integer> cisla = new Zasobnik<>();
        cisla.push(7);
        System.out.println(s + " " + (cisla.pop() + 1));
        // cisla.push("sedm");  -> chyba už při překladu
    }
}
