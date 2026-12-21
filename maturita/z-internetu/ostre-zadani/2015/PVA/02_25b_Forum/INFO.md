# PVA 25b – Forum (PVA_25_02_…)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | http://192.168.221.4/maturita2015/PVA_25_02_Forum/forum_index.php |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/25_02_forum/forum.bmp` → uloženo jako `forum.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/25_02_forum/forum.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/Forum/forum.sql` → uloženo jako `db_z_reseni_forum.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/forum.sql>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Z roku 2015 je jen jeden screenshot (`forum.png`, Windows XP + Firefox 3, 1280×1024): úvodní stránka pro nepřihlášeného uživatele. Přihlášený stav a formuláře pro příspěvek a odpověď zde nejsou. Úplné zadání je popsáno ve složce `2016/PVA/02_25b_Forum`.

- Aplikace **Forum** (titulek okna „Forum - Mozilla Firefox“, nadpis „Forum“), skript `forum_index.php` (adresář `PVA_25_02_Forum`).
- Vlevo tabulka `Nazev | Kategorie | Autor | (prázdná hlavička)`. Druhý sloupec obsahuje text příspěvku, přesto má hlavičku „Kategorie“.
- Pod každým příspěvkem jsou jeho odpovědi (název zarovnán doprava). U příspěvku je v posledním sloupci „Musite se prihlasit“, u odpovědi „Nelze“:

  | Nazev | Kategorie | Autor | |
  |---|---|---|---|
  | Prispevek 1 | Text prispevku 1 | uziv1 | Musite se prihlasit |
  | &nbsp;&nbsp;Odpoved 1 | Odpoved 1 na prispevek 1 | uziv1 | Nelze |
  | &nbsp;&nbsp;Odpoved 2 | Odpoved 2 na prispevek 1 | uziv2 | Nelze |
  | Prispevek 3 | Text prispevku 3 | uziv1 | Musite se prihlasit |
  | Prispevek 5 | Text prispevku 5 | uziv2 | Musite se prihlasit |
  | &nbsp;&nbsp;Odpoved 4 | Odpoved 4 na prispevek 5 | uziv2 | Nelze |

  (celkem Prispevek 1–5 a Odpoved 1–4)
- Vpravo formulář `login:` / `heslo:` a tlačítko „Prihlasit“. Odkaz na registraci není vidět.
- Červené poznámky: žádné.
- Obsahově je stránka shodná se Screenshot_3 z roku 2016.

### Databáze

Ve složce je i `db_z_reseni_forum.sql`, bajtově shodný se souborem v `2016/PVA/02_25b_Forum` a s `reseni/forum.sql` (phpMyAdmin 3.3.3, 6. 4. 2014, databáze `forum`). Data neodpovídají screenshotu (uživatelé `pospi`, `admin`, `pecan`), takže jde spíš o databázi řešitele (nejisté).
- `uzivatele`: `id` (PK, AI), `login` varchar(15), `heslo` varchar(32) (MD5).
- `zaznamy` (příspěvky): `idz` (PK, AI), `nazevz` varchar(15), `textz` varchar(512), `login` varchar(15).
- `reply` (odpovědi): `idr` int (PK, id příspěvku), `id_uz` varchar(30), `text` text.

### Požadavky (shrnutí)
- Výpis příspěvků a pod nimi jejich odpovědí (název, text, autor) na `forum_index.php`.
- Přihlašovací formulář (login, heslo). Nepřihlášenému zobrazit „Musite se prihlasit“ u příspěvků a „Nelze“ u odpovědí.
- Vkládání příspěvků a odpovědí po přihlášení: z tohoto screenshotu není vidět, viz složka 2016.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/25b/Forum/DBconnect.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/DBconnect.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/databaze_forum_new.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/databaze_forum_new.sql>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/forum.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/forum.sql>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/index.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/index.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/odpoved.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/odpoved.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/pridani.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/pridani.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/register.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/register.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/scripts_PDO.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/scripts_PDO.php>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)
- `PRAKTICKÁ/PVA/25b/Forum/styl.css`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/styl.css>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
