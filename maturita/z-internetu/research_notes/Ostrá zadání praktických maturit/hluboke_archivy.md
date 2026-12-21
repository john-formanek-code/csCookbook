# Ostrá zadání praktických maturit: hluboké archivy (Wayback subdomény, Common Crawl, Software Heritage, mirrory)

Stav k 9. 12. 2026 (uzavřeno). Navazuje na `web_archiv.md` (Wayback www.ssptaji.cz, prumyslovkajihlava.cz, WordPress media). Tady jen to, co tam není: subdomény, staré domény před sloučením 2014, Common Crawl, Software Heritage, mirrory smazaných GitHub repozitářů.
Všechna stažená data jsou nedůvěryhodná, nic se nespouštělo. Soukromé osoby neidentifikuji, uvádím jen přezdívky účtů tam, kde jsou nutné jako adresa zdroje.

## 0. Identita školy a domény

- Wikipedie (cs, článek „Střední škola technická Jihlava“, nyní o SPŠ Jihlava): škola vznikla 2014 sloučením **SPŠ Jihlava** (tř. Legionářů 3), **SŠ technické Jihlava** a **SŠ automobilní Jihlava**; 9/2014–12/2024 název SŠPTA Jihlava, od 1. 1. 2025 opět SPŠ Jihlava.
- Staré domény:
  - **`sps-jia.cz`** = původní SPŠ Jihlava, Legionářů 3 (IT obor). Zdroj: inspekční zpráva ČŠI 2011 („www.sps-jia.cz“). **Klíčová doména pro IT do 2014.**
  - `sstji.cz` = SŠ technická (Polenská 2), strojírenské/učňovské obory. Starší revize Wikipedie odkazuje na www.sstji.cz.
  - `ssaji.cz` = SŠ automobilní (Školní 1a).
  - `spsji.cz` je **jiná škola** (Střední policejní škola Jihlava, později blog o policejních školách). Vyřazeno.
  - Wayback CDX bez záznamů: `sps-ji.cz`, `spsjihlava.cz`, `sps-jihlava.cz`, `prumyslovka-jihlava.cz`, `sst-ji.cz`, `ssa-ji.cz`. `spsj.cz` = nesouvisející web.

## 1. Wayback CDX se subdoménami (matchType=domain)

### ssptaji.cz
- `http://web.archive.org/cdx/search/cdx?url=ssptaji.cz&matchType=domain&output=json&fl=original,timestamp,mimetype,statuscode&collapse=urlkey&limit=50000` → **2382 URL**.
- Hosty: www 2115, holé `ssptaji.cz` 108, `bakalar.` 79 (Bakaláři, jen CSS/login), `bakaweb.` 29, `moodle.` 23 (jen login), `test.` 14 (testovací Moodle, jen JS/CSS 2025), `advent.` 10 (PwkWeb2, adventní kalendář), `old.` 1 (301), 3 překlepové hosty (404).
- Filtr maturit|prakt|zadani|zkousk|pva|prm|apv|iap|zip|rar|doc|sql|java|~: jen stránky už pokryté v `web_archiv.md`. **Nic nového.**

### sps-jia.cz (stará SPŠ Jihlava)
- Stejný dotaz s `url=sps-jia.cz` → **1628 URL**: www 1405, `www2.` 109, `linux.` 58, holé 33, `ftp.` 21, `2.` 2.
- Uživatelské stránky (`~user`):
  - `www2.sps-jia.cz/~hill/` (CNC/CAD centrum, 2006–2007: dwg/ipt/pdf příručky Fanuc, Sinumerik) – strojírenství, ne IT maturita.
  - `www2.sps-jia.cz/~matejka/it/` (2007: activboard, didaktika, výuka) – IT, ale jen rozcestník výuky.
  - `www2.sps-jia.cz/~kasparek/`, `linux.sps-jia.cz/~platon/skola/` (2002, informace o oborech, výsledky), `www.sps-jia.cz/~sezi/` (2001, ASM 8051, CGI/HTML výuka), `~TemnaBrana` (studentský literární web 2000–2002).
