# PRM (Java) – Josephus (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte program, který simuluje Josephův problém (vojáci v kruhu, každý n-tý je popraven) a zjistí, zda přežije pozice, kterou si zvolil hráč.

- **Vstup:** název vstupního souboru zadá uživatel na konzoli. Soubor má tři řádky s celými čísly: počet vojáků `m`, kolikátý živý voják je v každém kole popraven (`n`) a pozice hráče `p`. Například:
  ```
  41
  3
  31
  ```
- **Zpracování:** vojáci stojí v kruhu (pole `boolean`). Počítá se dokola, mrtví se přeskakují a každý `n`-tý živý je popraven, dokud nezůstane jeden.
- **Výstup:** název výstupního souboru zadá uživatel. Do souboru se zapíšou vstupní hodnoty, věta „Nebude popraven clovek na X. miste .“ a výsledek „Hrac vyhral“ nebo „Hrac prohral“.
- **Ošetření chyb:** neexistující vstupní soubor („Vstupni soubor neexistuje“) a pozice větší než počet vojáků („Nemuzu si stoupnou na vetsi pozici nez je vojaku“).

**Poznámky k řešení:** Simulace počítá správně, např. pro 41 vojáků a n = 3 přežije pozice 31. Ošetření chyb je ale slabé:
- Když vstupní soubor chybí, program po hlášce pokračuje s nulami a spadne na výjimce.
- Víc než tři řádky způsobí `ArrayIndexOutOfBoundsException`, nečíselný řádek `NumberFormatException`.
- Hodnota `n ≤ 0` se nekontroluje.

**Typ (odhad):** 25b úloha se zpracováním souboru (vstupní soubor → výpočet → výstupní soubor).
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Josephus.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Josephus.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
