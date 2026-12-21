# PVA 25b – Eshop (PVA_25_01_Eshop)

| | |
|---|---|
| **Rok maturity** | 2016 (cesta `maturita2016/` v adresním řádku screenshotů (ověřeno např. u `PVA_25_01_Eshop/eshop_index.php`)) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2016/…`); screenshoty pořídil autor repozitáře (maturita 2016), některé s jeho červenými poznámkami. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | http://192.168.221.4/maturita2016/PVA_25_01_Eshop/eshop_index.php |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/PVA 04_25B DB_ESHOP/Screenshot_1.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2004_25B%20DB_ESHOP/Screenshot_1.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 04_25B DB_ESHOP/Screenshot_2.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2004_25B%20DB_ESHOP/Screenshot_2.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 04_25B DB_ESHOP/Screenshot_3.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2004_25B%20DB_ESHOP/Screenshot_3.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 04_25B DB_ESHOP/Screenshot_4.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2004_25B%20DB_ESHOP/Screenshot_4.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/PVA 04_25B ESHOP/eshop.sql` → uloženo jako `db_z_reseni_eshop.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/eshop.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

Identické kopie (stejný git blob) jsou také v:
- <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/Zad%C3%A1n%C3%AD/Screenshot_1.png>
- <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/Zad%C3%A1n%C3%AD/Screenshot_2.png>
- <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/Zad%C3%A1n%C3%AD/Screenshot_3.png>
- <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2004_25B%20ESHOP/Zad%C3%A1n%C3%AD/Screenshot_4.png>

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Aplikace **Eshop** (titulek stránky i nadpis „Eshop“), hlavní skript `eshop_index.php`. Rozvržení: záhlaví s nadpisem, vlevo tabulka zboží, vpravo box s přihlášením.

**Nepřihlášený uživatel (Screenshot_1)**
- Tabulka `Nazev | Kategorie | Cena | (prázdná hlavička)`, v posledním sloupci u každého zboží text „musite se prihlasit“. Celkem 10 položek, např.:

  | Nazev | Kategorie | Cena |
  |---|---|---|
  | Fujitsu 3.5" HDD 3000GB, SATA 6G, 7200ot, hot plug | HDD | 14000 |
  | Intel 710 200GB SSD | HDD SSD | 20000 |
  | Crucial 96GB KIT DDR3L LRDIMM 1333MHz | RAM | 78500 |
  | EVGA GeForce GTX TITAN SC | GK | 26500 |
  | AMD Dual-Core Opteron 880 | CPU | 7500 |

- Vpravo formulář `login:` / `heslo:` a tlačítko „Prihlasit“. Registrace na screenshotech není.

**Přihlášený uživatel (Screenshot_2, Screenshot_3)**
- Vpravo „Prihlasen: uziv1“, tlačítko „Odhlasit“ a odkaz „Muj nakupni kosik“.
- V posledním sloupci je u každého zboží textové pole pro počet kusů (předvyplněno 1) a tlačítko „pridat do kosiku“.
- Screenshot_3: zadáno 10 ks u „Fujitsu 3.5" HDD 3000GB…“ a 15 ks u „HP 3.5" HDD 2000GB SATA 7200 ot.“.
- Červená poznámka: „PRIHLASENY uziv1, uziv1“ (login `uziv1`, heslo `uziv1`; v dumpu je heslo uloženo jako MD5 řetězce „uziv1“).

**Nákupní košík (Screenshot_4)** (název skriptu není vidět)
- Text „Prihlasen uzivatel: uziv1“ a „Vas kosik:“.
- Tabulka `Nazev | Kategorie | Pocet | Cena | (akce)`, Cena = jednotková cena × počet, u každé položky odkaz „Odebrat z kosiku“, poslední řádek „Celkem“ se součtem:

  | Nazev | Kategorie | Pocet | Cena | |
  |---|---|---|---|---|
  | Fujitsu 3.5" HDD 3000GB, SATA 6G, 7200ot, hot plug | HDD | 10 | 140000 | Odebrat z kosiku |
  | HP 3.5" HDD 2000GB SATA 7200 ot. | HDD | 15 | 198000 | Odebrat z kosiku |
  | Celkem | | | 338000 | |

- Pod tabulkou odkaz „Zpet na vyber zbozi“. Červená poznámka: „KOSIK“.

**Rozdíl proti 2015:** úvodní stránka pro nepřihlášeného je obsahově shodná s jediným screenshotem z roku 2015 (stejných 10 položek a cen, stejné rozvržení). Liší se jen cesta `maturita2015/` → `maturita2016/` a prohlížeč.

### Databáze

Podle `db_z_reseni_eshop.sql` (phpMyAdmin 3.3.3, vygenerováno 15. 4. 2015, databáze `eshop`). Soubor je bajtově shodný s `reseni/eshop.sql` a jeho data neodpovídají screenshotům, takže jde spíš o databázi řešitele než o učitelův podklad (nejisté).
- `uziv`: `uziv_id` (PK, AI), `uziv_login` varchar(50) UNIQUE, `uziv_heslo` varchar(50) (MD5). Řádky `uziv1`, `uziv2`, `uziv3`, `aaa` (heslo = MD5 loginu).
- `zbozi`: `ID_zbozi` (PK, AI), `nazev_zbozi` varchar(20), `popis_zbozi` varchar(80), `kategorie_zbozi` varchar(20), `cena_zbozi` varchar(20). Data jen „LCD monitor“ a „Porcelánová sada“; na názvy ze screenshotu by varchar(20) nestačil.
- `zbozi_uziv` (obsah košíku): `id_zbozi_uziv` (PK, AI), `id_uzivatele`, `id_zbozi`, `pocet`.

### Požadavky (shrnutí)
- Výpis zboží z DB (název, kategorie, cena) na `eshop_index.php`.
- Přihlášení loginem a heslem (MD5), zobrazení „Prihlasen: …“, odhlášení.
- Nepřihlášenému zobrazit místo nákupu „musite se prihlasit“.
- Přihlášenému zobrazit pole pro počet kusů a tlačítko „pridat do kosiku“ (uložení do vazební tabulky uživatel–zboží–počet).
- Stránka košíku: položky přihlášeného uživatele s počtem, cenou × počet a celkovým součtem, odkaz „Odebrat z kosiku“ a návrat na výběr zboží.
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
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/prakticka_zadani_2016/` (obsah ověřen jako shodný s gitovými bloby).
