# PVA 25b – Rezervace učeben (PVA_25_03_…)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | http://192.168.221.4/maturita2015/PVA_25_03_Ucebna/ucebna_index.php |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_03_ucebna/ucebna.bmp` → uloženo jako `ucebna.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_03_ucebna/ucebna.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Z roku 2015 je jen jeden screenshot (`ucebna.png`, Windows XP + Firefox 3, 1280×1024): úvodní stránka pro nepřihlášeného uživatele. Přihlášený stav, rezervace, rušení a stránka „Moje rezervace“ zde nejsou. Úplné zadání je popsáno ve složce `2016/PVA/03_25b_RezervaceUceben`.

- Aplikace **Rezervace uceben** (titulek okna „Rezervace uceben - Mozilla Firefox“, nadpis „Rezervace uceben“), skript `ucebna_index.php` (adresář `PVA_25_03_Ucebna`).
- Vlevo tabulka `Ucebna | Vybaveni | Kapacita | Rezervace`. „Rezervace“ je sloučená hlavička nad 9 sloupci hodin `08:00`, `09:00`, …, `16:00`. Obsazená hodina má v buňce „Obsazeno“, volná je prázdná:

  | Ucebna | Vybaveni | Kapacita | obsazené hodiny |
  |---|---|---|---|
  | A315 | Dataprojektor, 1xPC | 35 | 09:00, 10:00 |
  | A211 | Dataprojektor, 16xPC | 16 | 11:00 |
  | A214 | Dataprojektor, 16xPC | 16 | 13:00 |
  | B313 | Dataprojektor, 1xPC | 90 | 16:00 |

- Vpravo formulář `login:` / `heslo:` a tlačítko „Prihlasit“. Odkaz na registraci není vidět.
- Červené poznámky: žádné.
- Proti Screenshot_4 z roku 2016 je navíc obsazená učebna A211 v 11:00 (v roce 2016 je A211 celá volná). Jinak je stránka shodná.

### Databáze (odvozeno)

Podkladové SQL ani řešení ve složce nejsou. Ze screenshotu vyplývá:
- `uzivatele`: id, login, heslo (odvozeno).
- `ucebny`: id, označení, vybavení, kapacita (odvozeno).
- `rezervace`: id, id učebny, id uživatele, hodina (8–16) (odvozeno).

### Požadavky (shrnutí)
- Tabulka učeben (označení, vybavení, kapacita) s mřížkou hodin 8:00–16:00 a obsazeností z DB na `ucebna_index.php`.
- Přihlašovací formulář (login, heslo). Nepřihlášenému zobrazit jen „Obsazeno“ nebo prázdnou buňku.
- Rezervace a rušení po přihlášení: z tohoto screenshotu nejsou vidět, viz složka 2016.
<!--/ZADANI-->

## Řešení

_V repozitáři žádné řešení k této úloze není._
