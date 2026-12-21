# PRM (Java) – Morseovka (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte převodník textu do Morseovy abecedy a zpět.

- **Vstup:** text nebo řetězec v Morseově abecedě. V řešení jsou jen ukázkové konstanty `"EIS WAS HERE"` a `"./../...//.--/.-/...//...././.-././"`.
- **Zpracování:**
  - *Text → Morse:* písmena `A–Z` a `a–z` převede podle tabulky a za každý znak přidá `/`, takže mezera mezi slovy dá `//`.
  - *Morse → text:* prochází binární strom (tečka = index·2, čárka = index·2+1) a podle výsledného indexu vybere znak z tabulky. `//` převede na mezeru.
- **Výstup:** přeložený řetězec jako návratová hodnota metody.
- **Ošetření chyb:** jen částečné. Neobsazené pozice stromu vrátí `?` a ostatní znaky se při kódování bez upozornění vynechají.

**Poznámky k řešení:** Řešení je neúplné: chybí `main` i vstup a výstup. Tabulka pro kódování obsahuje číslice, kód je ale nepoužívá. Dekodér zvládne jen znaky s nejvýše 4 symboly, delší kódy (číslice) vyhodí `ArrayIndexOutOfBoundsException`. Parametr `array` se nepoužívá a výstup končí mezerou navíc.

**Typ (odhad):** menší procvičovací úloha. Mohlo by jít o jádro úlohy, která překládá soubor do souboru; ta by pak byla za 25 bodů.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Morseovka/MorseToText.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Morseovka/MorseToText.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Morseovka/TextToMorse.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Morseovka/TextToMorse.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
