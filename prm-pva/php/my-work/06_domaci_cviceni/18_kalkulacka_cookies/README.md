# 18 Kalkulačka, která si pamatuje poslední příklad (cookies)

Je to kalkulačka z cv3 (`calculator_basic.php`) + cookies z cv4. Formulář je přes GET jako v cv3.

## Zadání
Kalkulačka se dvěma čísly a operací (+, −, *, /) ze selectu.
- Vypíše výsledek ve tvaru `3 + 4 = 7`.
- Poslední **úspěšný** příklad (obě čísla i operace) se uloží do **cookies**. Po novém otevření
  stránky je formulář předvyplněný včetně operace.
- Počítá se, kolik výpočtů už uživatel udělal (taky v cookie).
- Při dělení nulou se vypíše chyba a nic se neukládá.
- Tlačítko **Reset** smaže cookies.

## Chování
1. První otevření: prázdný formulář, „Počet výpočtů: 0“.
2. `3 + 4`: „Výsledek: 3 + 4 = 7“, počet 1.
3. `10 / 4`: „10 / 4 = 2.5“, počet 2.
4. `1 / 0`: červená chyba, počet zůstane 2.
5. Otevřu stránku bez parametrů: formulář má poslední čísla a operaci (`selected`).
6. Reset: prázdný formulář, počet 0.

## Rozdíl proti 04 (kalkulačka se session)
| 04 session | 18 cookies |
|---|---|
| historie posledních 5 příkladů (pole) | jen poslední příklad (cookie umí jen text) |
| zmizí po zavření prohlížeče | vydrží do vypršení cookie (1 h) |

## Pozor
- Hodnoty z cookies se převádí přes `(float)`, `(int)` a `htmlspecialchars`, protože cookie si uživatel může přepsat.
- `$radek` je prázdný řetězec, dokud se nic nespočítalo. Podle toho se pozná, jestli vypsat výsledek.
- F5 po výpočtu příklad započítá znovu, protože čísla jsou v adrese (GET).
