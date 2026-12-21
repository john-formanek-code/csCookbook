# Ostrá zadání praktických maturit – dokumentové portály, sdílení souborů, přesné fráze

Stav: dokončeno, 2026-12-09. Rozsah: SPŠ Jihlava (dříve SŠPTA Jihlava, „SSPTAJI“), obor IT, praktická maturita (PVA, PRM, APV, IAP).
GitHub, web školy a Wayback řeší jiní agenti (viz `web_archiv.md`, `github_*.md`, `ash258_kompletne.md`).
Všechny stažené soubory jsou nedůvěryhodná data. Nic se nespouštělo.

## Průběžný log

### 0. Nástroje
- WebSearch (Bing-like index): funguje, ale přesné fráze v uvozovkách nerespektuje.
- DuckDuckGo HTML (`html.duckduckgo.com`): vrací stránku „anomaly“ (captcha) → neobcházeno, nepoužito.
- Bing HTML scrapování: první dotaz OK, další vracely zjevně podvržené/nesouvisející výsledky (seznam.cz, eBay, porno…) → bot-ochrana, výsledky nepoužitelné.
- Yahoo, Startpage, Qwant, Yandex: prázdné odpovědi / JS / captcha → nepoužito.
- **Seznam (`search.seznam.cz`)**: funguje, dobré pokrytí českých PDF; uvozovky bere jen částečně (ukazuje „Neobsahuje …“).
- Logy dotazů (surové výstupy) jen v dočasném scratchpadu, sem přepsán souhrn.

## Výsledek v kostce

- **Žádné nové ostré zadání ani oficiální vzorová úloha SPŠ/SŠPTA Jihlava se na dokumentových portálech, sdílečích ani přes přesné fráze nenašla.** Nic se do `ostre-zadani/` nestahovalo. Jediný známý zdroj ostrých úloh zůstává Ash258/SSPTAJI (2015/2016).
- Několik indexerů už neexistuje (docplayer.cz, slideplayer.cz bez A záznamu, studylib.cz a 1library.cz NXDOMAIN). Jejich obsah je dostupný jen přes Wayback, a to jen u stránek, které byly archivovány.
- Školní Moodle nemá přístup pro hosty (potvrzeno).
- Na osobním webu jednoho IT učitele (jméno z veřejného seznamu učitelů školy) jsou jen pomůcky pro organizaci maturit, ne zadání.
- Pro aktuální maturitu 2027 se nic nenašlo a nic se nestahovalo.

## 1. Dokumentové indexery

| Portál | Stav (9. 12. 2026) | Co jsem zkusil | Verdikt |
|---|---|---|---|
| docplayer.cz | doména bez A záznamu (Cloudflare SOA, web mrtvý); WebFetch: ENOTFOUND | WebSearch `allowed_domains` (SSPTAJI, SŠPTA Jihlava, Legionářů 3, „praktická zkouška“ IT, PHP/MySQL); Wayback `available` pro nalezené URL; CDX regex dotaz na `docplayer.cz/*jihlava*` → 504 timeout | Index zná jen výroční zprávy školy (2009/10 `docplayer.cz/2288859-…`, 2019/20 `docplayer.cz/206822742-…`), ŠVP a cizí školy. Výroční zprávy nejsou v archivu. **Nic s úlohami.** |
| docplayer.cz/17803194 „Rozhodnutí ředitele … profilových zkoušek 2015 a 2016 (září 2014)“ | archiv 2017-10-19 (Wayback) | staženo jen do scratchpadu a přečteno | **Jiná škola** (SŠ technická AGC Teplice: PVY/TVY). Falešný kandidát. |
| slideplayer.cz | doména bez A záznamu | jen WebSearch | nic |
| studylib.cz, 1library.cz | NXDOMAIN | jen WebSearch | nic |
| dokumen.tips | 403 na vyhledávání | WebSearch `allowed_domains` | nic |
| dokumen.pub, documents.pub, vdocuments.mx | web žije, vyhledávání přes JS (nepoužitelné curl) | WebSearch `allowed_domains` | nic k SŠPTA |
| pdfslide.net | přesměrovává na cizí web (doména prodána) | – | mrtvé |
| issuu.com | vyhledávání jen přes JS | WebSearch `allowed_domains=issuu.com` | jen VŠPJ a vyhláška 177/2009, nic k SŠPTA |
| yumpu.com | 202/JS | WebSearch `allowed_domains` | nic |
| scribd.com, studocu.com, coursehero | – | WebSearch (SPŠ Jihlava, PHP MySQL praktická maturita, Telefonní seznam, Rezervace) | jen zahraniční PHP cvičení; Studocu má jen materiály Gymnázia Jihlava (ČJ) a VŠPJ |
| edu.ceskaskola.cz, edu-sharing.cz, nastudovano.cz | nedostupné (spojení selže) | – | nic |
| prezi, slideshare, notion.site, sites.google.com, webnode, wz.cz, estranky, wixsite | – | WebSearch `allowed_domains` (SŠPTA/SSPTAJI/SPŠ Jihlava maturita; Jihlava praktická maturita PHP Java Access) | jen SOŠMP Jihlava (jiná škola), cizí studentské weby (maturitaformalita.4fan.cz, cviceniphp.wz.cz, simiikqqq.github.io: bez vazby na Jihlavu) |

