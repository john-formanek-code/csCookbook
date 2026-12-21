# PRM (Java) – CetnostZnaku (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte program, který zjistí četnost jednotlivých znaků v zadané větě (nebo větách) a výsledek uloží do souboru, který jde otevřít v MS Excel.

- **Vstup:** jeden řádek textu z konzole (výzva „Zadejte větu“).
- **Zpracování:** spočítá výskyty každého znaku včetně mezer a interpunkce, velká a malá písmena rozlišuje. Znaky pak seřadí podle kódu znaku (abecedně).
- **Výstup:** soubor `vystup.xls`. Je to text oddělený tabulátory: hlavička `Znak<TAB>_Cetnost znaku`, pak řádky `znak<TAB>Nx`. Mezera se vypisuje slovem `mezera`.
- **Ošetření chyb:** když zápis selže (např. soubor je otevřený v Excelu), vypíše „Nelze, prvne zavrete vystupni soubor!“.

**Poznámky k řešení:** Řešení funguje. Četnosti se počítají v `ArrayList<Znaky>` porovnáním přes `equals`, tedy se složitostí O(n²). `Znaky` přepisuje `equals`, ale `hashCode` ne. Výstup není skutečný soubor XLS, jen text oddělený tabulátory, který Excel otevře.

**Typ (odhad):** menší až střední úloha (vstup z konzole, výstup do souboru). 25b varianta by spíš četla text ze vstupního souboru.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Cetnost/Cetnostznakudoxls.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Cetnost/Cetnostznakudoxls.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Cetnost/Znaky.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Cetnost/Znaky.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
