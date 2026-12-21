# PVA 25b – Přihlašování na zkoušky (PVA_25_04_…)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_25_04_Zkousky/zkousky_index.php` |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_04_zkousky/zkousky.bmp` → uloženo jako `zkousky.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_04_zkousky/zkousky.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Ve složce je jen jeden screenshot (`zkousky.png`, Windows XP + Firefox 3): úvodní stránka pro nepřihlášeného uživatele. Celé zadání (stav po přihlášení, přihlašování a odhlašování, „Moje zkousky“) je popsané ve složce 2016 téže úlohy: [`2016/PVA/04_25b_PrihlasovaniNaZkousky`](../../../2016/PVA/04_25b_PrihlasovaniNaZkousky/INFO.md).

**Název aplikace:** „Prihlasovani na zkousky“ (titulek okna i nadpis H1, bez diakritiky)

**Skript:** `zkousky_index.php` (`http://192.168.221.4/maturita2015/PVA_25_04_Zkousky/zkousky_index.php`)

**Rozvržení:** nahoře záhlaví s nadpisem, vlevo tabulka zkoušek, vpravo panel s formulářem `login:`, `heslo:` a tlačítkem „Prihlasit“. Odkaz na registraci ani jiné odkazy vidět nejsou.

**Nepřihlášený uživatel – tabulka zkoušek** (`Predmet | Zkousejici | Volna mista | (akce)`):

| Predmet | Zkousejici | Volna mista | |
|---|---|---|---|
| Predmet 1 | Zkousejici 1 | 8 | musite se prihlasit |
| Predmet 2 | Zkousejici 1 | 0 | obsazeno |
| Predmet 3 | Zkousejici 2 | 5 | musite se prihlasit |
| Predmet 4 | Zkousejici 3 | 19 | musite se prihlasit |

V posledním sloupci je prostý text (žádné odkazy): u zkoušky s volnými místy „musite se prihlasit“, u zkoušky s 0 volnými místy „obsazeno“.

Červené poznámky na screenshotu nejsou.

**Databáze** (odvozeno, SQL podklad u úlohy není):
- `uziv` (id, login, heslo) (odvozeno; ostatní 25b úlohy téhož učitele mají `uziv_id`, `uziv_login`, `uziv_heslo`, tady nejisté)
- zkoušky (id, předmět, zkoušející, počet volných míst) (odvozeno)
- přihlášky (id uživatele, id zkoušky) (odvozeno)

**Požadavky (shrnutí)** (jen podle tohoto screenshotu, zbytek viz 2016):
- výpis zkoušek z DB s počtem volných míst
- přihlašovací formulář (login/heslo) v pravém panelu
- nepřihlášenému zobrazit „musite se prihlasit“, u plné zkoušky „obsazeno“
- po přihlášení přihlašování na zkoušky a odhlašování z nich (na tomto screenshotu není, viz 2016)
<!--/ZADANI-->

## Řešení

_V repozitáři žádné řešení k této úloze není._