## 2. Přesné fráze (WebSearch, Seznam; Bing/DDG viz Nástroje)

Dotazy (všechny bez relevantního nálezu, pokud není uvedeno jinak):
- `"SSPTAJI"`, `"SSPTAJI" maturita`, `"SŠPTA Jihlava" maturita`, `"SŠPTA Jihlava" praktická maturitní zkouška zadání` → web školy, Bakaláři, Moodle login, Facebook, plesy (dko.cz), hodnoceni-skol.cz. Nic s úlohami.
- `"maturita2015"`, `"maturita2016"`, `"maturita2017"`, `"maturita2016" php zadání` → knihy „Maturita 2016“, Cermat. Nic.
- `"PVA_25_01"`, `"PVA_15_01"`, `"PVA_25_02_Forum"`, `"kino_index.php"`, `"eshop_index.php"`, `"forum_index.php"`, `"telefony_index.php"`, `"hotel_index.php"`, `"192.168.221.4" maturita` → 0 nebo šum. Adresy školního serveru se mimo screenshoty Ash258 nikde nevyskytují.
- `"Prevody komplexnich cisel"`, `"Převody komplexních čísel" php`, `php komplexní čísla goniometrický tvar algebraický tvar převod formulář` → jen matematické materiály.
- `"SQL Dotazy nad DB Telefonní seznam"` → 0.
- `"Rezervace sedadel" … "Obsazeno" php`, `"Rezervace stanů" php`, `"Přihlašování na zkoušky" php`, `"Aukční portál" php maturita`, `"Rezervace učeben" php`, `"Rezervace pokojů" php maturita` → komerční rezervační systémy, VŠ práce (theses.cz, fit.vut.cz). Nic.
- Texty přímo ze screenshotů zadání 2016: `"perfeknich"` (překlep v nadpisu „Vypocet abundantnich, perfeknich a deficientnich cisel“), `"abundantnich, perfektnich a deficientnich"`, `"Musite se prihlasit" forum php`, `"deficientní čísla" PHP formulář` → nic. Zadání tedy nikdo nepřepsal na veřejný web.
- Názvy souborů APV 2016: `"Word_25b"`, `"Excel_25b"`, `"Access_25b"` → jen šum.
- Fóra (studenti často vkládají zadání): itnetwork / programujte.com / jakpsatweb + kino/rezervace/stany/zkoušky/komplexní čísla/telefonní seznam → nic odpovídajícího.
- `"Prakt-mat-zk-IT"`, `"prakt-IT-PRM"` → jen seznamy variant na webu školy (2025/12 a 2026/09, už zpracováno jinde; nejde o zadání; 2026/09 = maturita 2027 → nestahováno).
- `"4ITA" maturita PHP`, `"IT4A" maturita PHP`, `"průmyslová, technická a automobilní Jihlava" PHP / VY_32_INOVACE / programování`, `"SŠPTA" PHP MySQL`, `"SŠPTA Jihlava" Java` → jen web školy (témata ústních zkoušek 2024/12, kritéria) a cizí školy.

