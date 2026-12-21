# PVA 25b – Rezervace učeben (PVA_25_03_…)

| | |
|---|---|
| **Rok maturity** | 2016 (cesta `maturita2016/` v adresním řádku screenshotů (ověřeno např. u `PVA_25_01_Eshop/eshop_index.php`)) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2016/…`); screenshoty pořídil autor repozitáře (maturita 2016), některé s jeho červenými poznámkami. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | není vidět (oříznutý screenshot) |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/PVA 06_25B DB_REZERVACE UCEBEN/Screenshot_1.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2006_25B%20DB_REZERVACE%20UCEBEN/Screenshot_1.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 06_25B DB_REZERVACE UCEBEN/Screenshot_2.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2006_25B%20DB_REZERVACE%20UCEBEN/Screenshot_2.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 06_25B DB_REZERVACE UCEBEN/Screenshot_3.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2006_25B%20DB_REZERVACE%20UCEBEN/Screenshot_3.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 06_25B DB_REZERVACE UCEBEN/Screenshot_4.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2006_25B%20DB_REZERVACE%20UCEBEN/Screenshot_4.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Aplikace **Rezervace uceben** (nadpis „Rezervace uceben“). Adresní řádek je na všech screenshotech oříznutý. V roce 2015 byl skript `ucebna_index.php` (`…/maturita2015/PVA_25_03_Ucebna/ucebna_index.php`), v roce 2016 zřejmě analogicky (nejisté). Názvy skriptů pro rezervaci, zrušení a „Moje rezervace“ nejsou vidět.

**Nepřihlášený uživatel (Screenshot_4)**
- Vlevo tabulka `Ucebna | Vybaveni | Kapacita | Rezervace`. „Rezervace“ je sloučená hlavička nad 9 sloupci hodin `08:00`, `09:00`, …, `16:00`.

  | Ucebna | Vybaveni | Kapacita | obsazené hodiny |
  |---|---|---|---|
  | A315 | Dataprojektor, 1xPC | 35 | 09:00, 10:00 |
  | A211 | Dataprojektor, 16xPC | 16 | – |
  | A214 | Dataprojektor, 16xPC | 16 | 13:00 |
  | B313 | Dataprojektor, 1xPC | 90 | 16:00 |

- Obsazená hodina má v buňce text „Obsazeno“, volná zůstává prázdná.
- Vpravo formulář `login:` / `heslo:` a tlačítko „Prihlasit“. Registrace na screenshotech není.

**Přihlášený uživatel (Screenshot_1)**
- Vpravo „Prihlasen: uziv1“, tlačítko „Odhlasit“ a odkaz „Moje rezervace uceben“.
- V mřížce hodin: volná hodina má odkaz „Rezervovat“, vlastní rezervace odkaz „Zrusit“ (A315 09:00 a 10:00), cizí rezervace text „Obsazeno“ (A214 13:00, B313 16:00).

**Po dalších rezervacích (Screenshot_2, výřez)**
- První řádek (podle Screenshot_3 učebna A315): „Zrusit“ v 08:00, 09:00, 10:00 a 12:00, ostatní hodiny „Rezervovat“.

**Moje rezervace (Screenshot_3)**
- Nadpis „Moje rezervace“, text „Uzivatel: uziv1 a jeho rezervace“.
- Tabulka `Ucebna | Vybaveni | Kapacita | Hodina | (akce)`, hodina jako celé číslo, u každé rezervace odkaz „Zrusit“:

  | Ucebna | Vybaveni | Kapacita | Hodina | |
  |---|---|---|---|---|
  | A315 | Dataprojektor, 1xPC | 35 | 10 | Zrusit |
  | A315 | Dataprojektor, 1xPC | 35 | 9 | Zrusit |
  | A315 | Dataprojektor, 1xPC | 35 | 8 | Zrusit |
  | A315 | Dataprojektor, 1xPC | 35 | 12 | Zrusit |

- Pod tabulkou odkaz „Zpet na hlavni stranku“. Červené poznámky na screenshotech nejsou. Heslo uživatele `uziv1` není uvedeno (u eshopu bylo heslo = login, nejisté).

**Rozdíl proti 2015:** stránka pro nepřihlášeného (Screenshot_4) má stejné rozvržení a stejné učebny jako `ucebna.png` z roku 2015. V roce 2015 byla navíc obsazená A211 v 11:00, v roce 2016 je A211 celá volná. Jde jen o jiná data, funkčně se to neliší.

### Databáze (odvozeno)

Podkladové SQL ani řešení ve složce nejsou. Ze screenshotů vyplývá:
- `uzivatele`: id, login, heslo (odvozeno).
- `ucebny`: id, označení (A315…), vybavení, kapacita (odvozeno).
- `rezervace`: id, id učebny, id uživatele, hodina (8–16) (odvozeno).

### Požadavky (shrnutí)
- Tabulka učeben (označení, vybavení, kapacita) s mřížkou hodin 8:00–16:00 a obsazeností načtenou z DB.
- Přihlášení loginem a heslem, zobrazení „Prihlasen: …“, odhlášení.
- Nepřihlášenému zobrazit jen „Obsazeno“ nebo prázdnou buňku.
- Přihlášenému zobrazit „Rezervovat“ u volných hodin, „Zrusit“ u vlastních rezervací a „Obsazeno“ u cizích.
- Stránka „Moje rezervace“ se seznamem rezervací přihlášeného uživatele, rušením a návratem na hlavní stránku.
<!--/ZADANI-->

## Řešení

_V repozitáři žádné řešení k této úloze není._
