public class Presnost {
    public static void main(String[] args) {
        System.out.println(Long.MAX_VALUE);
        System.out.println(Double.MAX_VALUE);
        double velke = 1e16;
        System.out.println(velke + 1 == velke);     // jednička se ztratila
        System.out.println(new java.math.BigDecimal("0.1")
                .add(new java.math.BigDecimal("0.2")));
        System.out.println(java.math.BigInteger.TWO.pow(100));
        String smajlik = "a\uD83D\uDE00";
        System.out.println(smajlik.length() + " "
                + smajlik.codePointCount(0, smajlik.length()));
    }
}
