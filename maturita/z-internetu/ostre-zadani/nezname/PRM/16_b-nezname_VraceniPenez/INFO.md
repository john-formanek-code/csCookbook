# PRM (Java) – VraceniPenez (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte program, který pro zadanou částku v celých korunách určí, jakými bankovkami a mincemi ji vrátit s co nejmenším počtem kusů.

- **Vstup:** částka z konzole („Zadejte castku pro vraceni(v celych korunach):“).
- **Zpracování:** hladový algoritmus s českými hodnotami 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2 a 1 Kč.
- **Výstup:** na konzoli „Vracene bankovky:“ a řádky `hodnota - počet` jen pro použité hodnoty.
- **Ošetření chyb:** žádné.

**Poznámky k řešení:** Pro kladné částky funguje; „Odladeno“ v názvu znamená odladěnou verzi. Záporná částka způsobí nekonečnou smyčku (`while (castka != 0)`) a nečíselný vstup `InputMismatchException`. Vnější smyčka `while` je zbytečná.

**Typ (odhad):** menší procvičovací úloha (konzole).
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/VraceniPenezOdladeno.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VraceniPenezOdladeno.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