- `www2.sps-jia.cz/ecdl/` – ECDL testovací středisko (2004–2008), ne maturita.
- `www.sps-jia.cz/blue/` – Joomla web školy (2007–2014): 154 unikátních článků `com_content&task=view&id=N`, rozvrhy/suplování (302 souborů), `blue/staticfiles/HTML/` (wiki o HTML/CSS 2016), `blue/PDF/ITsvp.pdf` (jen 404 záznam z 2026).
- **`www.sps-jia.cz/moodle/`** – Moodle staré SPŠ (2011–2021, téma „sps2“, později s hlavičkou SŠPTA):
  - 235 URL, titulní stránka jen login + kalendář, žádné kurzy pro hosty.
  - 43× `pluginfile.php/...` (Java soubory z výuky PRM 2016: Tank.java, Pokemon.java, Razeni.java, Stack/Queue, Cesar, Morse…, a `mod_assignment/submission/31341/PROJEKT_radad_3ITB.xlsx`) – **všechny zachycené jako HTTP 303 (přesměrování na login), obsah v archivu není.**
  - `mod/assignment`, `mod/quiz`, `mod/book`, `mod/page` → jen 404 záznamy bez parametrů.
  - **Verdikt: Moodle obsah nebyl nikdy veřejně archivován (za loginem).**
- Joomla články: všech 154 unikátních `com_content&task=view&id=N` staženo z Wayback (`/web/<ts>id_/…`) a prohledáno na maturit|praktick|zadání|zkoušk a odkazy na pdf/doc/zip/xls. Relevantní jen zprávy o výsledcích společné části 2011/2012 (id 344, 400, 401), „Jaderná maturita“ (soutěž ČEZ), plesy, popisy oborů (id 37 „Informační technologie“ + leták `PDF/IT.pdf`), přijímačky (`ukazkove_priklady_SPS.pdf` = vzorové příklady z matematiky k přijímačkám, staženo a ověřeno), dokumenty školy (školní řád, výroční zpráva 2009/10). Web má sekci „Přihlášení“ pro členy, ta archivovaná není. **O praktické maturitě IT ani zadání nic.**
- Starší CMS `www.sps-jia.cz/tno/` (2004–2007): 19 archivních stránek (`page.php?page=…`, výpisy aktualit `sl=6…60`) staženo a prohledáno. V menu je položka „Maturitní zkoušky“ (`?page=0105000000`), ale jediný snímek s kódem 200 (20070424) vrací místo ní titulní stránku s aktualitami, ostatní snímky jsou 302. Obsah stránky o maturitě tedy archivovaný není. Další odkazy vedou jen k přijímačkám (vzorové příklady M/F, `tno/data/kriteria.doc` = kritéria přijímacího řízení; .doc nestahován) a k letáku `tno/data/multimedia-marketing.doc` (nestahován).
- `www2.sps-jia.cz/~matejka/it/vyuka.html` (2007) = projekt interaktivní tabule ve výuce ICT, nic k maturitě. `blue/staticfiles/HTML/` = „Učebnice HTML a CSS“ (CMSimple, 2016), nic k maturitě.

### Ostatní domény
- `sstji.cz` (matchType=domain) → 3345 URL (www, holé, `mail.`): jen strojírenské/učňovské obory, „Maturity 2013“ = harmonogram. Žádné IT.
- `ssaji.cz` → 200 URL, jen www, autoškola/automobilní obory. Žádné IT.
- `192.168.221.4` (interní server s referenčními aplikacemi) → 0 záznamů (očekávaně).

## 2. Software Heritage

API: `https://archive.softwareheritage.org/api/1/origin/search/<term>/?limit=1000` (anonymní limit; s výchozím UA curl vrací 403, s popisným UA „archive-research-script/1.0“ 200).

