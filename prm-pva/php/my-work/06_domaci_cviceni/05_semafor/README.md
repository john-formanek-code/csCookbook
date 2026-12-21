# 05 Semafor (session)

## Zadání
Nakreslete semafor jako tabulku se třemi buňkami (červená, oranžová, zelená).
- Tlačítko **Další** přepne semafor do dalšího stavu:
  `Stůj (červená) → Připrav se (červená + oranžová) → Volno (zelená) → Pozor (oranžová) → Stůj …`
- Zhasnutá světla jsou šedá.
- Pod semaforem je název stavu a počet přepnutí.
- **Reset** vrátí semafor na červenou a vynuluje počet přepnutí.
- Stav ukládejte do **session**.

## Chování
1. První otevření: stav 0, svítí červená, „Stůj“, přepnutí 0.
2. Další: stav 1 (červená + oranžová), přepnutí 1.
3. Další: stav 2 (zelená). Další: stav 3 (oranžová). Další: zase stav 0 (červená), přepnutí 4.
4. Reset: smaže stav i počet ze session, svítí červená a přepnutí jsou 0.

## Jak to funguje
- Stav je jen číslo 0–3 (stavový automat). `$stav++` a po 3 zpátky na 0.
- `switch($stav)` rozsvítí správná světla. Barva buňky se nastaví přes `bgcolor` jako v cv5 (RGB LED).
- Logika je nahoře před HTML (jako v cv5), takže proměnné s barvami jsou hotové dřív, než se kreslí tabulka.

## Varianta
Kdyby zadání chtělo **cookies**, stačí místo `$_SESSION["stav"] = $stav;` použít
`setcookie("stav", $stav, time() + 3600);`, číst `$_COOKIE["stav"]` a v resetu cookie smazat
přes `setcookie("stav", "", time() - 3600);`.
