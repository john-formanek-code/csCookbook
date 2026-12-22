import java.nio.charset.Charset;

public class Kodovani {
    static String bajty(String text, String kodovani) {
        StringBuilder sb = new StringBuilder();
        for (byte b : text.getBytes(Charset.forName(kodovani))) {
            sb.append(String.format("%02X ", b));
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        for (String k : new String[] {"UTF-8", "windows-1250", "ISO-8859-2"}) {
            System.out.println(k + ": " + bajty("žák", k));
        }
        byte[] utf8 = "žák".getBytes(Charset.forName("UTF-8"));
        System.out.println("UTF-8 čtené jako windows-1250: "
                + new String(utf8, Charset.forName("windows-1250")));
    }
}