| Dotaz | Počet | Relevantní nálezy |
|---|---|---|
| `ssptaji` | 2 | `github.com/Ash258/SSPTAJI` (snapshot 2021-09-01, už vytěženo), **`github.com/emd4e/maturita-ssptaji-2024`** (bez snapshotu) |
| `sspta` | 3 | totéž + `github.com/ssptakai/git_ws` (nesouvisí) |
| `maturita-ssptaji` | 1 | `emd4e/maturita-ssptaji-2024` |
| `spsji`, `sps-jia`, `spsjia`, `prumyslovka`, `maturita%20jihlava` | 0–16 | nic souvisejícího (cizí „sps-lco“, „SPS-JiaYong“ apod.) |
| `jihlava` | 9 | GDG Jihlava, angular_cz Jihlava školení, mizza-cz/jihlava-v-kondici… nic školního |
| `pva_25`, `it4a` | 700+ (substring šum) | nic |
| `prakticka-maturita` | 4 | Kubas556/prakticka_maturita_2020, fibtx/, breberafilip/, bxxf/maturita-prakticka – jiné školy (neověřováno dál, mimo SPŠ Jihlava) |
| `blckmnt` | 6 | jen osobní repozitáře účtu (dotfiles, startpage, wallpapers…), **maturitní repo ne** |

### Smazaný repozitář `maturita-ssptaji-2024` (lead od koordinátora)
- `GET /api/1/origin/https://github.com/emd4e/maturita-ssptaji-2024/get/` → 200 (origin známý).
- `/visits/` → 1 návštěva **2026-04-22, status `not_found`, snapshot null** → SWH repo nikdy nestáhl, v té době už neexistovalo.
- `https://github.com/blckmnt/maturita-ssptaji-2024` → SWH 404 (origin neznámý).
- ecosyste.ms (`https://repos.ecosyste.ms/api/v1/hosts/GitHub/repositories/blckmnt%2Fmaturita-ssptaji-2024`) → metadata: vytvořeno **2024-02-12 10:10 UTC**, poslední push 2024-02-16 16:36 UTC, velikost 7101 kB, výchozí větev `main`, README.md, 0 forků, popis null; `previous_names` = jen blckmnt/…; poslední synchronizace 2024-02-16. Pro `emd4e/...` ecosyste.ms nic nemá. Účet `blckmnt` dnes na GitHubu neexistuje (404), `emd4e` ano (jen 2 profilové repozitáře). Pravděpodobně jde o tentýž repozitář po přejmenování účtu (neověřeno).
- `codeload.github.com/.../tar.gz/refs/heads/main` → 404 u obou. Sourcegraph (`repo:maturita-ssptaji`) → 0 výsledků.
- Wayback `archive.org/wayback/available?url=github.com/blckmnt/maturita-ssptaji-2024` → žádný snapshot.
- Wayback CDX (prefix) `github.com/blckmnt/`, `github.com/emd4e/`, `raw.githubusercontent.com/blckmnt/`, `raw.githubusercontent.com/emd4e/` → **0 záznamů** (kontrola funkčnosti: `github.com/Ash258/SSPTAJI` → 69 záznamů, takže CDX fungoval).
- archive.today (`archive.ph/github.com/...`) → stránka s CAPTCHA, neobcházeno.
- DuckDuckGo HTML → 202 (anti-bot), neobcházeno.
- **GH Archive (veřejné hodinové dumpy `data.gharchive.org/<YYYY-MM-DD-H>.json.gz`, streamováno a grepováno na `maturita-ssptaji`)** a **ClickHouse public playground** (`https://play.clickhouse.com/?user=play`, tabulka `github_events` = GH Archive): úplná historie událostí repozitáře:
  - 2024-02-13 17:56 PublicEvent (repo zveřejněn)
  - 2024-02-16 16:36 PushEvent, commit `281d7a1…` „added Pán much to ČJ“ (= rozbor četby k ČJL)
  - 2024-05-20 12:43 PushEvent, commity `0979221…` „lol“, `0c8cedb…` „lol1“
  - 2024-05-21 15:10 CreateEvent repository + branch main, popis **„My files for maturita finals“** → repo byl smazán a založen znovu s novou historií
  - 2024-05-21 15:21 PushEvent `b501bed…` „first commit“; 2024-05-24 13:04 PushEvent `d86c942…` „24/5/2024/1503“
  - Žádné forky, žádné jiné události. Podle ClickHouse má účet `blckmnt` a `emd4e` stejnou historii (profilové repo vytvořené 2021-05-07 16:55 v obou zdrojích), tj. jde o **jediný repozitář přejmenovaného účtu**, ne o dva.
  - Tentýž účet dal 2023-11-02 hvězdu repozitáři Ash258/SSPTAJI.
