# 21 Registrace ve 3 krocích (session, víc stránek)

Stejný princip jako ping/pong: víc stránek, které sdílí data přes session.

## Zadání
Tři stránky:
- `krok1.php`: jméno a příjmení, tlačítko **Další**.
- `krok2.php`: pozdrav „Ahoj, jméno!“, věk a obor (select IT / Strojírenství / Elektrotechnika),
  tlačítko **Další** a odkaz **Zpět na krok 1**.
- `krok3.php`: shrnutí všech údajů v tabulce a věta „Jsi plnoletý / Nejsi plnoletý“.
  Odkazy **Upravit krok 1** a **Upravit krok 2**, tlačítko **Začít znovu**.

Data ukládejte do **session**. Když se uživatel vrátí na předchozí krok, formulář je předvyplněný.
Na krok 2 nebo 3 se nesmí jít bez vyplnění předchozích kroků (přesměrování).

## Chování
1. Otevřu `krok2.php` nebo `krok3.php` bez vyplnění: přesměruje mě na `krok1.php`.
2. Krok 1: Jan, Novák a Další. Na kroku 2 je „Ahoj, Jan!“
3. Otevřu `krok3.php` ručně (věk ještě chybí): přesměruje mě na `krok2.php`.
4. Krok 2: 17, Elektrotechnika a Další. Shrnutí: Jan, Novák, 17, Elektrotechnika, „Nejsi plnoletý.“
5. Upravit krok 1: formulář má Jan a Novák. Upravit krok 2: 17 a vybraná Elektrotechnika.
6. Začít znovu: `krok1.php?reset=...` smaže session a formulář je prázdný.

## Jak to funguje
- Formulář z kroku 1 se posílá **na krok 2** (`action="krok2.php"`). Krok 2 data uloží do session
  a pak zobrazí svůj formulář. Stejně krok 2 posílá na krok 3.
- Kontrola na začátku stránky: `if(!isset($_SESSION["jmeno"])) { header("Location: krok1.php"); exit; }`.
- Předvyplnění: `isset($_SESSION["jmeno"]) ? $_SESSION["jmeno"] : ""` a u selectu `selected` ternárním operátorem.

## Pozor
- `session_start()` musí být v **každém** souboru. Bez toho je `$_SESSION` na té stránce prázdná.
- `header()` posílá hlavičku, proto je nahoře `ob_start()` a za `header()` vždycky `exit;`.
- `htmlspecialchars` se dělá při ukládání do session, potom se hodnoty můžou rovnou vypisovat.
