# PVA 25b – Rezervace pokojů / Hotel (PVA_25_06_…)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_25_06_Hotel/hotel_index.php` |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_06_hotel/index.bmp` → uloženo jako `hotel_index.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_06_hotel/index.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/hotel.sql` → uloženo jako `db_z_reseni_hotel.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/hotel.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Ve složce je jen jeden screenshot (`hotel_index.png`, Windows XP + Firefox 3): úvodní stránka pro nepřihlášeného uživatele. Celé zadání (rezervace, rušení, „Moje rezervace“) je popsané ve složce 2016 téže úlohy: [`2016/PVA/06_25b_RezervacePokoju_Hotel`](../../../2016/PVA/06_25b_RezervacePokoju_Hotel/INFO.md).

**Název aplikace:** nadpis H1 „Rezervace pokoju“, titulek okna i záložky „Rezervace pokoju v hotelu“

**Skript:** `hotel_index.php` (`http://192.168.221.4/maturita2015/PVA_25_06_Hotel/hotel_index.php`)

**Rozvržení:** nahoře záhlaví s nadpisem, vlevo týdenní tabulka obsazenosti, vpravo formulář `login:`, `heslo:` a tlačítko „Prihlasit“.

**Tabulka obsazenosti:** sloupce `Pokoj | Pondělí | Úterý | Středa | Čtvrtek | Pátek | Sobota | Neděle` (s diakritikou). Buňka pokoje má tři řádky: `pokoj: <číslo>`, popis a `kapacita: <n>`. V buňkách dnů je prostý text „Volno“ nebo „Obsazeno“.

| Pokoj | dny „Obsazeno“ (ostatní „Volno“) |
|---|---|
| pokoj: 101 / Obyčejné dvoulůžko / kapacita: 2 | Čtvrtek |
| pokoj: 102 / Manželské apartmá / kapacita: 2 | – |
| pokoj: 205 / Obyčejné třílůžko / kapacita: 3 | Neděle |
| pokoj: 210 / Luxusní jednolůžko / kapacita: 1 | Pátek |
| pokoj: 110 / Rodinné apartmá / kapacita: 4 | – |
| pokoj: 201 / Luxusní apartmá s terasou / kapacita: 2 | – |

Červené poznámky na screenshotu nejsou.

**Databáze** (podle `db_z_reseni_hotel.sql`, dump z phpMyAdmin 3.3.3 s datem 15. 4. 2015, DB `hotel`, `utf8_czech_ci`):
- `hotel_pokoje` (`hotel_pokoje_id`, `hotel_pokoje_cislo` UNIQUE, `hotel_pokoje_popis`, `hotel_pokoje_kapacita`). Šest pokojů, stejných jako na screenshotu.
- `hotel_rezervace` (`hotel_rezervace_id`, `hotel_rezervace_idUzivatel`, `hotel_rezervace_idPokoj`, `hotel_rezervace_den` INT)
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo`). Hesla jsou uložená jako 32znakový hex hash (nejspíš MD5), uživatelé `uziv1`, `uziv2`, `uziv3`.

Rezervace v dumpu neodpovídají screenshotům a jsou v nich i řádky pro neexistujícího uživatele 4 a pro den 0. Nejspíš jde o DB po testování řešení, ne o čistý podklad (nejisté).

**Požadavky (shrnutí)** (jen podle tohoto screenshotu, zbytek viz 2016):
- týdenní tabulka pokojů a dnů (Po–Ne) vygenerovaná z DB
- nepřihlášenému zobrazit u každého dne „Volno“ nebo „Obsazeno“
- přihlašovací formulář (login/heslo) v pravém panelu
- po přihlášení rezervace a rušení rezervací (na tomto screenshotu není, viz 2016)
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/db_connect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/db_connect.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/hotel.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/hotel.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/index.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/index.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/rezervace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/rezervace.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/rezervovat.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/rezervovat.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/scripts.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/scripts.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/styl.css`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/styl.css>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 09_25B REZERVACE POKOJU/zrusit.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2009_25B%20REZERVACE%20POKOJU/zrusit.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
