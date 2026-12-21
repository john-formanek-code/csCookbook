# 14 Postupné dělení s historií (session)

Je to cv6 (`cv6_postupne_deleni`), jen se místo cookies používá session a přibyla historie.
Typická úprava do testu: „udělejte cvX, ale pomocí session místo cookies“.

## Zadání
Formulář: číslo **M**, číslo **N** a **počet desetinných míst**.
- Vypočítejte M / N **postupným dělením** na zadaný počet desetinných míst (bez `/` na desetinná čísla,
  jen celočíselné dělení a zbytek). Po každých 10 číslicích dejte mezeru.
- Každý výpočet se uloží do **historie** v **session**. Historie ukazuje posledních **5** výpočtů,
  nejnovější nahoře.
- Po odeslání zůstanou čísla ve formuláři.
- Při N = 0 nebo záporném čísle se vypíše chyba a do historie se nic neuloží.
- Tlačítko **RESET** smaže historii.

## Chování
1. První otevření: formulář je prázdný, historie „Zatím nic.“
2. `22 / 7`, 5 míst: `22 / 7 = 3,14285`, v historii 1 řádek.
3. `1 / 7`, 12 míst: `1 / 7 = 0,1428571428 57` (mezera po 10 číslicích).
4. `10 / 4`, 0 míst: `10 / 4 = 2` (bez čárky).
5. `5 / 0`: červená chyba, historie se nezmění.
6. Po šesti výpočtech se nejstarší řádek smaže (`array_shift`), takže v historii je jich pořád max. 5.
7. RESET: `unset($_SESSION["historie"])` a historie je prázdná.

## Jak to funguje (stejně jako cv6)
- Celá část: `(int)($M / $N)`, zbytek: `$M % $N`.
- Desetinné místo: zbytek × 10, znovu vydělit N. Podíl je další číslice, zbytek jde do dalšího kola.
  Je to přesně to, co děláš při dělení na papíře.
- V cv6 se číslice hned vypisovaly přes `echo`. Tady se skládají do řetězce `$vysledek`, protože ho
  potřebujeme uložit do historie.
- Proti cv6 se nepřepisuje `$M`, ale průběžná hodnota je v `$cislo`. Původní `$M` je potřeba
  na řádek historie `M / N = ...`.

## Porovnej s cv6 (cookies)
| cv6 (cookies) | 14 (session) |
|---|---|
| `setcookie("M", $M);` pro každé číslo zvlášť | jeden řádek do pole `$_SESSION["historie"][] = ...` |
| pamatuje si jen poslední vstup | pamatuje si posledních 5 výpočtů (pole) |
| reset: `unset($_COOKIE["M"]);` (cookie v prohlížeči zůstane) | reset: `unset($_SESSION["historie"]);` |

## Pozor
- Logika je nahoře před HTML, aby formulář mohl být předvyplněný hodnotami `$M`, `$N`, `$COUNT`.
- POST formulář má `action="index.php"`, ne `action=""`. Jinak by po RESETu zůstalo v adrese `?reset`
  a historie by se mazala při každém výpočtu.
- Kontrola `$N <= 0` chrání před dělením nulou.
