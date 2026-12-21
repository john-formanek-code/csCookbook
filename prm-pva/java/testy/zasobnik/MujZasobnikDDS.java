package zasobnik;

import java.util.Scanner;

public class MujZasobnikDDS {
    private Node vrchol;

    public MujZasobnikDDS() {
        this.vrchol = null;
    }

    public boolean isEmpty() {
        return (this.vrchol == null);
    }

    public void push(int dejToTam) {
        // prvni krok, vytvor Node a napln
        Node tmp = new Node(dejToTam);

        // druhy krok, POZOR,
        tmp.setNext(vrchol); // tmp.next = vrchol;

        // treti krok, nastaveni noveho vrcholu
        vrchol = tmp;

        // samo se to: promenna tmp zanikne
    }

    public int pop() {
        // prvni krok, zazalohuj vrchol
        Node tmp = vrchol;

        // druhy krok, zmen vrchol
        vrchol = vrchol.getNext();
        
        // ze zalohy vycti value
        return tmp.getValue();

        // v JAVA samoseto: ukazatel tmp se zrusi, objekt sam zanikne
        // POZOR v C++ by nastal memory leak
        // POZOR v C++ musime napsat "free(tmp);"
    }

    public int peek() { return vrchol.getValue(); }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MujZasobnikDDS zas = new MujZasobnikDDS();

        System.out.println( zas.isEmpty() );
        zas.push(400);
        System.out.println( zas.isEmpty() );
        System.out.println( zas.peek() );

        for (int i=0; i<5_000_000; i++) {
            zas.push(7*i);
        }
        System.out.println( zas.peek() + "**********");

        while ( !zas.isEmpty() ) { zas.pop(); } 
        System.out.println( zas.isEmpty() );

        // pokus -- odber z prazdneho zas
        zas.pop();
        // skoncilo to chybou/vyjimkou

        // sc.nextLine();
    }
}