## 3. Sdílení souborů a studijní portály

- **ulozto.cz**: dnes jen osobní záloha („Ulož.to Disk“), veřejné vyhledávání neexistuje (`/hledej?q=` → „Stránka nenalezena“). Nepoužitelné.
- **sdilej.cz**: veřejný výpis vyhledávání funguje (`https://sdilej.cz/<dotaz>/s`). Dotazy `maturita`, `maturita php`, `pva maturita`, `maturita jihlava`, `sspta`, `praktická maturita`, `maturitni zadani`, `maturita-php`, `maturita-it`, `zadani-php`, `pva`, `php` → jen filmy a seriály, obecné `maturita.rar` / `aj-maturita*.zip` (angličtina) a hodně podezřelých `*.php` (webshelly). **Nic nestahováno.**
- **uschovna.cz**: nemá veřejný výpis, jen odkazy → nelze prohledat.
- **studijni-svet.cz, referaty-seminarky.cz**: HTTP 455 (blokace robotů) → neprocházeno.
- **unium.cz**: 503. **odmaturuj.cz**, **maturitniotazky.cz** (→ vysokeskoly.cz): jen ústní otázky a čeština/angličtina, IT praktické úlohy tam nejsou.
- **rvp.cz / DUM** (→ mojeedu.npi.cz): přes Seznam ani WebSearch nic se SŠPTA Jihlava + PHP/Java.

### Osobní weby učitelů (jen jména z veřejného seznamu učitelů na webu školy)
- Seznam „Učitelé teorie“ (`/kontakty/ucitele-teorie/`) neuvádí předměty. Proto jsem hledal jen u učitele, kterého jiné poznámky už vedou jako učitele IT (třídní 4ITB, GitHub `johanovsky`).
- Jeho osobní DokuWiki `http://www.johanovsti.eu/dw/` je převážně hobby obsah. V sekci „Web → PHP“ jsou školní pomůcky:
  - `php/MaturitniHodiny/`: plánovač časů ústních maturit „Maturitní hodiny SPŠ Jihlava“, výběr tříd 4ST_4EL / 4ITA_B. Neobsahuje zadání. Seznamy žáků jsem neprocházel ani nezaznamenal.
  - `php/MaturitniStopky/`: stopky „Maturitní stopky ANJ“.
  - `php/RandomAssigment/randomAssigmentAdmin.php`: administrace „náhodného přidělení“. Adresář vrací 403, administraci jsem neotevíral, aby nešlo o obcházení přístupu. Možná slouží k losování variant, ale nic veřejného tam není.
  - **Verdikt: žádné zadání praktické maturity.**
- U druhého třídního (4ITA) se přes vyhledávače našly jen nesouvisející osoby se stejným jménem. Dál jsem nepátral.

## 4. Moodle
- `https://moodle.ssptaji.cz/`, `/course/index.php`, `/?redirect=0` → 303 na `/login/index.php`. Přihlašovací stránka nemá přihlášení hosta. `/mod/` (indexované Bingem) → 200 s prázdným tělem. **Bez přihlášení nic.** Neobcházeno.
- `students.ssptaji.cz` (z certifikátu): kořen 404, Wayback CDX 0 záznamů, Seznam ani WebSearch nic. Je to hosting bez veřejného výpisu.

## 5. Stažené soubory
- Do `ostre-zadani/` **nic** (žádný potvrzený nález).
- Do scratchpadu (dočasně, jen k ověření, nespouštěno): archivovaná stránka docplayer 17803194 (jiná škola). WebFetch navíc uložil do tool-results dva PDF cizích škol (sszm.cz VZOR, SŠIPS ukázka), přečtené přes pdftotext.

