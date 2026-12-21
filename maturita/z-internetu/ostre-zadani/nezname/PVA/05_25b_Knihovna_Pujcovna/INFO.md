# PVA 25b – Knihovna / půjčovna knih (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok nelze určit (jen řešení bez screenshotu zadání)) |
| **Předmět** | PVA |
| **Body** | 25b (podle složky `PVA/25b/`) |
| **Typ / ostrost** | Bez screenshotu zadání; řešení + SQL dump DB `pujcovna` (phpMyAdmin 3.3.3, vygenerováno 25. 2. 2013 – starší úloha z učitelovy sady?). |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/25b/Knihovna/pujcovna.sql` → uloženo jako `db_z_reseni_pujcovna.sql`. SQL dump (phpMyAdmin 3.3.3) ležící u řešení. Screenshot zadání neexistuje, takže původ (učitel/žák) nelze ověřit
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/pujcovna.sql>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Název aplikace:** „Pujcovna“ (titulek i nadpis `<h1>` v `reseni/index.php`), půjčovna knih.

Zadání ani screenshot nejsou k dispozici. Popis vychází jen ze studentského řešení a z dumpu `db_z_reseni_pujcovna.sql`.
- Skripty: `index.php`, `pujcit.php`, `vratit.php`, `registrace.php` (plus `db_connect.php`, `scripts.php`, `styl.css`).
- Rozvržení (`wrap_head` / `wrap_body` / `wrap_login`) a `scripts.php` jsou prakticky shodné s řešením úlohy Kino. Nejspíš jde o úlohu ze stejné učitelovy sady (nejisté).

**Hlavní stránka (`index.php`)**
- Tabulka všech knih `Nazev | Autor | Zanr | Pocet kusu | (akce)`, např.:
  - The art of computer programming vol. 1 | D. E. Knuth | Programming | 3
  - The C programming language | B. W. Kernighan & D. M. Ritchie | Programming | 0
  - Ucebnice jazyka JAVA | P. Herout | Programming | 5
- Nepřihlášený: v posledním sloupci text „musite se prihlasit“.
- Přihlášený, podle stavu knihy:
  - má ji půjčenou: odkaz „vratit“ (`vratit.php?id_kniha=…`)
  - počet kusů > 0: odkaz „pujcit“ (`pujcit.php?id_kniha=…`)
  - jinak text „nelze pujcit“
- Vpravo formulář „Login:“, „Heslo:“ s tlačítky „Prihlasit“ a „Registrovat“ (to přesměruje na `registrace.php`). Po přihlášení „Prihlasen: <login>“ a tlačítko „Odhlasit“.
- Hlášky: „Vyplnte login a heslo“, „Neplatny login a heslo“, „Odhlaseni se nezdarilo“.

**Půjčení a vrácení**
- `pujcit.php` vloží záznam do `puj_vypujcky` a sníží `puj_knihy_pocet` o 1.
- `vratit.php` záznam smaže a počet zvýší o 1.
- Oba skripty přesměrují zpět na `index.php`.

**Registrace (`registrace.php`)**
- Nadpis „Registrace“, pole Login a Heslo, tlačítko „Registrovat“.
- Hlášky „Vyplnte login a heslo“ a „Tento login jiz existuje“.
- Po úspěchu uloží MD5 hesla, uživatele rovnou přihlásí a přesměruje na `index.php`.

Poznámka k řešení: `index.php` volá `$query->fetch(PDO::FET)`, tedy neexistující konstantu (mělo by být např. `PDO::FETCH_BOTH`). Výpis knih by v tomto stavu skončil chybou.

### Databáze

Z `db_z_reseni_pujcovna.sql` (DB `pujcovna`, utf8_czech_ci, dump z 25. 2. 2013):
- `puj_knihy` (`puj_knihy_id`, `puj_knihy_nazev`, `puj_knihy_autor`, `puj_knihy_zanr`, `puj_knihy_pocet`): 14 knih, všechny žánru „Programming“. `pocet` = dostupné kusy.
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo` jako MD5): uziv1–uziv3, heslo je MD5 loginu. Komentář v dumpu tabulku nadepisuje jako `puj_uzivatele`.
- `puj_vypujcky` (`puj_vyp_id`, `puj_vyp_idUzivatel`, `puj_vyp_idKniha`): 14 výpůjček (7× uziv1, 7× uziv2)

### Požadavky (shrnutí)

- Výpis všech knih s autorem, žánrem a počtem dostupných kusů.
- Přihlášení a odhlášení (MD5, session) a registrace nového uživatele s kontrolou duplicitního loginu.
- Přihlášený si může knihu půjčit (jen pokud je kus k dispozici) a vrátit svou výpůjčku; počet kusů se při tom mění.
- Nepřihlášený vidí jen výpis a „musite se prihlasit“.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/Knihovna/db_connect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/db_connect.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Knihovna/index.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/index.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Knihovna/pujcit.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/pujcit.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Knihovna/pujcovna.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/pujcovna.sql>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Knihovna/registrace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/registrace.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Knihovna/scripts.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/scripts.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Knihovna/styl.css`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/styl.css>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Knihovna/vratit.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Knihovna/vratit.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
