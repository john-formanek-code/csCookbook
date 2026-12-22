import static org.junit.jupiter.api.Assertions.*;

// Plně kvalifikovaná anotace: tenhle test má selhat, spouští ho SelhaniTestu.
class HraniceTest {
    @org.junit.jupiter.api.Test
    void beznaHodnota() { assertEquals(2, ZnamkovaniSChybou.znamka(80)); }

    @org.junit.jupiter.api.Test
    void hraniceJednicky() { assertEquals(1, ZnamkovaniSChybou.znamka(90)); }
}
