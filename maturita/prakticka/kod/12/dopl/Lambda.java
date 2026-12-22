public class Lambda {
    interface Uprava {
        String proved(String text);
    }

    static class NaVelka implements Uprava {
        @Override
        public String proved(String text) {
            return text.toUpperCase();
        }
    }

    static void vypis(String text, Uprava u) {
        System.out.println(u.proved(text));
    }

    public static void main(String[] args) {
        vypis("ahoj", new NaVelka());
        vypis("ahoj", text -> text.toUpperCase());
        vypis("ahoj", text -> text + "!");
    }
}
