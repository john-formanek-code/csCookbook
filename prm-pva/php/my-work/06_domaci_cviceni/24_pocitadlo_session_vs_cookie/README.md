# 24 Počítadlo: session vs. cookie

Nejjednodušší úloha. Hodí se jako rozcvička, a hlavně na ní **na vlastní oči uvidíš rozdíl** mezi session a cookie.

## Zadání
Počítadlo se třemi tlačítky **Přidat / Ubrat / Vynulovat**.
Hodnotu ukládejte **zároveň** do session i do cookie (platnost 1 den) a vypište obě vedle sebe v tabulce.

## Chování
1. První otevření: session 0, cookie 0.
2. 3× Přidat a 1× Ubrat: session 2, cookie 2.
3. **Zavřu celý prohlížeč a znovu otevřu stránku: session 0, cookie 2.**
   Session skončila se zavřením prohlížeče, cookie má platnost 1 den.
4. Vynulovat: obě 0.

## Jak to funguje
- Tři tlačítka se stejným `name="akce"` a `switch($_GET["akce"])`.
- Načtení s výchozí hodnotou: `isset($_SESSION["pocet"]) ? $_SESSION["pocet"] : 0`.
- Uložení na konci: `$_SESSION["pocet"] = ...;` a `setcookie("pocet", ..., time() + 3600 * 24);`.

## Pozor
- Session si prohlížeč pamatuje přes cookie `PHPSESSID`, která platí jen do zavření prohlížeče.
  Když ji smažeš (F12 → Cookies), session je taky pryč. Je to rychlý způsob, jak session ve škole vyresetovat.
- Některé prohlížeče s funkcí „obnovit předchozí relaci“ si `PHPSESSID` drží i po zavření.
  Pak to vyzkoušej v anonymním okně.
