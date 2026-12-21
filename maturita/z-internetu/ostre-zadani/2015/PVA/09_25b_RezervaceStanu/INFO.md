# PVA 25b – Rezervace stanů (PVA_25_09_Stany)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_25_09_Stany/stany_index.php` |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_09_stany/index.bmp` → uloženo jako `stany_index.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_09_stany/index.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** „Rezervace stanu“ (nadpis stránky i titulek okna).

K dispozici je jediný screenshot: hlavní stránka `stany_index.php` v nepřihlášeném stavu. V prohlížeči je otevřená ještě druhá, prázdná záložka „(Bez názvu)“. Přihlášený stav, přidání stanu a rušení rezervace jsou ve složce `2016/PVA/09_25b_RezervaceStanu`. Červené poznámky: žádné.

**Hlavní stránka `stany_index.php`, nepřihlášený uživatel**
- Záhlaví „Rezervace stanu“, vpravo přihlašovací box „login:“, „heslo:“ a tlačítko „Prihlasit“. Odkaz na registraci není vidět.
- Pro každý výlet nadpis s názvem výletu a řádek „Vlastnik stanu: <login>“. Pod ním je jednořádková tabulka s buňkou pro každé místo ve stanu: login uživatele, který místo rezervoval, nebo „volno“.
- Data na screenshotu:
  - Vylet 1, Vlastnik stanu: uziv1, místa: uziv2 | volno
  - Vylet 2, Vlastnik stanu: uziv1, místa: uziv2 | volno | volno
  - Vylet 3, Vlastnik stanu: uziv2, místa: uziv1
- Vlastník stanu sám místo nezabírá. Počet buněk = počet volných míst k rezervaci (odvozeno, souhlasí s `stany.sql` z 2016).

### Databáze

V této složce dump není. Odpovídající `stany.sql` (data přesně sedí s tímto screenshotem) je ve složce `2016/PVA/09_25b_RezervaceStanu`:
- `stany_stany` (`stany_stany_id`, `stany_stany_nazevVyletu`, `stany_stany_pocetMist`, `stany_stany_vlastnikId`)
- `stany_rezervace` (`stany_rezervace_id`, `stany_rezervace_stanId`, `stany_rezervace_uzivatelId`)
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo` jako MD5): uziv1–uziv3, heslo je MD5 loginu

### Požadavky (shrnutí)

- Výpis všech výletů/stanů s vlastníkem a tabulkou míst (login rezervujícího nebo „volno“).
- Přihlašovací formulář, přihlášení a odhlášení.
- Další funkce pro přihlášeného (nový stan, zrušení rezervace, nejspíš i rezervace volného místa) jsou vidět až na screenshotech z roku 2016.
<!--/ZADANI-->

## Řešení

_V repozitáři žádné řešení k této úloze není._