- **Verdikt: obsah repozitáře se nedá obnovit z žádného veřejného archivu** (SWH ho nikdy nestáhl, Wayback/CC/archive.today nemají kopii, GH Archive nese jen metadata commitů). Podle jediné známé zprávy commitu šlo aspoň zčásti o podklady k ústní/literární části (ČJL). Že by obsahoval zadání praktické zkoušky, nic nedokládá. Poslední push 24. 5. 2024 (období ústních zkoušek).

### GH Archive / ClickHouse: hledání smazaných repozitářů kolem školy
Dotazy na `https://play.clickhouse.com/?user=play` (tabulka `github_events`, veřejná demo DB, jen čtení):
- `repo_name ILIKE '%ssptaji%' OR '%sspta%' OR '%sps-jia%' OR '%spsjia%'` → ze školy jen `Ash258/SSPTAJI` (2017) a `blckmnt/maturita-ssptaji-2024` (viz výše). Ostatní = náhodné shody („successpta“, „ECCC-CSSP“…).
- `'%jihlav%' | '%prumka%' | '%prumyslovka%' | '%spsji%'` → GDG Jihlava, MHD Jihlava, „Prumka*“ projekty neznámých škol, `matejhovorka/PrumkaJihlava_3ITA_*` (už známé, běžná výuka). Nic maturitního.
- Všechny repozitáře kdy dotčené učitelskými účty (johanovsky, Karel-Johanovsky, bakajstep, adamkankovsky, 1ITA-ssptaji): kromě dnešních `2026_*` existovaly a jsou **smazané** `johanovsky/MobApl3_vyuka`, `johanovsky/MobApl4_vyuka` (9/2025–4/2026, výuka MOA), `johanovsky/PokusnyRep`, `johanovsky/odKankovsky`. MOA není předmět praktické zkoušky; v SWH ani Wayback nejsou. `2026_PVA4`/`2026_PRM3` = aktuální ročníky (maturita 2027) → nestahováno, jen poznámka.
- Repozitáře s „matur“ v názvu od 20 účtů ze sítě školy (hvězdy/forky/pushe na Ash258/SSPTAJI, učitelské repozitáře, 1ITA-ssptaji): jen `blckmnt/maturita-ssptaji-2024`.
- Wayback CDX `github.com/<user>/` (prefix, collapse=urlkey) pro všech 30 účtů z `github_socialni_sit.md` (Ash258, RohacekD, Aisik00, Jonyberry, MichalTichy, johanovsky, Karel-Johanovsky, bakajstep, adamkankovsky, 1ITA-ssptaji, matejhovorka, ClanyX, 9551-Dev, Banderascz, Vjatek, smoliicek, jonashubeny, LoseYourADC, whirduster, xchoch07, xvostr08, vbargl, MatejPrasek, Ashwel, OndrejLudvik, SvobyTom, Backyss, St3pSister, KredencFerenc, Krazazi; 0–22 904 záznamů na účet) a porovnání s dnešními repozitáři: zmizelé repozitáře jsou jen nesouvisející (RohacekD/GLEngine*, MichalTichy/CookBook, IPK-VUT-Project1, dotvvm-contrib; Ash258 jen Scoop/Shovel přejmenování; vbargl/docker-dart-sass; 9551-Dev jen Lua moduly ComputerCraft; u `Ashwel` a `Krazazi` CDX zachytil cizí účty s podobným prefixem). **Žádný smazaný maturitní repozitář.**

Jiné školy (jen pro úplnost, nic nestaženo): `Blue-Killer87/Maturita_IT_2024` (+ fork Tatrank, SPŠ a VOŠ Písek); `MartinTabz/PraktickaMaturitaZadani` (2022, smazané), `MartinTabz/pva-maturita`, `prakticka-maturita-pva-asp/node` (2024) – spolupracovník `senkyr` = SPŠ Trutnov; `filip-bohac/pva-matur`, `bartabohous/pvamatur` (2020, „závěrečná práce“ PHP; DB `6ep_bohac`, pravděpodobně Trutnov, žádné jihlavské otisky jako `uziv_*`); `Kubas556/prakticka_maturita_2020`, `fibtx/`, `breberafilip/`, `bxxf/maturita-prakticka`, `VranaPavel/ssps-pva-maturita` (SSPŠ Praha), `plechipt/pva-maturita-zk*`, `mihaliksps/MaturitaPVACSharp` (Trutnov), `JakubZabry/PraktickaMaturita` (CAD/OP), `Bombonek07/…`, `jVsetecka/maturita_pva_4k` (Praha) – žádná vazba na SPŠ Jihlava.

