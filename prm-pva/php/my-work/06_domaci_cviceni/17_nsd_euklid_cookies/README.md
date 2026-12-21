# 17 NSD a NSN Euklidovým algoritmem (cookies)

Stejná stavba jako cv6 (postupné dělení): algoritmus s dělením a zbytkem, formulář přes POST,
poslední vstup v cookies a RESET přes GET.

## Zadání
Formulář se dvěma čísly **a** a **b** (kladná celá čísla).
- Spočítejte **NSD** Euklidovým algoritmem a vypište tabulku postupu: dělenec, dělitel, podíl, zbytek.
- Spočítejte **NSN** = a / NSD · b.
- Napište, jestli jsou čísla soudělná, nebo nesoudělná (NSD = 1).
- Poslední zadaná čísla uložte do **cookies**, aby byla po novém otevření předvyplněná.
- Tlačítko **RESET** cookies smaže.

## Chování
1. `48` a `18`:

   | Dělenec | Dělitel | Podíl | Zbytek |
   |---|---|---|---|
   | 48 | 18 | 2 | 12 |
   | 18 | 12 | 1 | 6 |
   | 12 | 6 | 2 | 0 |

   NSD(48, 18) = **6**, NSN(48, 18) = **144**, čísla jsou soudělná.
2. `17` a `5`: NSD 1, NSN 85, čísla jsou nesoudělná.
3. `0` a `5`: „Špatný vstup“.
4. Nové otevření stránky: formulář má předvyplněné poslední čísla. Po RESETu je prázdný.

## Jak to funguje
- Dělím, dokud zbytek není 0. V každém kroku je z dělitele nový dělenec a ze zbytku nový dělitel
  (`$x = $y; $y = $zbytek;`).
- NSD je poslední dělitel, u kterého vyšel zbytek 0.
- Pracuje se s kopiemi `$x` a `$y`, protože `$a` a `$b` jsou potřeba na konci pro výpis a NSN.

## Pozor
- Kontrola `$a < 1 || $b < 1` chrání před dělením nulou (`% 0` je v PHP 8 fatal error).
- Cookies se nastavují **před HTML**, stejně jako v cv6.
