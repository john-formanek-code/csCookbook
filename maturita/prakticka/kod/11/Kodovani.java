import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class Kodovani {
    static String bajty(String text, Charset kodovani) {
        StringBuilder sb = new StringBuilder();
        for (byte b : text.getBytes(kodovani)) {
            sb.append(String.format("%02X ", b));
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        Charset utf8 = StandardCharsets.UTF_8;
        Charset win = Charset.forName("windows-1250");
        System.out.println("UTF-8:        " + bajty("žák", utf8));
        System.out.println("Windows-1250: " + bajty("žák", win));
        System.out.println("UTF-8 čtené jako 1250: " + new String("žák".getBytes(utf8), win));
        System.out.println("1250 čtené jako UTF-8: "
                + new String("žák".getBytes(win), utf8).replace('\uFFFD', '?'));
    }
}
