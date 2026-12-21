# PVA 25b – Kino – rezervace sedadel (PVA_25_07_Kino)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_25_07_Kino/kino_index.php`, `http://192.168.221.4/maturita2015/PVA_25_07_Kino/kino_moje.php` |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_07_kino/kino_index.jpg`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_07_kino/kino_index.jpg>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_07_kino/kino_moje.jpg`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_07_kino/kino_moje.jpg>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_07_kino/index.bmp` → uloženo jako `kino_index.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_07_kino/index.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/kino.sql` → uloženo jako `podklad_kino.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data se **shodují** se screenshoty referenční aplikace, takže jde pravděpodobně o učitelův podklad dodaný k zadání
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/kino.sql>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** „Rezervace sedadel“ (titulek okna „Rezervace sedadel v kine“).

Všechny tři obrázky jsou z **učitelova referenčního webu** (stejný server i adresář `maturita2015/PVA_25_07_Kino/`), žádný není studentská verze. `kino_moje.jpg` je stránka `kino_moje.php` „Moje rezervace“, slovo „moje“ v názvu souboru jen kopíruje název skriptu. `kino_index.jpg` (11:16) a `kino_index.png` z BMP (11:19, v liště je otevřené Malování) ukazují stejný stav hlavní stránky. Úplnější sada screenshotů (přihlášený stav, Rezervovat/Zrusit) je ve složce `2016/PVA/07_25b_Kino_RezervaceSedadel`.

**Hlavní stránka `kino_index.php`, nepřihlášený uživatel**
- Záhlaví s nadpisem „Rezervace sedadel“, vlevo obsah, vpravo přihlašovací box „login:“, „heslo:“ a tlačítko „Prihlasit“. Odkaz na registraci není vidět.
- Pro každý sál: nadpis `sal N`, řádek „Program: <film>“, „Sedadla:“ a tabulka o dvou řádcích: čísla sedadel 1–10 a pod nimi stav „Volno“ nebo „Obsazeno“.
- Data na screenshotu:
  - sal 1, Program: Hobit: Šmakova dračí poušť: obsazena sedadla 3 a 4
  - sal 2, Program: Pulp Fiction: obsazeno sedadlo 1
  - sal 3, Program: Postradatelní 2: obsazeno sedadlo 8
  - sal 4, Program: Vlk z Wall Street: vše „Volno“

**Stránka `kino_moje.php`, Moje rezervace (přihlášený uziv1)**
- Nadpis „Moje rezervace“, text „Uzivatel: uziv1 a jeho rezervace“.
- Tabulka `sal | program | kreslo | (akce)`, v posledním sloupci odkaz „Zrusit“:
  - sal 1 | Hobit: Šmakova dračí poušť | 3 | Zrusit
  - sal 1 | Hobit: Šmakova dračí poušť | 4 | Zrusit
  - sal 3 | Postradatelní 2 | 8 | Zrusit
- Pod tabulkou odkaz „Zpet na hlavni stranku“.

Přihlášený stav hlavní stránky ani hlášky přihlášení na screenshotech z roku 2015 nejsou. Červené poznámky: žádné.

### Databáze

Z `podklad_kino.sql` (DB `kino`, utf8_czech_ci, dump z 2. 3. 2014; data přesně odpovídají screenshotům):
- `kino_saly` (`kino_saly_id`, `kino_saly_nazev`, `kino_saly_program`): 4 sály
- `kino_rezervace` (`kino_rezervace_id`, `kino_rezervace_idUzivatel`, `kino_rezervace_idSal`, `kino_rezervace_kreslo`): 4 rezervace (uziv1: sál 1/3, 1/4, 3/8; uziv2: 2/1)
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo` jako MD5): uziv1, uziv2, uziv3; heslo je MD5 loginu (např. heslo „uziv1“)
- Počet sedadel v sále (10) v DB uložen není, je pevně daný (odvozeno).

### Požadavky (shrnutí)

- Výpis všech sálů s programem a tabulkou 10 sedadel; nepřihlášenému ukázat „Volno“/„Obsazeno“.
- Přihlášení a odhlášení proti tabulce `uziv` (MD5 hesla), stav v session.
- Přihlášený uživatel rezervuje volné sedadlo a ruší své rezervace (podrobněji viz 2016).
- Stránka „Moje rezervace“ (`kino_moje.php`) s rezervacemi přihlášeného uživatele, odkazem „Zrusit“ a odkazem zpět na hlavní stránku.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/db_connect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/db_connect.php>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/index.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/index.php>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/kino.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/kino.sql>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/rezervace.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/rezervace.php>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/rezervovat.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/rezervovat.php>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/scripts.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/scripts.php>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/styl.css`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/styl.css>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)
- `PRAKTICKÁ/PVA/25b/PVA 10_25B Rezervace Sedadel/zrusit_rezervaci.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2010_25B%20Rezervace%20Sedadel/zrusit_rezervaci.php>  
  (commit [6781b36](https://github.com/Ash258/SSPTAJI/commit/6781b36817df1aee0f7d961eb8fc88384a8e341a) „:muscle: :tada: Add last PVA 25points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/prakticka_zadani_2016/` (obsah ověřen jako shodný s gitovými bloby).
