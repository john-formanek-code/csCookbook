# PVA 15b – cvičné PHP úlohy autora (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok nelze určit (jen řešení bez screenshotu zadání)) |
| **Předmět** | PVA |
| **Body** | 15b (podle složky `PVA/15b/`) |
| **Typ / ostrost** | Žákova cvičná řešení (příprava na 15b úlohu), zadání odvozena z kódu. Nejde o potvrzená ostrá zadání. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

_Žádný soubor se zadáním v repozitáři není, existuje jen řešení (viz níže)._

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

Sbírka 21 cvičných skriptů. Kromě `Co_se_muze_objevit_v_15.php` je každý jednostránkový formulář, který se odesílá sám na sebe (POST) a vypíše výsledek pod formulář. Co který skript řeší:

- `Automat_VraceniPenez.php`: „Automat na vraceni bankovek a minci“. Částku v celých Kč rozloží na co nejméně bankovek a mincí (5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1) a vypíše „Vracene bankovky:“ a řádky „hodnota - počet“.
- `Cif_soucet.php`: ciferný součet a počet cifer zadaného čísla („Ciferný součet je: …“, „Počet cifer: …“).
- `Collatz.php`: Collatzova posloupnost (3n + 1) pro zadané číslo; vypíše všechny členy až k 1, „Maximum je: …“ a „Počet Průchodů je: …“.
- `Co_se_muze_objevit_v_15.php`: bez formuláře a bez výstupu, jen knihovna funkcí „co se může objevit v 15b“: faktoriál, ciferný součet, počet cifer, převod do dvojkové a desítkové soustavy, prvočíselný rozklad, Collatz a třídicí algoritmy (quicksort, bubble, insert, select sort).
- `EratosthenovoSito.php`: Eratosthenovo síto; vypíše prvočísla do zadaného maxima do tabulky po 10 v řádku.
- `Euklides.php`: největší společný dělitel dvou čísel Eukleidovým algoritmem (tlačítko „Zjisti největší společný dělitel“).
- `Factorial.php`: faktoriál zadaného čísla, rekurzivně („Faktoriál čísla n je: …“).
- `Faktorizace.php`: prvočíselný rozklad, výpis ve tvaru „2 * 2 * 3 = 12“.
- `Fibonacci.php`: Fibonacciho posloupnost; radio „Vyhledat do čísla“ (členy do zadané hodnoty) nebo „Vyhledat určitý počet“ (prvních N členů); při neplatném vstupu „Zadejte prosím správné hodnoty!“.
- `Generovani_tabulky.php`: vygeneruje HTML tabulku se zadaným počtem řádků a sloupců (buňky „PHP“), barvou rámečku (select červená/zelená/modrá) a šířkou (radio 300/500/700 px). Nabídne odkaz „Transponovat tabulku na nove strance? ANO“ (míří na neexistující `_Generovani_tabulky.php`). Při prázdném formuláři vypíše „Nemuzes odeslat prazdny formular!!!“.
- `Kladne delitele.php`: vypíše všechny kladné dělitele čísla („Veškeří kladní dělitelé čísla: N jsou: …“); při prázdném vstupu „Musite zadat nejake cislo“.
- `KvadratickaRovnice.php`: kvadratická rovnice ax² + bx + c = 0; vypíše diskriminant a kořeny x₁, x₂, při D = 0 jeden kořen, při D < 0 „Nema reseni“.
- `Mocniny.php`: mocnina „základ na řád“ cyklem, bez `pow()`.
- `Palindrom.php`: zjistí rekurzivně, zda je zadané číslo palindrom („Je Palindrom“ / „Neni Palindrom“).
- `PI.php`: vypíše π na zadaný počet desetinných míst písemným dělením zlomku 355/113; při prázdném vstupu „Musite zadat pocet mist!!“.
- `PrevodBinDes.php`: převod čísla mezi desítkovou a dvojkovou soustavou (select „Desítkové“ / „Dvojkové“).
- `Prumer.php`: vážený průměr známek se session; prakticky totožný s `02_15b_Prumer_VerzeAisik`.
- `Prvociselna_faktorizace.php`: prvočíselný rozklad čísla (výpis „2 * 2 * 3“).
- `Sablona.php`: prázdná šablona, jen kopie formuláře z `PI.php` bez PHP logiky.
- `Signum.php`: znaménko čísla; vypíše „kladné“, „záporné“ nebo „0“.
- `Text_Large_Color.php`: vypíše zadaný text vycentrovaně ve zvolené barvě (select 5 barev), velikosti (radio „+2“/„+4“/„+6“ = 20/22/24 px, jinak 18 px) a volitelně kurzívou (checkbox).

**Požadavky (shrnutí):** typická 15b úloha je jednoduchý formulář, numerický algoritmus v PHP (dělitelé, prvočísla, posloupnosti, převody soustav, rovnice) a výpis výsledku na stejné stránce, případně se základní kontrolou prázdného vstupu.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/15b/Automat_VraceniPenez.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Automat_VraceniPenez.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Cif_soucet.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Cif_soucet.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Co_se_muze_objevit_v_15.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Co_se_muze_objevit_v_15.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Collatz.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Collatz.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/EratosthenovoSito.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/EratosthenovoSito.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Euklides.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Euklides.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Factorial.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Factorial.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Faktorizace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Faktorizace.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Fibonacci.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Fibonacci.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Generovani_tabulky.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Generovani_tabulky.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Kladne delitele.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Kladne%20delitele.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/KvadratickaRovnice.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/KvadratickaRovnice.php>  
  (commit [eccb74e](https://github.com/Ash258/SSPTAJI/commit/eccb74ef2797c9e9f39a8beb8fe1c8dce4965f4f) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Mocniny.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Mocniny.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/PI.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PI.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/Palindrom.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Palindrom.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/PrevodBinDes.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PrevodBinDes.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/Prumer.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Prumer.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/Prvociselna_faktorizace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Prvociselna_faktorizace.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/Sablona.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Sablona.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/Signum.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Signum.php>  
  (commit [35f3c87](https://github.com/Ash258/SSPTAJI/commit/35f3c8759f655c6d63f1c78609e550a47fe77a7c) „Add some PVA 15points“)
- `PRAKTICKÁ/PVA/15b/Text_Large_Color.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Text_Large_Color.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
