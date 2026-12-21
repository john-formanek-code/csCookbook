# PRM (Java) – Numbers (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte knihovní třídu `Numbers` se statickými metodami pro práci s celými čísly.

- **Metody:**
  - Mersennovo číslo (tvar 2^k − 1), mocnina,
  - rozklad na prvočinitele (řetězec `2 * 2 * 5 …`), Eratosthenovo síto,
  - faktoriál (rekurzivně, pro záporné číslo vrací −1),
  - dokonalé, abundantní a deficientní číslo, prvočíslo,
  - palindrom (aritmeticky i přes `StringBuilder`),
  - počet cifer, ciferný součet, NSD Eukleidovým algoritmem,
  - Collatzova posloupnost (vypisuje členy),
  - kořeny kvadratické rovnice přes diskriminant,
  - Fibonacciho číslo iterativně (rekurzivní verze je zakomentovaná jako „nevhodná“).
- **Vstup/výstup:** jen parametry a návratové hodnoty. V `main` jsou pouze zakomentované testy.

**Poznámky k řešení:** Spíš tahák nebo sbírka algoritmů než řešení jedné úlohy. Chyby:
- `isPrimeNumber` zkouší dělitele jen menší než `√n`, takže čtverce prvočísel (4, 9, 25 …) vyhodnotí jako prvočísla.
- `isMersenne` nekontroluje, zda je číslo prvočíslo.
- `countDecimalPlacesDouble` nic nevrací.
- `discriminant` neošetřuje `a = 0` a pro `D < 0` vrací „0 - Nelze“.
- Některá zakomentovaná volání v `main` odkazují na metody, které neexistují (např. `isMersennePrimeNumber`).

`isMersenne` je stejný kód jako v `Prime/MersenePrime_Slider` ve složce 17.

**Typ (odhad):** sbírka malých procvičovacích úloh nebo tahák, ne 25b úloha.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Numbers.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Numbers.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
