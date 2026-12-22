import static org.junit.jupiter.api.Assertions.*;

// Plně kvalifikovaná anotace: tenhle test má selhat, spouští ho SelhaniTestu.
class PrvocisloTestNajdeChybu {
    @org.junit.jupiter.api.Test
    void prvocisla() {
        assertTrue(PrvocisloSChybou.jePrvocislo(2));
        assertTrue(PrvocisloSChybou.jePrvocislo(13));
    }

    @org.junit.jupiter.api.Test
    void slozenaCisla() {
        assertFalse(PrvocisloSChybou.jePrvocislo(15));
        assertFalse(PrvocisloSChybou.jePrvocislo(9));
    }
}
