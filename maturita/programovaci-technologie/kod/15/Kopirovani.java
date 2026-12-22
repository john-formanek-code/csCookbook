public class Kopirovani {
    public static void main(String[] args) {
        for (int n = 1000; n <= 4000; n *= 2) {
            String text = "";
            long kopii = 0;
            for (int i = 0; i < n; i++) {
                kopii += text.length();     // tolik znaků se musí opsat
                text += "x";
            }

            StringBuilder sb = new StringBuilder();
            long kopiiSb = 0;
            int kapacita = sb.capacity();
            for (int i = 0; i < n; i++) {
                sb.append("x");
                if (sb.capacity() != kapacita) {    // pole se zvětšilo
                    kopiiSb += i;
                    kapacita = sb.capacity();
                }
            }
            System.out.printf("%5d znaků:  += opíše %8d,  StringBuilder %5d%n",
                    n, kopii, kopiiSb);
        }
    }
}
