public interface Letajici {
    void vzletni();                 // samy jsou public abstract
    void pristan();

    default void preleti() {        // hotová metoda
        vzletni();
        pristan();
    }
}