## 3. Common Crawl

### Metoda
- Index server `https://index.commoncrawl.org/<crawl>-index?url=…&matchType=domain&output=json` byl přetížený (většina dotazů 502/504, např. všech 30 dotazů na `github.com/blckmnt/*` a `github.com/emd4e/*` přes index server skončilo 502/504 bez dat).
- Proto přímé vyhledání v ZipNum indexu: `https://data.commoncrawl.org/cc-index/collections/<crawl>/indexes/cluster.idx` (HTTP Range + binární hledání SURT klíče) → stažení příslušného bloku `cdx-000NN.gz` (Range offset/length) → dekomprese a filtr na prefix. Skript `cc_local.py` (scratchpad).
- SURT prefixy: `cz,sps-jia`, `cz,ssptaji`, `cz,prumyslovkajihlava` a pro krauly od 2024-10 navíc `com,github)/blckmnt`, `com,github)/emd4e`, `com,githubusercontent,raw)/blckmnt`, `com,githubusercontent,raw)/emd4e`.
- Incident: při 4 paralelních workerech CloudFront začal vracet 403. Snížil jsem paralelismus na 1, přidal pauzu 0,4 s mezi požadavky a 60s backoff na 403/503.

### Výsledky
- **GitHub (smazaný repozitář): všech 23 kraulů CC-MAIN-2024-10 … CC-MAIN-2026-47 → 0 záznamů** pro `github.com/blckmnt/*`, `github.com/emd4e/*` i `raw.githubusercontent.com/{blckmnt,emd4e}/*`. Repo existoval 12. 2. – (nejméně) 24. 5. 2024, tedy v době kraulů 2024-10, 2024-18 a 2024-22, a přesto zachycen nebyl.
- `ssptaji.cz` (2024–2026): 1–115 URL na kraul. Obsahem jsou články, stránky oborů, PDF dokumentů školy, `maturitni-obory1/`, `terminy-zkousek/`, `moodle/` (jen rozcestník), `moodle.ssptaji.cz/login/*`, `advent.ssptaji.cz/PwkWeb2` a `bakalar.ssptaji.cz/next/zmeny.aspx`. Z maturitních PDF jsou zachycena jen `Maturitni-temata/*/2023_MZ_*.pdf` (ústní témata, totéž, co už má `web_archiv.md`). Stránka DUMy (projekt CZ.1.07/1.5.00/34.1009, sady VY_32_INOVACE: „Programování a vývoj aplikací – PHP a MySQL“, „Základy jazyka JAVA“, „Algoritmy v jazyce JAVA“…) je jen seznam témat bez souborů. **Nic k praktické zkoušce.**
- `sps-jia.cz` (2024–2026): 0–6 URL na kraul, jen titulní stránka, robots.txt a 404 na staré PDF (výroční zprávy). `prumyslovkajihlava.cz`: jen robots.txt (403).
- Starší krauly (vzorek 9 kraulů CC-MAIN-2013-20, 2013-48, 2014-23, 2014-42, 2015-14, 2015-40, 2016-07, 2016-30, 2016-44): CC tu školu skoro necrawloval. Ze `sps-jia.cz` vždy jen 0–11 URL (titulní stránka Joomla `blue/index.php`, články id 38/39 = obory, `www2.` titulka, robots.txt), ze `ssptaji.cz` jen titulka. Moodle `sps-jia.cz/moodle/` v CC není vůbec. Další staré krauly jsem pro nulový přínos nedokončil (runner zastaven u 2017-13).

## 4. archive.today a další webové archivy

