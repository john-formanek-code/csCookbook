# Ostrá zadání praktických maturit – Wayback, web školy a hosty mimo GitHub

Stav k 9. 12. 2026. Rozsah: SPŠ Jihlava (dříve SŠPTA Jihlava), obor 18-20-M/01, praktická maturita (PVA, APV, PRM/IAP). GitHub řeší jiní agenti.
Všechny stažené soubory jsou nedůvěryhodná data. Nic se nespouštělo.

## Průběžný log (dotazy, URL, verdikty)

### 1. Wayback CDX
- `http://web.archive.org/cdx/search/cdx?url=ssptaji.cz/*&output=txt&limit=50000&fl=timestamp,original,mimetype,statuscode&collapse=urlkey` → 2223 unikátních URL (www.ssptaji.cz). Filtr na maturit|prakt|zadan|zkousk|pva|prm|apv|iap|zip|rar|ukazk|vzor → jen stránky s ústními tématy 2019–2025, 2023 PDF témat jiných oborů (A-POD, L-EL, L-ST, P-MEL, P-MES, P-PRT, L-IT ANJ), EL4_mat_zari2024.pdf (elektro), JZS podzim 2024 přílohy, přijímačky. **Žádné zadání praktické maturity IT, žádný ZIP/DOC.** Všech 362 `/userfiles/` URL prošlo ručně – nic k PVA/PRM/APV.
- `url=sspta.cz/*`, `url=www.sspta.cz/*`, `matchType=domain` → 0 záznamů (doména sspta.cz v archivu není).
- `url=prumyslovkajihlava.cz&matchType=domain` → 4405 URL, jen www.prumyslovkajihlava.cz. Filtr → jen stránky Maturity, Cambridge, novinka „Praktické maturity v plném proudu“, přihlášky, přijímačky ČJ/MAT. **Nic.**
- `url=moodle.ssptaji.cz/*` → 23 URL, jen login stránka, JS/CSS, forgot_password. **Žádný obsah kurzů.** `archive.org/wayback/available?url=moodle.ssptaji.cz` → prázdné.
- Wayback během práce opakovaně vracel „Temporarily Offline“ (CDX s matchType=domain pro ssptaji.cz se nepodařilo stáhnout, viz níže opakování).

### 2. Živý Moodle
- Moodle má certifikát od školní privátní CA (CN=SSPTAJI-CA, cert serveru CN=students.ssptaji.cz). Školní CA je veřejně publikovaná na webu (`/userfiles/file/Dokumenty/WiFi/Certifikat/ca-sspta.crt`, staženo z Wayback a použito jen k ověření TLS).
- `https://moodle.ssptaji.cz/`, `/course/index.php`, `/course/search.php?search=maturita` → 303 na `/login/index.php`. Přihlašovací stránka nemá tlačítko „Přihlásit se jako host“. **Verdikt: vše za loginem, neprocházeno.**

### 3. WordPress media knihovna (živý web)
- `https://www.prumyslovkajihlava.cz/wp-json/wp/v2/media?per_page=100&page=1..15` → kompletní výpis 1460 souborů (483 PDF, 17 DOCX, 2 XLSX, zbytek obrázky).
- IT/maturita relevantní: jen seznamy variant `2025/12/Prakt-mat-zk-IT-PRM.pdf`, `2025/12/Prakt-mat-zk-IT-EPO.pdf`, `2026/09/2027-prakt-IT-PRM.pdf`, `2026/09/2027-prakt-IT-EPO.pdf`, témata ústních zkoušek, kritéria, letáky oboru (`02_IT*.pdf`), výsledkové listiny přijímaček (`IT22.pdf`, `IT22-26.pdf` = přijímací řízení, ne maturita). **Žádné konkrétní zadání praktické úlohy ani vzorová úloha.** DOCX/XLSX jsou formuláře (ISIC, stravování, kritéria jiných oborů).
- `wp-json/wp/v2/search?search=maturit|praktick|zadání|PHP|Java|programov` → novinky „Praktické maturitní zkoušky“ (22. 4. 2025, jen Autotronik) a „Praktické maturity v plném proudu“ (16. 4. 2026, obecný text, bez obrázků). **Nic.**

