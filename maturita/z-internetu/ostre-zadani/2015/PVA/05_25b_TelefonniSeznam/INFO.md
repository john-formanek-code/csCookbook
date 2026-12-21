# PVA 25b – Telefonní seznam (PVA_25_05_…)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_25_05_Telefony/telefony_index.php` |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_05_telefony/index.bmp` → uloženo jako `telefony_index.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_05_telefony/index.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/telefony.sql` → uloženo jako `db_z_reseni_telefony.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/telefony.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Ve složce je jen jeden screenshot (`telefony_index.png`, Windows XP + Firefox 3): úvodní stránka pro nepřihlášeného uživatele. Celé zadání (stav po přihlášení, nový záznam, úprava, mazání, vyhledávání) je popsané ve složce 2016 téže úlohy: [`2016/PVA/05_25b_TelefonniSeznam`](../../../2016/PVA/05_25b_TelefonniSeznam/INFO.md).

**Název aplikace:** nadpis H1 „Telefonni seznam“, titulek okna i záložky „Telefoni seznam“ (s překlepem)

**Skript:** `telefony_index.php` (`http://192.168.221.4/maturita2015/PVA_25_05_Telefony/telefony_index.php`)

**Rozvržení:** nahoře záhlaví s nadpisem, vlevo dvě tabulky, vpravo panel s formulářem `login:`, `heslo:`, tlačítkem „Prihlasit“ a odkazem „Vyhledavani“. Vyhledávání je tedy dostupné i bez přihlášení.

**Domacnosti** (`Jmeno | Mesto | Telefon`):

| Jmeno | Mesto | Telefon |
|---|---|---|
| Jmeno 1 | Praha | 111111111 |
| Jmeno 2 | Brno | 222222222 |
| Jmeno 3 | Praha | 333333333 |
| Jmeno 4 | Jihlava | 444444444 |

**Firmy** (`Nazev | ICO | Mesto | Telefon`):

| Nazev | ICO | Mesto | Telefon |
|---|---|---|---|
| Firma 1 | 123 | Praha | 555555555 |
| Firma 2 | 456 | Jihlava | 666666666 |
| Firma 3 | 789 | Brno | 777777777 |
| Firma 4 | 147 | Liberec | 888888888 |

Nepřihlášený vidí tabulky jen pro čtení, bez odkazů na úpravu nebo mazání. Červené poznámky na screenshotu nejsou.

**Databáze** (podle `db_z_reseni_telefony.sql`, dump z phpMyAdmin 3.3.3 s datem 15. 4. 2015, DB `telefony`, `utf8_czech_ci`):
- `telefony_domacnosti` (`telefony_domacnosti_id`, `telefony_domacnosti_jmeno`, `telefony_domacnosti_mesto`, `telefony_domacnosti_telefon` INT UNIQUE)
- `telefony_firmy` (`telefony_firmy_id`, `telefony_firmy_nazev`, `telefony_firmy_ico` INT, `telefony_firmy_mesto`, `telefony_firmy_telefon` INT UNIQUE)
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo`). Hesla jsou uložená jako 32znakový hex hash (nejspíš MD5), uživatelé `uziv1`, `uziv2`, `uziv3`, `aaa`.

Data v dumpu neodpovídají screenshotům: `Jmeno 1` má telefon 456987, chybí `Jmeno 4` a `Firma 1`, navíc je `Pokus1` (Ritka). Nejspíš jde o DB po testování řešení, ne o čistý podklad (nejisté).

**Požadavky (shrnutí)** (jen podle tohoto screenshotu, zbytek viz 2016):
- výpis domácností a firem ze dvou tabulek
- přihlašovací formulář (login/heslo) v pravém panelu
- odkaz „Vyhledavani“ dostupný i bez přihlášení
- po přihlášení přidávání, úprava a mazání záznamů (na tomto screenshotu není, viz 2016)
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/db_connect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/db_connect.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/index.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/index.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/novy.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/novy.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/novy2.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/novy2.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/registrace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/registrace.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/scripts.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/scripts.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/smazat.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/smazat.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/styl.css`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/styl.css>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/telefony.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/telefony.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/upravit.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/upravit.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/vyhledat.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/vyhledat.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