## 6. Near misses – JINÉ ŠKOLY (nestahováno, jen pro inspiraci)
- **Gymnázium Boženy Němcové HK (gybon), veřejná složka Moodle pro hosty**: `ivt_praxe_2010/2011/2012/2013/2015/2016.pdf`, `mat_praxe_2017.pdf` a řešení v Pascalu. Ostrá praktická maturita IVT, jiná škola i jazyk. <https://moodle.gybon.cz/mod/folder/view.php?id=536>
- **SŠIPS (Střední škola informatiky a právních studií)**: „Praktická maturita z IT – ukázkové zadání“ (instalace PC, síť, SQL aplikace pro evidenci vozidel, dokumentace; plus Python úlohy: převod soustav, přesmyčky, vážený průměr; 7 h). <https://stredniskola.cz/wp-content/uploads/2026/11/SSIPS_Ukazka_prakticke_maturity_IT_upravena.pdf>
- **sszm.cz, IT4, 2026/2027**: „VZOR“ zadání praktické MZ (Programování + Internetové prezentace): témata Python/PHP, GUI, HTML, CSS, formuláře PHP. Jen témata, ne úlohy. <https://www.sszm.cz/file.php?nid=21206&oid=13704907> (a sousední `oid=13704909`, `11043917–11043921`)
- **teleinformatika.eu**: sken „zadání praktické MZ jaro 2021, 4.A“ (obrázkové PDF, nečteno OCR). <https://teleinformatika.eu/maturita/zadani_prakticke_MZ_jaro_2021_4.A.pdf>
- **SPŠ Nové Město n. M. (info.spsnome.cz)**: stránky „Maturita VYT – praktické úlohy“ a „Maturita WEB 19/20 – PHP“, MS Word formuláře apod. Blízké APV/PVA. <http://info.spsnome.cz/Maturita/WEB-20>, <http://info.spsnome.cz/Maturita/Priklady08>. Stránka `VYT-prakticke-ulohy` při ověření vrátila 404.
- **SPŠ Ústí n. L. (spsul.cz)**: „Maturitní témata PZOP 4IT 23/24“. Pozor, tato škola používá také zkratky 4ITA a PVA. Odkaz při ověření vrátil 404. <https://spsul.cz/gyrgojel/2023/10/Maturitni-temata-PZOP-4IT-23-24.pdf>
- **SŠ Hostivař**: „PZOP obor IT 18-19“ (C#, mikrokontroléry). <https://www.skolahostivar.cz/assets/download/PZOP%20obor%20IT%2018-19.pdf>
- **SPŠE a I Ostrava**: „I_PRG_prakticka_25_26_temata“. <https://www.spseiostrava.cz/cs/component/jdownloads/?task=download.send&id=815&catid=32&m=0&Itemid=101>
- **sspvc.lixis.cz**: „Praktická maturitní zkouška – Správce IT 2026“ (organizace). <https://sspvc.lixis.cz/maturita/SIT_prakticka_maturita_2026.html>
- Absolvent SPŠ a VOŠ Šumperk zmiňuje praktickou maturitu „Elektronický obchod v PHP a MySQL“ (jen zmínka, bez zadání). To potvrzuje, že typ úlohy „Eshop“ je mezi školami běžný.

## 7. Mezery / co by ještě šlo
- Wayback měl během práce výpadky („Temporarily Offline“). Plošný CDX dotaz s regexem na docplayer.cz skončil timeoutem. Jednotlivé docplayer stránky výročních zpráv SŠPTA v archivu nejsou.
- DuckDuckGo a Bing blokují automatické dotazy, takže přesné fráze nešlo ověřit na Google-like indexu. WebSearch uvozovky nedodržuje. Přesná fráze `"perfeknich"` a ostatní texty ze screenshotů by se daly zkusit ručně v Google.
- Ostrá zadání po roce 2016 (2017–2026) se na veřejném webu zřejmě nevyskytují. Škola je drží na interním serveru nebo v Moodle za loginem.
