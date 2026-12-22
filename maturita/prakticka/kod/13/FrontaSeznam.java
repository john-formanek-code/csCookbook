public class FrontaSeznam {
    private static class Node {
        int value;
        Node next;                  // odkaz na prvek, který přišel po něm
        Node(int value) { this.value = value; }
    }

    private Node qOut;              // první, odtud se odebírá
    private Node qIn;               // poslední, sem se přidává

    public boolean isEmpty() {
        return qIn == null;         // stačí kontrolovat jeden odkaz
    }

    public void add(int value) {
        Node tmp = new Node(value);
        if (isEmpty()) {
            qOut = tmp;             // jediný prvek je první i poslední
        } else {
            qIn.next = tmp;         // dosavadní poslední ukáže na nový
        }
        qIn = tmp;
    }

    public int remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Fronta je prázdná");
        }
        int value = qOut.value;
        qOut = qOut.next;
        if (qOut == null) {
            qIn = null;             // odešel poslední prvek
        }
        return value;
    }

    public static void main(String[] args) {
        FrontaSeznam f = new FrontaSeznam();
        f.add(10);
        f.add(20);
        System.out.print(f.remove() + " ");
        System.out.print(f.remove() + " ");
        System.out.print(f.isEmpty() + " ");
        f.add(30);
        System.out.println(f.remove());
    }
}
