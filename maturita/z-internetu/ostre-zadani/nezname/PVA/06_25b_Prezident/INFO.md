# PVA 25b – Prezident / hodnocení prezidentů (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok nelze určit (jen řešení bez screenshotu zadání)) |
| **Předmět** | PVA |
| **Body** | 25b (podle složky `PVA/25b/`) |
| **Typ / ostrost** | Bez screenshotu zadání; řešení + SQL dump DB `prezident` (vygenerováno 31. 3. 2016 – mohla to být cvičná úloha těsně před maturitou 2016). |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/25b/Prezident/prezident.sql` → uloženo jako `db_z_reseni_prezident.sql`. SQL dump (phpMyAdmin 3.3.3, 31. 3. 2016) ležící u řešení, s tabulkou `uziv` jiné struktury a bez uživatelů. Pravděpodobně ho vytvořil žák (nejisté)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Prezident/prezident.sql>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Název aplikace:** „Volby prezidenta“ (nadpis `<h1>` v `reseni/zobraz.php`; titulek stránky je „Zobraz“).

Zadání ani screenshot nejsou k dispozici. Popis vychází ze studentského řešení a z `db_z_reseni_prezident.sql`.
- Skripty: `zobraz.php` (hlavní stránka), `hodnoceni.php` (hlasování), `register.php` (registrace), `db_connect.php`, `scripts_PDO.php`.
- Řešení nemá CSS, `div`y `wrap_body`/`wrap_login` ale obsahuje.

**Hlavní stránka (`zobraz.php`)**
- Nadpis „Volby prezidenta“ a tabulka kandidátů `Jmeno | Hasy (sic) | Hlasuj`.
- Nepřihlášený: v posledním sloupci text „Pro hlasovani prihlasit“.
- Přihlášený: tabulka seřazená podle počtu hlasů sestupně, v posledním sloupci odkaz „Hlasuj“ (`hodnoceni.php?ID=<id kandidáta>`).
- Data: Miloš Zeman 21, Karel Schwarzenberg 17, Jan Fischer 15, Jiří Dienstbier 13, … Jana Bobošíková 3 (9 kandidátů).
- Formulář „login:“, „heslo:“, „Prihlasit“ a odkaz „Registrace“ (`register.php`). Po přihlášení „Prihlasen: <login>“ a tlačítko „Odhlasit“.
- Hlášky: „Vyplnte login a heslo“, „Neplatny login a heslo“, „Odhlaseni se nezdarilo“.

**Hlasování (`hodnoceni.php`)**
- Každý uživatel smí hlasovat jen jednou (sloupec `uziv.hlas`).
- Při opakovaném pokusu se přes session zobrazí „jiz jsi hlasoval, pockej na dalsi volby“.
- Jinak se kandidátovi přičte hlas (`Hlasy + 1`) a aplikace se vrátí na `zobraz.php`.

**Registrace (`register.php`)**
- Nadpis „Registrace“, pole Login a Heslo, tlačítko „Registrovat“.
- Hlášky „Vyplnte login a heslo“ a „Tento login jiz existuje“.
- Uloží MD5 hesla, uživatele automaticky přihlásí a přesměruje na `zobraz.php`.

Poznámka k řešení: `hodnoceni.php` zvyšuje `uziv.hlas` u záznamu s ID **kandidáta**, ne přihlášeného uživatele. Omezení na jeden hlas proto v tomto stavu nefunguje správně.

### Databáze

Z `db_z_reseni_prezident.sql` (DB `prezident`, dump ze čtvrtka 31. 3. 2016):
- `prezident` (`ID`, `Jmeno`, `Hlasy`): 9 kandidátů prezidentské volby 2013 s hlasy 21 až 3
- `uziv` (`ID`, `login`, `heslo`, `hlas`): bez dat (sekce INSERT je prázdná); `hlas` = zda uživatel už hlasoval
- Tabulka `uziv` má jinou strukturu (`ID`/`login`/`heslo`) než u ostatních úloh (`uziv_id`/`uziv_login`/`uziv_heslo`). Spolu s datem dumpu to ukazuje spíš na vlastní či cvičnou DB studenta než na učitelův podklad (nejisté).

### Požadavky (shrnutí)

- Výpis kandidátů s počtem hlasů (pro přihlášeného seřazený sestupně).
- Přihlášení a odhlášení (MD5, session) a registrace s kontrolou duplicitního loginu.
- Přihlášený uživatel může dát jednomu kandidátovi hlas, ale jen jednou; při dalším pokusu dostane hlášku.
- Nepřihlášený vidí výpis s textem „Pro hlasovani prihlasit“.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/Prezident/db_connect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Prezident/db_connect.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Prezident/hodnoceni.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Prezident/hodnoceni.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Prezident/prezident.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Prezident/prezident.sql>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Prezident/register.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Prezident/register.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Prezident/scripts_PDO.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Prezident/scripts_PDO.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)
- `PRAKTICKÁ/PVA/25b/Prezident/zobraz.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Prezident/zobraz.php>  
  (commit [c5f2181](https://github.com/Ash258/SSPTAJI/commit/c5f218144f3bac89814b3fa61ea785fc689ff09d) „Add prezident and pujcovna“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
