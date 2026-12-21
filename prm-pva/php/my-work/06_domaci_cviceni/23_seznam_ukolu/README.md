# 23 Seznam úkolů (session)

## Zadání
Jednoduchý seznam úkolů (todo list) uložený v **session**.
- Formulář s textovým polem a tlačítkem **Přidat**. Úkol se přidá na konec seznamu.
- Prázdný úkol (nebo jen mezery) se nepřidá a vypíše se chyba.
- Seznam je očíslovaný. U každého úkolu je odkaz **Hotovo**, který ho smaže.
- Vypište počet úkolů. Když je seznam prázdný: „Nic nemáš, hurá!“
- Tlačítko **Smazat vše**.

## Chování
1. První otevření: počet úkolů 0, „Nic nemáš, hurá!“
2. Přidám „Nakoupit“, „Uklidit pokoj“, „Domácí úkol PHP“: počet 3.
3. Přidám „   “: „Úkol nesmí být prázdný!“, počet zůstane 3.
4. Hotovo u druhého úkolu (`index.php?smazat=1`): zmizí „Uklidit pokoj“, počet 2.
5. `?smazat=99`: nic se nestane (takový úkol neexistuje).
6. Smazat vše: seznam je prázdný.

## Jak to funguje
- Přidání: `$_SESSION["ukoly"][] = $ukol;` (na konec pole).
- Smazání: `foreach($_SESSION["ukoly"] as $i => $ukol)` dá k úkolu i jeho index `$i`. Ten se pošle
  v odkazu `index.php?smazat=$i` a smaže se `unset($_SESSION["ukoly"][$i])`.
- Je to stejný princip jako odebírání z košíku (09), jen klíč je číslo místo názvu.

## Pozor
- Před `unset` kontrola `isset($_SESSION["ukoly"][$i])`, jinak by F5 nebo ručně zadaný index dělal problémy.
- `trim()` smaže mezery na začátku a na konci, takže úkol „   “ je prázdný.
- POST formulář má `action="index.php"`, aby se z adresy ztratilo `?smazat=...`.