- **archive.today / archive.ph**: `https://archive.ph/ssptaji.cz`, `…/sps-jia.cz`, `…/github.com/blckmnt/maturita-ssptaji-2024`, `…/github.com/emd4e/maturita-ssptaji-2024` → vždy stránka s reCAPTCHA. **Neobcházeno, bez výsledku.**
- **Český webový archiv NK ČR (webarchiv.cz)**: `https://wayback.webarchiv.cz/wayback/*/sps-jia.cz*` → HTTP 403 „Z důvodu autorského zákona nemůžeme tuto stránku zpřístupnit online. Archivované verze … jsou dostupné pouze z Referenčního centra NK ČR“. CDX endpoint neexistuje (404). **Neobcházeno.** Tip pro člověka: NK ČR sklízí celé .cz plošně, takže archivy `sps-jia.cz`, `ssptaji.cz` (a možná i dřív veřejné Moodle stránky) by šly prohlédnout osobně v Referenčním centru NK ČR v Praze.
- **Arquivo.pt** (veřejné CDX `https://arquivo.pt/wayback/cdx?url=<d>&matchType=domain&output=json`): `ssptaji.cz` → 190 záznamů (12/2023 a 6/2024), jen titulní stránka, rss.php, robots.txt a náhledy obrázků. `sps-jia.cz`, `prumyslovkajihlava.cz` → 0. `github.com/blckmnt/` → 0.
- Memento TimeTravel (`timetravel.mementoweb.org/api/json/…`) neodpovídá (nevrací JSON).

## 5. Stažené soubory a verdikty

**Do `ostre-zadani/` jsem nic neuložil.** Žádný z archivů neobsahuje ostré zadání ani oficiální vzorovou úlohu praktické maturity SPŠ/SŠPTA Jihlava, které by už neležely v `2015/PVA`, `2016/PVA` a `2016/APV` (Ash258/SSPTAJI).

Stahováno jen do scratchpadu (dočasné, nedůvěryhodné, nic se nespouštělo):
- 154 Joomla článků + 19 stránek starého CMS `tno/` ze `sps-jia.cz` (Wayback `id_`) → jen aktuality, přijímačky, výsledky státní maturity 2012.
- `ukazkove_priklady_SPS.pdf` (Wayback 20161214) → vzorové příklady z matematiky k přijímačkám, irelevantní.
- Archivní stránka DUMů z `ssptaji.cz` (CC/Wayback 2024) → jen seznam sad, bez souborů.
- Výřezy GH Archive (hodinové dumpy filtrované na `maturita-ssptaji`) a výstupy ClickHouse → jen metadata událostí.
- Výpisy CDX/CC indexů (`cdx/*.txt|json`, `cc/local/*.txt`).

Nestahováno záměrně: Office soubory `.doc` (kriteria.doc, multimedia-marketing.doc, certif.doc, Info_letak.doc; nejde o maturitu a .doc může nést makra); učitelské repozitáře `2026_PVA4`, `2026_PRM3` a další `2026_*` (aktuální výuka, maturita 2027); obsah repozitářů jiných škol.

### Shrnutí verdiktů
| Zdroj | Verdikt |
|---|---|
| Wayback `ssptaji.cz` (všechny subdomény) | nic nového oproti `web_archiv.md` |
| Wayback `sps-jia.cz` (stará SPŠ, 1999–2026) | nová doména nalezená až zde. Moodle s výukou IT (PRM Java 2016, projekty 3ITB) je zachycený jen jako přesměrování na login, obsah chybí |
| Wayback `sstji.cz`, `ssaji.cz` | jiné obory, nic |
| Common Crawl (2024–2026 komplet, 2013–2023 vzorek) | GitHub 0; školní weby nic k praktické zkoušce |
| Software Heritage | jen `Ash258/SSPTAJI` (vytěženo). `emd4e/maturita-ssptaji-2024` bez snapshotu (visit 2026-04-22 not_found) |
| GH Archive / ClickHouse | historie smazaného repa (jen ČJL commit), smazané učitelské repozitáře MOA. Žádné praktické zadání |
| archive.today | CAPTCHA, neobcházeno |
| webarchiv.cz (NK ČR) | jen v Referenčním centru NK ČR, online 403 |
| Arquivo.pt | `ssptaji.cz` jen titulní stránka 2023/2024 |
