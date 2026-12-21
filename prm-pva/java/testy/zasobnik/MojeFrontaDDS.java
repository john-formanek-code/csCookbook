package zasobnik;

public class MojeFrontaDDS {
    private Node qIn;
    private Node qOut;

    public MojeFrontaDDS() {
        this.qIn = null;
        this.qOut = null;
    }

    public boolean isEmpty() {
        return this.qIn == null; // staci kontrolovat jeden
    }

    public void add(int a) {
        Node tmp = new Node(a);

        if ( isEmpty() ) {
            qOut = tmp;
        } else {
            qIn.setNext( tmp ); // qIn.next = tmp;
        }
        qIn = tmp;

    }

    public int remove() {
        Node tmp = qOut;

        if ( isEmpty() ) { throw new MojeVyjimkaException(); }

        if ( qIn == qOut ) {
            // jediny prvek
            qOut = qOut.getNext();
            qIn = null;
        } else {
            // dva a vic prvku
            qOut = qOut.getNext();
        }

        return tmp.getValue();
    }

    
    public static void main(String[] args) {
        MojeFrontaDDS kybl = new MojeFrontaDDS();

        System.out.println( kybl.isEmpty() );
        kybl.add(1);
        System.out.println( kybl.isEmpty() );

    }
}
