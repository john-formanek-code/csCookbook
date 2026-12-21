# 16 RGB LED přes session + počty barev

Je to cv5 (`cv5_rgb_led`), jen se místo cookie používá **session** a navíc se počítá, kolikrát byla
která barva vybraná.

## Zadání
Tabulka s jednou buňkou (LED) a formulář s radio tlačítky **Off / Red / Green / Blue**.
- Po odeslání se buňka obarví vybranou barvou.
- Vybraná barva se pamatuje v **session**. Po novém otevření stránky svítí LED pořád stejně
  a správné radio tlačítko je zaškrtnuté.
- Pod LED je, kolikrát byla každá barva vybraná.
- Tlačítko **Reset** LED zhasne (bílá) a vynuluje počty.

## Chování
1. První otevření: LED bílá (Off), zaškrtnuté Off, všechny počty 0.
2. Red + submit 2×, pak Blue + submit: LED modrá, `red: 2x`, `blue: 1x`.
3. Otevřu stránku bez parametrů: LED je pořád modrá (vzala se ze session).
4. Ruční adresa `?color=pink`: nic se nestane, protože takovou barvu neznáme.
5. Reset: LED bílá, počty 0.

## Jak to funguje
- Počty jsou asociativní pole v session: `$_SESSION["pocty"]["red"]++`.
- `isset($_SESSION["pocty"][$color])` zároveň kontroluje, že je barva povolená.
- `foreach($_SESSION["pocty"] as $barva => $pocet)` vypíše všechny počty.

## Pozor
- **Chyba z cv5 je tady opravená.** V cv5 se barva vypisuje z `$_COOKIE`, a cookie nastavená teď je tam až
  při dalším načtení, takže barva zaostává o jedno kliknutí. Session se mění hned.
- Reset je ve **vlastním** formuláři. Kdyby byl ve stejném formuláři jako radio tlačítka, poslal by se
  i `color` a po resetu by se barva hned zase započítala.
- F5 po odeslání barvu započítá znovu (v adrese je pořád `?color=red`).
