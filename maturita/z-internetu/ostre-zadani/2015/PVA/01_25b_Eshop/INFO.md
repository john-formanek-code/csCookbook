# PVA 25b – Eshop (PVA_25_01_Eshop)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | http://192.168.221.4/maturita2015/PVA_25_01_Eshop/eshop_index.php |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_01_eshop/eshop.bmp` → uloženo jako `eshop.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_01_eshop/eshop.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/eshop.sql` → uloženo jako `db_z_reseni_eshop.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/eshop.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Z roku 2015 je jen jeden screenshot (`eshop.png`, Windows XP + Firefox 3, 1280×1024): úvodní stránka pro nepřihlášeného uživatele. Přihlášený stav a nákupní košík zde nejsou. Úplné zadání je popsáno ve složce `2016/PVA/01_25b_Eshop`.

- Aplikace **Eshop** (titulek okna „Eshop - Mozilla Firefox“, nadpis „Eshop“), skript `eshop_index.php`.
- Rozvržení: záhlaví s nadpisem, vlevo tabulka zboží, vpravo box s přihlášením.
- Tabulka `Nazev | Kategorie | Cena | (prázdná hlavička)`, v posledním sloupci u každého zboží text „musite se prihlasit“. Celkem 10 položek, např.:

  | Nazev | Kategorie | Cena |
  |---|---|---|
  | Fujitsu 3.5" HDD 3000GB, SATA 6G, 7200ot, hot plug | HDD | 14000 |
  | HP 3.5" HDD 2000GB SATA 7200 ot. | HDD | 13200 |
  | OCZ RevoDrive 3 X2 480GB | HDD SSD | 18000 |
  | Corsair 64GB KIT DDR3 2400MHz CL10 | RAM | 25500 |
  | ASUS ARES2-6GD5 | GK | 34500 |
  | Intel Six-Core XEON X5680 | CPU | 42500 |

- Vpravo formulář `login:` / `heslo:` a tlačítko „Prihlasit“. Odkaz na registraci není vidět.
- Červené poznámky: žádné.
- Obsahově je stránka shodná se Screenshot_1 z roku 2016.

### Databáze

Ve složce je i `db_z_reseni_eshop.sql`, bajtově shodný se souborem v `2016/PVA/01_25b_Eshop` a s `reseni/eshop.sql` (phpMyAdmin 3.3.3, 15. 4. 2015, databáze `eshop`). Jeho data neodpovídají screenshotu, takže jde spíš o databázi řešitele (nejisté).
- `uziv`: `uziv_id` (PK, AI), `uziv_login` varchar(50) UNIQUE, `uziv_heslo` varchar(50) (MD5). Řádky `uziv1`, `uziv2`, `uziv3`, `aaa`.
- `zbozi`: `ID_zbozi` (PK, AI), `nazev_zbozi` varchar(20), `popis_zbozi` varchar(80), `kategorie_zbozi` varchar(20), `cena_zbozi` varchar(20).
- `zbozi_uziv` (košík): `id_zbozi_uziv` (PK, AI), `id_uzivatele`, `id_zbozi`, `pocet`.

### Požadavky (shrnutí)
- Výpis zboží z DB (název, kategorie, cena) na `eshop_index.php`.
- Přihlašovací formulář (login, heslo). Nepřihlášenému zobrazit u zboží „musite se prihlasit“.
- Nákup do košíku a stránka košíku: z tohoto screenshotu nejsou vidět, viz složka 2016.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/Kosik.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/Kosik.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/db_connect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/db_connect.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/eshop.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/eshop.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/index.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/index.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/scripts.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/scripts.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/styl.css`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/styl.css>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/zrusit.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/zrusit.php>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
