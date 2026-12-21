# 10 Tabulka násobilky s nastavením (cookies)

## Zadání
Formulář: počet řádků, počet sloupců, dělitel a barva (select).
- Vykreslete tabulku násobilky (buňka = řádek × sloupec).
- Buňky, jejichž hodnota je **dělitelná** zadaným dělitelem, obarvěte vybranou barvou.
- Nastavení si pamatujte v **cookies**. Při dalším otevření se tabulka vykreslí podle posledního nastavení
  a formulář je předvyplněný.
- Tlačítko **Reset** vrátí výchozí nastavení (10 × 10, dělitel 5, žlutá).

## Chování
1. První otevření: tabulka 10 × 10, násobky 5 (5, 10, 15 …) jsou žluté.
2. Nastavím 5 řádků, 8 sloupců, dělitel 3, zelená a dám Vykreslit: tabulka 5 × 8 s násobky 3 zeleně.
   Nastavení se uloží do cookies.
3. Zavřu a znovu otevřu stránku: zase 5 × 8, dělitel 3, zelená.
4. Reset: smaže cookies a vrátí výchozí 10 × 10, dělitel 5, žlutá.

## Jak to funguje
- Dva vnořené `for` cykly jako u tabulky prvočísel: vnější cyklus dělá řádky (`<tr>`), vnitřní buňky (`<td>`).
- `$hodnota % $delitel == 0` znamená, že hodnota je dělitelná.
- Výchozí hodnoty se nastaví ternárním operátorem: `isset($_COOKIE["radky"]) ? (int)$_COOKIE["radky"] : 10`.
  `(int)` je tam proto, že cookie je text a uživatel ji může přepsat.

## Pozor
- Pořadí v kódu: **reset → načíst z cookies → přepsat z formuláře**. Hodnota z formuláře tak má přednost
  před tou uloženou.
- Kontrola `$delitel < 1` chrání před dělením nulou (`% 0` je v PHP 8 fatal error).