### 4. Wayback – subdomény a starší podoby webu ssptaji.cz
- `url=ssptaji.cz&matchType=domain` (napodruhé prošlo) → 2382 URL; hosty: www (1770), holá doména (108), bakalar (79), bakaweb (29), moodle (23), test (14), advent (10). **Žádná subdoména s výukovým/maturitním obsahem** (bakalar/bakaweb = Bakaláři, advent = docházka PwkWeb2, `test.ssptaji.cz` = Moodle „Školení SŠPTA Jihlava“ pro zaměstnance, jen přihlášení).
- Archiv ssptaji.cz začíná až 2015 (rozložení snímků: 2015: 78, 2016: 406, 2017: 61, 2019: 94, 2021: 164, 2022: 720, 2023: 348, 2024: 317, 2025: 35).
- Prošlé archivní stránky (verdikt u všech: jen ústní témata / organizace, žádné zadání praktické zkoušky):
  - `/pro-maturanty/` snímky 20160516014941, 20170416180814, 20241111011058 – rozpisy, DMP, ústní témata, odkazy na Google Drive / SharePoint.
  - `/okruhy/` snímky 20160517111849 (okruhy 2015/16), 20170416092344, 20220615072506 (témata 2017 – SharePoint `guestaccess` odkazy kasparek/sedo).
  - `/profilova-cast-mz/` 20160517050643 → Google Drive PDF „Profilová část maturitní zkoušky 2016 – Pracoviště Legionářů 3“ (`https://drive.google.com/file/d/0Byu-pKj3hb2_dnZOaFdFS05IZ28/view`, stále veřejné): pro 18-20-M/01 IT: povinně PrgT (ÚZ: APV, PVA, EPO/PRM), SpPC (ÚZ: HW, OPS, POS), **Praktická maturitní zkouška PMZ (PRZ: PVA, APV, EPO, PRM)**, DMP s obhajobou. Jen přehled, ne zadání.
  - Google Drive PDF „Okruhy k ústní maturitní zkoušce z předmětu Programovací technologie“ 2015/16 (`https://drive.google.com/file/d/0Byu-pKj3hb2_NG5oMHQ2UThuVG8/view`, stále veřejné): APV 1–13, PVA 14–26 (HTML, CSS, soubory, pole, vyhledávání, řazení I/II, MySQL DDL/DML/SQL, PHP formuláře, cookies a sessions, propojení s DB), EPO 1–26, PRM 1–21. Ústní okruhy, ne praktická zkouška.
  - Drive PDF s rozpisy ústních zkoušek a obhajob DMP 2016 obsahují jména žáků → **nestaženo / smazáno**, pro účel irelevantní.
  - `/studijni-materialy`, `/temata18`, `/okruhy` (2016-04) – jen 404/redirect. `?func=viewcategory&catid=…` (345 URL) – vykreslí jen titulní stránku.
  - `/maturitni-zachrana/` – Scio projekt (ČJ, M, AJ, NJ), irelevantní. Menu „PRO PROGRAMÁTORY“ → `/gdg-jihlava/` (Google Developer Group), irelevantní.
- Rozpisy ústních zkoušek IT4A/IT4B (Drive PDF z `/pro-maturanty/` 2016) obsahují jen ústní části (příprava/zkouška ČJL, PrgT, SPPC, ANJ), praktická zkouška v nich není. **Zadání praktické zkoušky se na webu nikdy nezveřejňovala.**

### 5. Kandidátní starší/jiné domény (Wayback CDX)
- `spsji.cz` → 639 URL (2001–2018), ale je to **Střední policejní škola Jihlava**, ne SPŠ. Irelevantní.
- `spsjihlava.cz`, `sspta-ji.cz`, `sps-jihlava.cz`, `sps-ji.cz` → 0 záznamů. `spstji.cz`, `ssptaji.eu`, `prumyslovka-jihlava.cz`, `spsjihlava.eu` → při prvním pokusu IA offline, opakování viz níže.
- `johanovsky.cz` → existuje, ale jde o web grafika (jiná osoba), irelevantní. `johanovsky.wz.cz`, `johanovsky.webnode.cz`, `johanovsky.github.io`, `kadlec-apv.webnode.cz`, `pva-ssptaji.webnode.cz`, `ssptaji.webnode.cz` → 0. `sedo.cz` → cizí doména (parking), irelevantní.

