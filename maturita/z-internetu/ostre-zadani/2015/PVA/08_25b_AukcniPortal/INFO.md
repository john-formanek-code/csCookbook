# PVA 25b – Aukční portál (PVA_25_08_…)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_25_08_Aukce/aukce_index.php` |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_08_aukce/index.bmp` → uloženo jako `aukce_index.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_08_aukce/index.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/Aukce/aukce.sql` → uloženo jako `db_z_reseni_aukce.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/aukce.sql>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** „Aukční portál“ (nadpis stránky i titulek okna).

K dispozici je jediný screenshot: hlavní stránka `aukce_index.php` v nepřihlášeném stavu. Přihlášený stav, přihazování a stránka „Moje aukce“ jsou ve složce `2016/PVA/08_25b_AukcniPortal`. Červené poznámky: žádné.

**Hlavní stránka `aukce_index.php`, nepřihlášený uživatel**
- Záhlaví „Aukční portál“, vpravo přihlašovací box „login:“, „heslo:“ a tlačítko „Prihlasit“. Odkaz na registraci není vidět.
- Tabulka položek se sloupci `Název | Popis | Kategorie | Počet | Cena | Uživatel | (akce)`. U nepřihlášeného je v posledním sloupci text „Musite se prihlasit“.
- Pokud zatím nikdo nepřihodil, jsou buňky Cena a Uživatel sloučené do textu „Nikdo neprihazuje“.
- Data na screenshotu (6 řádků):
  - LCD Monitor | Prodám starší, funkční LCD monitor | Elektronika | 1 | 100 | uziv1
  - Porcelánová sada | Prodám porcelánovou sadu Bernadotte | Starožitnosti | 1 | Nikdo neprihazuje
  - CRT Monitory | Prodám 2 nefunkční CRT monitory na náhr. díly | Elektronika | 2 | 10 | uziv1
  - Notebook | Prodám 2 měsice starý funkční notebook. Důvod: přechod na lepší. | Eletronika (sic) | 1 | 50 | uziv2
  - Časopis SCORE | Prodám všechna čísla časopisu SCORE rok 2013. Včetně CD. | Časopisy | 12 | 250 | uziv1
  - Skříň | Prodám zachovalou skříň. Důvod: moc velká do mého bytu. | Nábytek | 1 | Nikdo neprihazuje
- Sloupec „Uživatel“ je zřejmě aktuálně nejvyšší přihazující (odvozeno ze screenshotů 2016).

### Databáze

`db_z_reseni_aukce.sql` (DB `aukce`, dump ze soboty 11. 4. 2015) **neodpovídá datům na screenshotu**. Obsahuje jen 2 položky („LCD monitor“, cena 131; „Porcelánová sada“, cena 511, popis s překlepy). Jde nejspíš o vlastní DB studenta, ne o učitelův podklad (nejisté).
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo` jako MD5): uziv1–uziv3, stejné jako u úloh Kino a Stany
- `zbozi` (`ID_zbozi`, `nazev_zbozi`, `popis_zbozi`, `kategorie_zbozi`, `pocet_zbozi`, `cena_zbozi`, `vlastnik_zbozi`, `ID_vlastnika`), latin1, MyISAM. `vlastnik_zbozi`/`ID_vlastnika` drží posledního přihazujícího.
- Učitelova DB musela mít položky s názvem, popisem, kategorií, počtem, cenou a nejvyšším přihazujícím (může být NULL = „Nikdo neprihazuje“) (odvozeno).

### Požadavky (shrnutí)

- Výpis všech aukčních položek v tabulce (Název, Popis, Kategorie, Počet, Cena, Uživatel).
- „Nikdo neprihazuje“ u položek bez příhozu.
- Nepřihlášený vidí „Musite se prihlasit“ a formulář pro přihlášení.
- Přihlášení a odhlášení; přihlášený může přihazovat a má stránku „Moje aukce“ (viz 2016).
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/Aukce/aukce.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/aukce.sql>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/db_connect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/db_connect.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/db_connect_PDO.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/db_connect_PDO.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/index.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/index.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/registrace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/registrace.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/rezervace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/rezervace.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/scripts.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/scripts.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/scripts_PDO.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/scripts_PDO.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/styl.css`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/styl.css>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Aukce/zrusit.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/zrusit.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
