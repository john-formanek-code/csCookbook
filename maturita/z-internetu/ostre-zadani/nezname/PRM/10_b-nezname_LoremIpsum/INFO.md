# PRM (Java) – LoremIpsum (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte generátor textu Lorem ipsum. Podle volby uživatele vygeneruje náhodná slova, věty nebo odstavce ze slovníku načteného ze souboru.

- **Vstup:**
  - slovník `LoremIpsum.txt`: název je pevně v kódu, jedno slovo na řádek; v archivu soubor není,
  - z konzole název výstupního souboru,
  - volba v menu (1 = slova, 2 = věty, 3 = odstavce),
  - potřebné počty: slov, vět, slov ve větě, odstavců, vět v odstavci.
- **Zpracování:** slova vybírá ze slovníku náhodně. Věta začíná velkým písmenem a končí tečkou. Odstavec obsahuje zadaný počet vět a končí novým řádkem.
- **Výstup:** vygenerovaný text na konzoli a do zvoleného výstupního souboru.
- **Ošetření chyb:** chybějící slovník („Vstupni soubor nenalezen.“).

**Poznámky k řešení:** V zásadě funguje. Při neplatné volbě v menu se nic nezapíše a výstupní soubor zůstane neuzavřený. Nečíselný vstup vyhodí `InputMismatchException`. Věta zadaná jako jednoslovná má ve skutečnosti dvě slova a prázdný slovník vyhodí výjimku.

**Typ (odhad):** 25b úloha se zpracováním souboru (slovník ze souboru → generování → výstupní soubor).
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/LoremIpsum.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/LoremIpsum.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
