# PRM (Java) – Chess_SachovnicePozice (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok neuveden; archiv maturity 2016) |
| **Předmět** | PRM |
| **Body** | neuvedeno |
| **Typ / ostrost** | Ve složce `PRAKTICKÁ/PRM` je jen řešení (žáka nebo spolužáků), zadání se odvozuje z kódu. Ostrost nepotvrzena: může jít o přípravu na praktickou maturitu. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

- `PRAKTICKÁ/PRM/Chess/chessPositions.txt`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Chess/chessPositions.txt>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Zadání (rekonstrukce):** Vytvořte program, který načte ze souboru rozmístění šachových figur, ověří jeho platnost a vykreslí šachovnici na konzoli a do výstupního souboru.

- **Vstup:** soubor `chessPositions.txt`; v hlavním řešení je název pevně v kódu. Každý řádek má tvar `Figura:pole`, kde sloupec je `a–h` a řádek `1–8`. Názvy figur jsou žertovné: King, LadyPillow, Shooter, Giraffe, Tower a Pingl (král, dáma, střelec, jezdec, věž, pěšec). Přiložený soubor popisuje základní postavení: 32 řádků a na konci 7 prázdných.
  ```
  Tower:a8
  Giraffe:b8
  Shooter:c8
  King:d8
  LadyPillow:e8
  …
  Pingl:a7
  …
  Tower:a1
  …
  Pingl:h2
  ```
- **Zpracování:** uloží dvojice pole → figura do mapy. Ověří formát pole, název figury (výčet `Figures`) a že figur je nejvýše 32. Pole převede na číselné souřadnice (výčet `Positions`) a zapíše figury do pole 8×8.
- **Výstup:** šachovnice na konzoli. Do `chessRendered.txt` zapíše seznam „Figure: X at NN“ a šachovnici; existující soubor přepíše.
- **Ošetření chyb:** u neplatného záznamu vypíše na `stderr` „… Does not MATCHES“ a dál nepokračuje. Ošetřuje i chybu při vytváření výstupního souboru.

**Poznámky k řešení:** S přiloženými daty hlavní řešení funguje, má ale několik chyb:
- Regulární výraz `([a-h]|[0-8]){2}` propustí i hodnoty `aa` nebo `00`.
- Pole se indexuje `[sloupec][řádek]`, takže šachovnice vyjde transponovaná a prázdná pole se vypíší jako `null`.
- Souřadnice se vypisují jako čísla, např. `18` místo `a8`.
- Duplicitní pole se bez upozornění přepíše.

Varianta spolužáka v `reseni/Aisik/` se ptá na název vstupního i výstupního souboru. Čte jiný formát: sloupec velkým písmenem `A–H` a české názvy figur (Kral, Dama, Vez, Strelec, Jezdec, Pesec), takže s `chessPositions.txt` nefunguje. Šachovnici kreslí Unicode symboly figur na střídavých polích ■/☐. Chybějící vstupní soubor ošetří hláškou „Vstupní soubor nenalezen“, neznámou figuru ne.

**Typ (odhad):** typická 25b úloha se zpracováním souboru (vstupní soubor → kontrola → výstupní soubor).
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Chess/Chess.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Chess/Chess.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Chess/FileManager.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Chess/FileManager.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Chess/Main.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Chess/Main.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Chess/Positions.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Chess/Positions.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Chess/Aisik/Chess.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Chess/Aisik/Chess.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Chess/Aisik/Pozice.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Chess/Aisik/Pozice.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
