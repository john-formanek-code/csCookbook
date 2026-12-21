# 06 RGB LED s mícháním barev (cookies)

## Zadání
Rozšíření cv5. LED má tři složky **R, G, B**, každou zapneš checkboxem.
- Po odeslání se buňka tabulky obarví **smíchanou** barvou:
  R+G = žlutá, R+B = fialová, G+B = tyrkysová, R+G+B = bílá, nic = vypnuto (černá).
- Pod LED je název barvy a její hex kód.
- Nastavení si stránka pamatuje v **cookies** 30 dní. Po novém otevření stránky (i po zavření prohlížeče)
  svítí LED stejně a checkboxy jsou zaškrtnuté podle uloženého stavu.
- Tlačítko **Vypnout** LED zhasne a cookies smaže.

## Chování
1. První otevření: žádné cookies, LED je vypnutá (`#000000`) a nic není zaškrtnuté.
2. Zaškrtnu Red + Green a dám Nastavit: LED je žlutá (`#ffff00`), v cookies je `r=1, g=1, b=0`.
3. Zavřu a znovu otevřu stránku: LED je pořád žlutá a Red i Green jsou zaškrtnuté.
4. Vypnout: cookies se smažou a LED je černá.

## Tři situace, které kód rozlišuje
| situace | odkud se berou r, g, b |
|---|---|
| klik na **Vypnout** (`reset`) | 0, cookies se smažou |
| klik na **Nastavit** (`submit`) | z checkboxů (`isset`), uloží se do cookies |
| jen otevření stránky | z cookies (když nejsou, tak 0) |

## Pozor
- **Nezaškrtnutý checkbox se vůbec neodešle**, proto `isset($_GET["r"]) ? 1 : 0`.
- Barva se vypisuje z proměnné `$barva`, ne z `$_COOKIE`. Cookie nastavená teď je v `$_COOKIE` až při dalším
  načtení. Původní cv5 to má špatně, takže tam barva vždycky o jedno kliknutí zaostává.
- Hex barva je složená ternárním operátorem: `($r == 1 ? "ff" : "00")`.
