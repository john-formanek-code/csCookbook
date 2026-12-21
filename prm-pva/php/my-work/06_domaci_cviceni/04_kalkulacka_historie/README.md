# 04 Kalkulačka s historií (session)

## Zadání
Kalkulačka se dvěma čísly a operací (+, −, *, /) vybíranou ze selectu.
- Zobrazí výsledek ve tvaru `3 + 4 = 7`.
- Každý výpočet se uloží do **historie**. Historie ukazuje posledních **5** výpočtů, nejnovější nahoře.
- Při dělení nulou se vypíše chyba a do historie se nic neuloží.
- Po odeslání zůstanou čísla i operace ve formuláři.
- Tlačítko **Smazat historii**.
- Historii ukládejte do **session**.

## Chování
1. První otevření: prázdná historie („Zatím nic.“).
2. `3 + 4`: výsledek `3 + 4 = 7`, v historii 1 řádek. Formulář má dál 3, +, 4.
3. Po šesti výpočtech se nejstarší řádek smaže (`array_shift`), takže v historii je jich pořád max. 5.
4. `5 / 0`: červená chyba, historie se nezmění.
5. Smazat historii: `unset($_SESSION["historie"])`, historie je zase prázdná.

## Proč session
Historie je pole. Session umí uložit pole přímo, cookie ne (tam by bylo nutné pole převést na text).

## Pozor
- Formulář má `action="index.php"`, ne `action=""`. Po kliknutí na „Smazat historii“ zůstane v adrese
  `?reset=...` a s `action=""` by se při každém dalším výpočtu historie smazala znovu.
- Výsledek se počítá ve `switch` jako v cv3 (`calculator_basic.php`).
- `selected` u selectu pomocí ternárního operátoru: `<?php echo $op == "+" ? "selected" : ""; ?>`.
