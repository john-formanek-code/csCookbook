# 09 Nákupní košík (session)

## Zadání
Nabídka zboží je v asociativním poli `název => cena` (Rohlík 3 Kč, Mléko 25 Kč, Chleba 45 Kč, Máslo 60 Kč).
- Vypište nabídku do tabulky. U každého zboží je odkaz **Přidat do košíku**.
- Košík ukazuje zboží, počet kusů, cenu za položku (cena × kusy) a **celkovou cenu**.
- U položky v košíku je odkaz **Odebrat 1 ks**. Při 0 kusech položka z košíku zmizí.
- Tlačítko **Vysypat košík**.
- Košík ukládejte do **session**.

## Chování
1. První otevření: „Košík je prázdný.“
2. 2× Přidat u Rohlíku a 1× u Mléka: v košíku je Rohlík 2 ks = 6 Kč, Mléko 1 ks = 25 Kč, celkem 31 Kč.
3. Odebrat 1 ks u Mléka: Mléko z košíku zmizí, celkem 6 Kč.
4. Vysypat košík: `unset($_SESSION["kosik"])` a košík je prázdný.
5. Ruční zadání `index.php?pridat=Auto` nic neudělá, protože takové zboží v nabídce není.

## Jak to funguje
- Košík je pole v session: `$_SESSION["kosik"]["Rohlik"] = 2` (název => počet kusů).
- Data se posílají **odkazem** (GET): `index.php?pridat=Rohlik`. Je to stejný princip jako ping/pong přes link.
- `foreach($zbozi as $nazev => $cena)` prochází asociativní pole (klíč i hodnotu).

## Pozor
- Před `++` se musí zkontrolovat `isset($_SESSION["kosik"][$nazev])`. Když položka v košíku ještě není,
  nastaví se na 1.
- F5 po kliknutí na „Přidat“ přidá kus znovu, protože `?pridat=` zůstává v adrese. Pro tohle cvičení to stačí.
