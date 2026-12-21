# PRM (Java) – Matrix (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok neuveden; archiv maturity 2016) |
| **Předmět** | PRM |
| **Body** | neuvedeno |
| **Typ / ostrost** | Ve složce `PRAKTICKÁ/PRM` je jen řešení (žáka nebo spolužáků), zadání se odvozuje z kódu. Ostrost nepotvrzena: může jít o přípravu na praktickou maturitu. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

_Žádný soubor se zadáním v repozitáři není, existuje jen řešení (viz níže)._

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Zadání (rekonstrukce):** Vytvořte třídu `Matrix` pro celočíselnou matici a implementujte základní maticové operace.

- **Metody:**
  - vytvoření matice `rows × cols` a naplnění náhodnými čísly `0…max−1`,
  - součet, rozdíl a součin dvou matic,
  - násobení matice číslem a transpozice,
  - `toString`: prvky oddělené tabulátorem, každý řádek matice na novém řádku.
- **Ošetření chyb:** součet a rozdíl matic různých rozměrů vyhodí `IllegalArgumentException` („Matice musi byt stejne“). Součin s nesprávnými rozměry vyhodí „Matice maji nespravny rozmer“.
- **Výstup:** `main` jen vytvoří a vypíše tři náhodné matice. Testy operací jsou zakomentované.

**Poznámky k řešení:** Kontrola rozměrů u součinu je chybná. Podle komentáře se má počet sloupců první matice rovnat počtu řádků druhé, ale kód navíc vyžaduje, aby se počet řádků první rovnal počtu sloupců druhé. Proto odmítne i platný součin, např. 2×2 · 2×6. Ostatní operace vypadají správně. V komentáři je datum 05.04.2016.

**Typ (odhad):** menší procvičovací úloha (třída s metodami, bez práce se soubory).
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Matrix.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Matrix.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
