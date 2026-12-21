# 07 Převod soustav postupným dělením (cookies)

## Zadání
Formulář s číslem (v desítkové soustavě) a základem cílové soustavy (2–16).
- Převeďte číslo **postupným dělením** a vypište tabulku postupu: dělení, podíl, zbytek.
- Výsledek jsou zbytky čtené **odspodu**. Pro zbytky 10–15 použijte písmena A–F.
- Poslední zadané hodnoty uložte do **cookies**, aby byly po novém otevření stránky předvyplněné.
- Tlačítko **RESET** cookies smaže.

## Chování
1. První otevření: pole pro číslo je prázdné, základ je předvyplněný na 2.
2. Zadám 13, základ 2:

   | Dělení | Podíl | Zbytek |
   |---|---|---|
   | 13 / 2 | 6 | 1 |
   | 6 / 2 | 3 | 0 |
   | 3 / 2 | 1 | 1 |
   | 1 / 2 | 0 | 1 |

   Výsledek: `13 (10) = 1101 (2)`
3. 255, základ 16 → `FF (16)`. 0 → `0`.
4. Nové otevření stránky: formulář má předvyplněné 255 a 16 (z cookies).
5. RESET: cookies se smažou a formulář je zase prázdný.

## Jak to funguje
- Stejný princip jako cv6 (postupné dělení): `(int)($n / $zaklad)` je podíl, `$n % $zaklad` je zbytek.
- `$cislice[$zbytek]`: řetězec se dá indexovat jako pole, takže zbytek 11 dá znak `B`.
- `$vysledek = $cislice[$zbytek] . $vysledek;` přidává nový zbytek **na začátek**, takže výsledek se
  rovnou čte „odspodu“.

## Pozor
- Reset je přes GET (`?reset=RESET`) a počítání přes POST, stejně jako v cv6. Formulář má `action="index.php"`,
  takže `?reset` v adrese nezůstane.
- Cookies se nastavují **před HTML**. Hodnoty se pak berou z proměnných `$cislo` a `$zaklad`, ne z `$_COOKIE`.
