# 25 Todo list (session)

Rozšířená verze úlohy 23: úkol se dá označit jako hotový a zase vrátit zpátky.

## Zadání
Todo list uložený v **session**.
- Formulář s textovým polem a tlačítkem **Přidat**. Úkol se přidá na konec seznamu jako nehotový.
- Prázdný úkol (nebo jen mezery) se nepřidá a vypíše se chyba.
- U nehotového úkolu jsou odkazy **Hotovo** a **Smazat**.
- Hotový úkol je přeškrtnutý a má odkazy **Vrátit** a **Smazat**.
- Nad seznamem se vypíše „Hotovo: X z Y“. Když je seznam prázdný: „Nic nemáš, hurá!“
- Tlačítko **Smazat hotové** smaže jen hotové úkoly, tlačítko **Smazat vše** smaže celý seznam.

## Chování
1. První otevření: „Hotovo: 0 z 0“, „Nic nemáš, hurá!“
2. Přidám „Nakoupit“, „Uklidit pokoj“, „Domácí úkol PHP“: „Hotovo: 0 z 3“.
3. Přidám „   “: „Úkol nesmí být prázdný!“, počet zůstane 3.
4. Hotovo u „Nakoupit“ (`?hotovo=0`): úkol je přeškrtnutý, „Hotovo: 1 z 3“. F5 na stejné adrese nic nezmění.
5. Hotovo u „Domácí úkol PHP“ (`?hotovo=2`): „Hotovo: 2 z 3“.
6. Vrátit u „Domácí úkol PHP“ (`?vratit=2`): už není přeškrtnutý, „Hotovo: 1 z 3“.
7. Smazat hotové: zmizí „Nakoupit“, zůstanou 2 úkoly, „Hotovo: 0 z 2“.
8. Smazat u „Uklidit pokoj“ (`?smazat=1`): zůstane 1 úkol.
9. `?hotovo=99` nebo `?smazat=99`: nic se nestane (takový úkol neexistuje).
10. Smazat vše: seznam je prázdný.

## Jak to funguje
- Každý úkol je malé pole s textem a stavem:
  `$_SESSION["ukoly"][] = array("text" => $text, "hotovo" => false);`
- K textu se dostanu přes `$ukol["text"]`, ke stavu přes `$ukol["hotovo"]`.
- `foreach($_SESSION["ukoly"] as $i => $ukol)` dá i index `$i`. Ten se pošle v odkazu
  (`?hotovo=$i`, `?vratit=$i`, `?smazat=$i`) a podle něj se úkol změní:
  `$_SESSION["ukoly"][$i]["hotovo"] = true;`
- Smazat hotové: projdu pole a `unset` udělám u každého, který má `"hotovo"` na `true`.
- Počet hotových se spočítá dalším `foreach` s `$pocetHotovych++`.

## Pozor
- Hotovo a Vrátit jsou **dvě samostatné akce** (`true` a `false`), ne jedno přepínání.
  Kdyby to byl přepínač, F5 na adrese `?hotovo=0` by úkol pořád přepínal tam a zpátky.
- Před každou změnou kontrola `isset($_SESSION["ukoly"][$i])`, jinak by ručně zadaný index vytvořil nový rozbitý úkol.
- Obě tlačítka dole jsou v jednom GET formuláři. Odešle se jen to, na které klikneš, takže stačí `isset` na jeho `name`.
- POST formulář má `action="index.php"`, aby se z adresy ztratilo `?hotovo=...` a nespustilo se znovu.
- Po `unset` zůstanou v indexech díry (0, 2, 3...). Nevadí to, protože odkazy používají skutečný index `$i`.
  Seznam `<ol>` si čísla 1, 2, 3 na stránce dopočítá sám.
