# 20 Bankomat (session)

## Zadání
Účet má na začátku **1000 Kč**. Formulář: částka a dvě tlačítka **Vložit / Vybrat**.
- Vložit: zůstatek se zvětší.
- Vybrat: zůstatek se zmenší. Bankomat vydává jen **po 100 Kč** a nedovolí vybrat víc, než je na účtu.
- Částka musí být větší než 0.
- Při chybě se vypíše červená hláška a zůstatek se nezmění.
- Zobrazte zůstatek a **posledních 5 pohybů** (nejnovější nahoře), třeba `+500 Kč`, `-200 Kč`.
- Zůstatek i pohyby ukládejte do **session**. Tlačítko **Reset** vrátí účet na 1000 Kč.

## Chování
1. První otevření: zůstatek 1000 Kč, „Zatím žádné pohyby.“
2. Vložit 500: 1500 Kč, pohyb `+500 Kč`.
3. Vybrat 250: „Bankomat vydává jen po 100 Kč!“
4. Vybrat 2000: „Nedostatek peněz na účtu!“
5. Vložit −5: „Částka musí být větší než 0!“
6. Po víc než 5 pohybech se nejstarší maže (`array_shift`).
7. Reset: 1000 Kč, žádné pohyby.

## Jak to funguje
- Dvě tlačítka se stejným `name="akce"`. V `$_POST["akce"]` je text tlačítka, na které se kliklo.
- `$castka % 100 != 0` znamená, že částka není násobek 100.
- Kontroly jsou za sebou v `if / else if`. První, která neprojde, nastaví `$chyba`.

## Pozor
- Zůstatek **musí** být v session. V cookie by si ho uživatel přepsal na milion.
