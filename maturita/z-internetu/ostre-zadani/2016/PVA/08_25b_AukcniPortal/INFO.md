# PVA 25b – Aukční portál (PVA_25_08_…)

| | |
|---|---|
| **Rok maturity** | 2016 (cesta `maturita2016/` v adresním řádku screenshotů (ověřeno např. u `PVA_25_01_Eshop/eshop_index.php`)) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2016/…`); screenshoty pořídil autor repozitáře (maturita 2016), některé s jeho červenými poznámkami. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | není vidět (oříznutý screenshot) |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/PVA_11_25B Aukcni Portal/Screenshot_1.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_11_25B%20Aukcni%20Portal/Screenshot_1.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_11_25B Aukcni Portal/Screenshot_2.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_11_25B%20Aukcni%20Portal/Screenshot_2.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_11_25B Aukcni Portal/Screenshot_3.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_11_25B%20Aukcni%20Portal/Screenshot_3.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_11_25B Aukcni Portal/Screenshot_4.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_11_25B%20Aukcni%20Portal/Screenshot_4.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_11_25B Aukcni Portal/Screenshot_5.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_11_25B%20Aukcni%20Portal/Screenshot_5.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/Aukce/aukce.sql` → uloženo jako `db_z_reseni_aukce.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Aukce/aukce.sql>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** „Aukční portál“. Je to stejná aplikace se stejnými daty jako v roce 2015 (`2015/PVA/08_25b_AukcniPortal`, kde je vidět adresa `…/maturita2015/PVA_25_08_Aukce/aukce_index.php`).

Screenshoty jsou oříznuté, bez adresního řádku. Červené poznámky: žádné.

**Hlavní stránka, přihlášený uziv1 (Screenshot_4)**
- Vpravo „Prihlasen: uziv1“, tlačítko „Odhlasit“ a odkaz „Moje aukce“.
- Tabulka `Název | Popis | Kategorie | Počet | Cena | Uživatel | (akce)`. V posledním sloupci je u **každé** položky textové pole a tlačítko „Prihodit“, i u položek, kde je nejvyšší přihazující sám uziv1, a u položek „Nikdo neprihazuje“.
- Data: LCD Monitor 100 uziv1; Porcelánová sada „Nikdo neprihazuje“; CRT Monitory 10 uziv1; Notebook 50 uziv2 (kategorie „Eletronika“ (sic)); Časopis SCORE 250 uziv1; Skříň „Nikdo neprihazuje“.

**Přihození (Screenshot_1 a Screenshot_2)**
- Screenshot_1: u LCD Monitor (cena 100) je do pole zadáno „1000“.
- Screenshot_2: po kliknutí na „Prihodit“ je cena 1000 a Uživatel uziv1. Pole je znovu prázdné.
- Zda musí být příhoz vyšší než aktuální cena a jaká se zobrazí hláška, není vidět (nejisté).

**Moje aukce (Screenshot_3)**
- Nadpis „Moje aukce“, text „Uzivatel: uziv1 a jeho aukce“.
- Tabulka `predmet | popis | kategorie | pocet | cena` s položkami, u nichž je uziv1 nejvyšším přihazujícím:
  - LCD Monitor | Prodám starší, funkční LCD monitor | Elektronika | 1 | 1000
  - CRT Monitory | Prodám 2 nefunkční CRT monitory na náhr. díly | Elektronika | 2 | 10
  - Časopis SCORE | Prodám všechna čísla časopisu SCORE rok 2013. Včetně CD. | Časopisy | 12 | 250
- Žádný odkaz na zrušení, jen „Zpet na hlavni stranku“.

**Nepřihlášený (Screenshot_5, po odhlášení)**
- Box „login:“, „heslo:“, „Prihlasit“. V posledním sloupci „Musite se prihlasit“.
- LCD Monitor už má cenu 1000.

**Rozdíl oproti 2015:** 2015 má jen nepřihlášenou hlavní stránku v původním stavu (LCD Monitor 100). 2016 navíc ukazuje přihlášený stav, přihazování a stránku „Moje aukce“. Registrace není vidět ani v jednom roce.

### Databáze

`db_z_reseni_aukce.sql` (shodný se souborem ve složce 2015; DB `aukce`, dump z 11. 4. 2015) **neodpovídá datům na screenshotech**. Má jen 2 položky (LCD monitor 131, Porcelánová sada 511). Spíš jde o vlastní DB studenta (nejisté).
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo` jako MD5): uziv1–uziv3, heslo je MD5 loginu
- `zbozi` (`ID_zbozi`, `nazev_zbozi`, `popis_zbozi`, `kategorie_zbozi`, `pocet_zbozi`, `cena_zbozi`, `vlastnik_zbozi`, `ID_vlastnika`), kde `vlastnik_zbozi`/`ID_vlastnika` drží posledního přihazujícího

### Požadavky (shrnutí)

- Výpis položek aukce s názvem, popisem, kategorií, počtem, cenou a nejvyšším přihazujícím; „Nikdo neprihazuje“, pokud příhoz chybí.
- Nepřihlášený: „Musite se prihlasit“ a přihlašovací formulář.
- Přihlášení a odhlášení; přihlášený má u každé položky pole a tlačítko „Prihodit“. Příhoz nastaví novou cenu a přihlášeného uživatele jako nejvyššího přihazujícího.
- Stránka „Moje aukce“ s položkami, kde je přihlášený uživatel nejvyšším přihazujícím, a s odkazem zpět.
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
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/prakticka_zadani_2016/` (obsah ověřen jako shodný s gitovými bloby).
