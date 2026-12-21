# PVA 25b – Forum (PVA_25_02_…)

| | |
|---|---|
| **Rok maturity** | 2016 (cesta `maturita2016/` v adresním řádku screenshotů (ověřeno např. u `PVA_25_01_Eshop/eshop_index.php`)) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2016/…`); screenshoty pořídil autor repozitáře (maturita 2016), některé s jeho červenými poznámkami. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | není vidět (oříznutý screenshot) |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/PVA 05_25B DB_FORUM/Screenshot_1.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2005_25B%20DB_FORUM/Screenshot_1.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 05_25B DB_FORUM/Screenshot_2.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2005_25B%20DB_FORUM/Screenshot_2.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 05_25B DB_FORUM/Screenshot_3.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2005_25B%20DB_FORUM/Screenshot_3.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 05_25B DB_FORUM/Screenshot_5.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2005_25B%20DB_FORUM/Screenshot_5.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/25b/Forum/forum.sql` → uloženo jako `db_z_reseni_forum.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/Forum/forum.sql>  
  (commit [f5dd563](https://github.com/Ash258/SSPTAJI/commit/f5dd563d53b20491ecdc8429c6da9845906c5ad8) „Add forum and Aukce“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Aplikace **Forum** (nadpis „Forum“). Adresní řádek je na všech screenshotech oříznutý. V roce 2015 byl skript `forum_index.php` (`…/maturita2015/PVA_25_02_Forum/forum_index.php`), v roce 2016 zřejmě analogicky (nejisté). Ve složce jsou Screenshot_1, 2, 3 a 5; Screenshot_4 v repozitáři chybí.

**Nepřihlášený uživatel (Screenshot_3)**
- Vlevo tabulka `Nazev | Kategorie | Autor | (prázdná hlavička)`. Druhý sloupec obsahuje text příspěvku, přesto má hlavičku „Kategorie“ (po přihlášení „Text“).
- Pod každým příspěvkem jsou jeho odpovědi; název odpovědi je zarovnán doprava (odsazen). U příspěvku je v posledním sloupci „Musite se prihlasit“, u odpovědi „Nelze“:

  | Nazev | Kategorie | Autor | |
  |---|---|---|---|
  | Prispevek 1 | Text prispevku 1 | uziv1 | Musite se prihlasit |
  | &nbsp;&nbsp;Odpoved 1 | Odpoved 1 na prispevek 1 | uziv1 | Nelze |
  | &nbsp;&nbsp;Odpoved 2 | Odpoved 2 na prispevek 1 | uziv2 | Nelze |
  | Prispevek 2 | Text prispevku 2 | uziv1 | Musite se prihlasit |
  | Prispevek 4 | Text prispevku 4 | uziv2 | Musite se prihlasit |
  | &nbsp;&nbsp;Odpoved 3 | Odpoved 3 na prispevek 4 | uziv3 | Nelze |

  (celkem Prispevek 1–5 a Odpoved 1–4; u Prispevek 5 je Odpoved 4 od uziv2)
- Vpravo formulář `login:` / `heslo:` a tlačítko „Prihlasit“. Registrace na screenshotech není.

**Přihlášený uživatel (Screenshot_5)**
- Vpravo „Prihlasen: uziv1“, tlačítko „Odhlasit“ a odkaz „Vlozit novy prispevek“.
- Hlavička tabulky `Nazev | Text | Autor | (akce)`. U příspěvků je odkaz „Odpoved“, u odpovědí text „nelze“ (malé n). Na odpověď se tedy odpovídat nedá.

**Vložení odpovědi (Screenshot_1)**
- Nadpis „Vlozeni odpovedi na prispevek: Prispevek 1“, pole „Nazev:“, textarea „Text:“ předvyplněná „Sem vlozte text odpovedi“, tlačítko „Odeslat“.

**Vložení nového příspěvku (Screenshot_2)**
- Nadpis „Vlozeni noveho prispevku“, pole „Nazev:“, textarea „Text:“ předvyplněná „Sem vlozte text prispevku“, tlačítko „Odeslat“.
- Autorem příspěvku i odpovědi je přihlášený uživatel (odvozeno). Červené poznámky na screenshotech nejsou.

**Rozdíl proti 2015:** stránka pro nepřihlášeného (Screenshot_3) je obsahově shodná s `forum.png` z roku 2015, včetně hlavičky „Kategorie“.

### Databáze

Podle `db_z_reseni_forum.sql` (phpMyAdmin 3.3.3, vygenerováno 6. 4. 2014, databáze `forum`). Soubor je bajtově shodný s `reseni/forum.sql` i `reseni/databaze_forum_new.sql`. Data neodpovídají screenshotům (uživatelé `pospi`, `admin`, `pecan` místo `uziv1`–`uziv3`), takže jde spíš o databázi řešitele (nejisté).
- `uzivatele`: `id` (PK, AI), `login` varchar(15), `heslo` varchar(32) (MD5).
- `zaznamy` (příspěvky): `idz` (PK, AI), `nazevz` varchar(15), `textz` varchar(512), `login` varchar(15) (autor).
- `reply` (odpovědi): `idr` int (PK; v řešení jde o id příspěvku), `id_uz` varchar(30) (autor), `text` text. Odpověď v tomto schématu nemá název a kvůli PK na `idr` může mít příspěvek jen jednu odpověď. Screenshot přitom ukazuje dvě odpovědi u „Prispevek 1“.

### Požadavky (shrnutí)
- Výpis příspěvků a pod každým jeho odpovědí (odsazeně), sloupce název, text, autor.
- Přihlášení loginem a heslem, zobrazení „Prihlasen: …“, odhlášení.
- Nepřihlášenému zobrazit „Musite se prihlasit“ u příspěvků a „Nelze“ u odpovědí.
- Přihlášenému zobrazit odkaz „Odpoved“ u příspěvků a formulář pro odpověď (Nazev, Text, Odeslat).
- Odkaz „Vlozit novy prispevek“ a formulář pro nový příspěvek (Nazev, Text, Odeslat). Autor = přihlášený uživatel.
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
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/prakticka_zadani_2016/` (obsah ověřen jako shodný s gitovými bloby).
