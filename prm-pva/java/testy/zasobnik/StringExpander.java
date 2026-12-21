package ruzne;

public class StringExpander {
   
    static void consoleBomb(String s) {
        int level = 0;
        int zac = -1 ,kon = -1;

        for (int i=0; i<s.length(); i++) {
            // je-li to znak
            if ( (s.charAt(i)>='A') && (s.charAt(i)<='Z') ) {
                if (level == 0) { System.out.print( s.charAt(i) ); }
                else {

                }
            }

            // je-li to cislo
            if ( (s.charAt(i)>='0') && (s.charAt(i)<='9') ) {
                level++;
                if (level==1) { zac=i; }
            }


            // je-li to ; strednik
            if (s.charAt(i)==';') {
                level--;
                if (level == 0) {
                    kon=i;
                    for (int j=0; j<(s.charAt(zac)-48); j++ ) {
                        consoleBomb( s.substring(zac+1, kon) );
                    }
                }
            }
        }
    }
    
    
    
    public static void main(String[] args) {
        //consoleBomb("A2BC;D6R;E");
        consoleBomb("A8B5PQ;KKK3HHH;GG;Z");
    }
}
