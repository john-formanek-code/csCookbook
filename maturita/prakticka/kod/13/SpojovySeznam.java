public class SpojovySeznam {
    private static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }

    private Node hlava;

    public void pridejNaZacatek(int value) {
        Node tmp = new Node(value);
        tmp.next = hlava;
        hlava = tmp;
    }

    public boolean obsahuje(int value) {
        for (Node n = hlava; n != null; n = n.next) {
            if (n.value == value) return true;
        }
        return false;
    }

    public boolean odeber(int value) {
        if (hlava == null) return false;
        if (hlava.value == value) {             // odebírá se první uzel
            hlava = hlava.next;
            return true;
        }
        Node pred = hlava;                      // hledá se předchůdce
        while (pred.next != null && pred.next.value != value) {
            pred = pred.next;
        }
        if (pred.next == null) return false;    // hodnota tam není
        pred.next = pred.next.next;             // uzel se přeskočí
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Node n = hlava; n != null; n = n.next) sb.append(n.value).append(" -> ");
        return sb.append("null").toString();
    }

    public static void main(String[] args) {
        SpojovySeznam s = new SpojovySeznam();
        for (int i = 4; i >= 1; i--) s.pridejNaZacatek(10 * i);
        System.out.println(s + ", obsahuje 30: " + s.obsahuje(30));
        System.out.println(s.odeber(30) + "  " + s);
        System.out.println(s.odeber(10) + "  " + s);
        System.out.println(s.odeber(99) + " " + s);
    }
}