### 6. Jiné hosty
- **GitLab API** (`https://gitlab.com/api/v4/projects?search=…`): ssptaji, sspta, spsjihlava, „sps jihlava“, maturita2016, maturita2015, „prakticka maturita“, prakticka-maturita, maturita-pva, „maturita pva“, „maturita prm“, PVA_25, jihlava → **0 projektů**. `search=maturita` → 20 projektů, žádný z SPŠ Jihlava (prověřeny stromy Chriskorinek/ondra-maturita, sevcak/maturita-notes [slovenská škola], NeviTomiii/…, maxa_ondrej_school/maturita, kronerm/opsh-maturita, silerdominik/e-commerce).
- **Codeberg API** → HTTP 429 (rate limit „Search and filtering is seeing a high influx…“), neprověřeno.
- **Software Heritage** → 403 / Anubis bot challenge; neobcházeno.
- **Ulož.to** – veřejné vyhledávání zrušeno (`/hledej` → 404). **Sdílej.cz** – vyhledávání `maturita-ssptaji`, `maturita-pva` vrací jen reklamní stránku bez výsledků.
- **YouTube** (vyhledávání přes stránku výsledků): „ssptaji“, „SŠPTA Jihlava maturita“, „praktická maturita PHP“, „maturita PVA php“, „SPŠ Jihlava IT maturita“, „prumyslovka jihlava informační technologie“, „Karel Johanovský SŠPTAJI“, „PRM Okruh Johanovský“, „APV Kadlec SŠPTAJI“. Nalezeno: kanál „Rosťa Sabo“ – záznamy výkladu **ústních** okruhů PRM 1–21 (2016–2017, např. https://www.youtube.com/watch?v=Te9vVIDfQmU), maturitní plesy, propagační videa. **Žádné video praktické maturity ani zadání.** Kanál @kareljohanovsky7830 = hobby (Gravitrax, Nerf), irelevantní.
- **Vyhledávače**: WebSearch (30+ dotazů, viz níže) bez výsledku; DuckDuckGo HTML/lite – první dotaz `"ssptaji" maturita` vrátil výsledky, pak bot-blok; Bing HTML ignoruje `site:`/uvozovky (nepoužitelné); Mojeek 403.
- **Důležitý vedlejší nález (GitHub, mimo můj rozsah):** DuckDuckGo vrátilo repozitáře `github.com/blckmnt/maturita-ssptaji-2024` a `github.com/emd4e/maturita-ssptaji-2024` („My files for maturita finals“, maturita 2024 na SŠPTA). **Oba jsou dnes smazané** (GitHub API 404; účet blckmnt neexistuje, emd4e má jen 2 jiné repozitáře). Wayback `github.com/blckmnt/*`, `github.com/emd4e/*` → 0 snímků. Software Heritage nedostupné (bot challenge). Předáno jako tip pro GitHub agenty.
- Packagist `kudlav/maturita-shop` („Nette project made for school leaving exam“) – škola neuvedena, vazba na Jihlavu neprokázána → irelevantní.

### 7. Další kontroly
- Wayback `ssptaji-my.sharepoint.com/*` → 36 záznamů (OneDrive učitelů kasparek, sedo): 2× PDF z 2019 (dokument MPO s ověřovací doložkou + poškozené PDF), `21-mat-reseni.pdf` (přijímačky), `ANJ-profil-hodnoceni22.pdf`, složka `SVP2022` (ŠVP). **Nic k praktické maturitě IT.** `prumyslovkajihlava-my.sharepoint.com/*`, `prumyslovkajihlava.sharepoint.com/*` → 0; `ssptaji.sharepoint.com/teams/sb` = jen přihlášení.
- Wayback `prumyslovkajihlava.cz` – všech 136 archivovaných `wp-content/uploads` (ne-obrázky) porovnáno s živou media knihovnou → žádný smazaný soubor, který by v knihovně chyběl (rozdíly jen v kódování URL). Výpis adresářů `wp-content/uploads/` → 403.
- Živá stránka `https://www.prumyslovkajihlava.cz/pro-studenty/maturity/` – všechny odkazy jsou na už známá PDF 2027 (témata, seznamy variant, kritéria), Moodle = login.
- Wayback `github.com/topics/ssptaji*`, `github.com/topics/spsji*`, `github.com/topics/jihlava*` → 0 snímků. Živě GitHub `topic:ssptaji` i `topic:spsji` → jen `Ash258/SSPTAJI` (pokrývají GitHub agenti).
- Předsloučení (do 1. 7. 2014) měla škola název „Střední průmyslová škola Jihlava“; její tehdejší doménu jsem nenašel (`spsjihlava.cz`, `sps-jihlava.cz`, `sps-ji.cz`, `spstji.cz` → 0 snímků, `spsji.cz` = policejní škola).

### 8. WebSearch dotazy (vše bez relevantního výsledku pro praktická zadání)
`"maturita2016" PVA eshop_index.php` · `praktická maturita SPŠ Jihlava zadání PHP` · `SSPTAJI maturita praktická zadání` · `"PVA_25" maturita kino rezervace sedadel php` · `prumyslovkajihlava maturita praktická zkouška zadání informační technologie` · `"SŠPTA Jihlava" maturita PHP MySQL zadání` · `"ssptaji" OR "SŠPTA" praktická maturita informační technologie YouTube` · `maturitní zadání PHP eshop přihlášení Jihlava průmyslovka` · `"rezervace stanů" php maturita` · `"přihlašování na zkoušky" php mysql maturita praktická úloha` · `"192.168.221.4"` · `"Ash258" SSPTAJI maturita` · `Johanovský PVA PHP Jihlava` · `"Šedo" Jihlava Java programování maturita PRM` · `"maturita-ssptaji"` · `ssptaji maturita github OR gitlab OR bitbucket` · `youtube praktická maturita SŠPTA Jihlava informační technologie` · `reddit OR discord "SPŠ Jihlava" maturita praktická IT` · `scribd OR pastebin maturita PVA PHP "Jihlava"` · `"praktická maturitní zkouška" "Informační technologie" Jihlava PVA APV PRM zadání příklad` (extended) · `Johanovský prezentace PHP MySQL SŠPTA slideshare OR prezi OR docplayer` · `docplayer.cz "SŠPTA Jihlava" OR "SPŠ Jihlava" PHP OR Java OR Access maturita zadání` · `"ssptaji" github` (extended → jen Ash258/SSPTAJI a GitHub topic `ssptaji`) · 2 dotazy na historii školy/domény.
- Výsledky vracely jen jiné školy (SUPŠ Helenín, SPŠ Hostivař, VOŠ a SŠ Boskovice, SSPŠ skripta), vyhlášku 177/2009, VŠ práce a materiály CERMAT.

## Závěr
- **Mimo GitHub jsem nenašel žádné ostré ani oficiální vzorové zadání praktické maturity IT (PVA, APV, PRM/IAP) z SPŠ/SŠPTA Jihlava, z žádného roku.** Složka `ostre-zadani/` zůstává z mé strany prázdná. Nic se nestahovalo jako zadání.
- Škola na webu (ssptaji.cz 2015–2025 ve Wayback, prumyslovkajihlava.cz živě i v archivu, Google Drive/SharePoint odkazy z archivu) zveřejňovala jen **ústní témata, seznamy variant (typ úlohy + body), kritéria hodnocení a rozpisy**. Ukázková/vzorová praktická zadání nikdy veřejně nevyšla. Moodle je celý za přihlášením, bez přístupu pro hosty.
- Formát z let 2015/2016 (screenshoty referenční aplikace na interním serveru `192.168.221.4/maturita2015|2016/…`) vysvětluje, proč zadání nejsou nikde veřejně: existovala jen ve školní síti a na papíře, ven se dostala jen přes archiv absolventa na GitHubu (Ash258/SSPTAJI).
- **Rok 2027:** nenalezeno nic, co by vypadalo jako zadání pro nadcházející zkoušku. Jediné dokumenty 2027 jsou oficiální seznam variant `2027-prakt-IT-PRM.pdf` / `2027-prakt-IT-EPO.pdf` (jen typ úlohy a body, ne zadání) – nic nestaženo.

## Tipy pro GitHub agenty
1. `github.com/blckmnt/maturita-ssptaji-2024` a `github.com/emd4e/maturita-ssptaji-2024` („My files for maturita finals“, maturita 2024 na SŠPTA) – dnes **smazané**, ve Wayback nejsou. Stojí za to zkusit forky, GH Archive (gharchive.org) nebo Software Heritage z prohlížeče (z curl je tam bot challenge).
2. Účet `emd4e` stále existuje (repozitáře `emd4e`, `emd4e-client-tweaks`), takže autor je dohledatelný.

## Mezery
- Codeberg (429), SourceForge (403), Software Heritage (bot challenge), DuckDuckGo (po 1. dotazu bot-blok), Mojeek (403) – neprověřeno nebo jen částečně. Bing HTML nefiltruje `site:` (nepoužitelné).
- Pastebin, Scribd, Discord a Reddit nemají veřejné vyhledávání bez enginu, WebSearch nic nevrátil. Ulož.to už veřejné vyhledávání nemá.
- Doménu SPŠ Jihlava z doby před sloučením (do 2014) jsem nenašel.
