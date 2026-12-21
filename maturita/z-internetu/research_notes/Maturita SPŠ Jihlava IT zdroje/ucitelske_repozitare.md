# Učitelské GitHub/GitLab účty a repozitáře SPŠ Jihlava (dříve SŠPTA Jihlava), obor 18-20-M/01

Stav ověřen 2026-12-09 přes `gh api` (autentizovaný GitHub API), GitLab API a web. Repozitář uživatele (`csCookbook`) a jeho vlastník jsou z výsledků vyřazeny.

## 1. Které GitHub/GitLab účty a organizace patří učitelům SPŠ Jihlava?

### Takeaway
Spolehlivě potvrzené jsou dva GitHub účty Ing. Karla Johanovského. Hlavní je **`johanovsky`** s pěti repozitáři pro výuku ve školním roce 2026/27 (`2026_MOA3`, `2026_MOA4`, `2026_PRM3`, `2026_PVA3`, `2026_PVA4`). Druhý, **`Karel-Johanovsky`**, je opuštěný účet z roku 2024 s jedním PWA „HelloWorld“. Pravděpodobně učitelský je ještě účet **`bakajstep`** (Štěpán Bakaj), kde je repozitář výslovně „pro výuku mobilních aplikací SSPTAJI“ (2024/25). Žádnou školní organizaci učitelů ani GitLab účet jsem nenašel; organizace `1ITA-ssptaji` je studentská.

### Cited Findings

**Ověření identity – Johanovský**
- Na školním webu je Ing. Karel Johanovský uveden v sekci „IT oddělení a elektro“ (podpora HW / IT technik), e-mail `johanovsky@prumyslovkajihlava.cz`. Stránka neuvádí vyučované předměty. — [prumyslovkajihlava.cz – IT oddělení a elektro](https://www.prumyslovkajihlava.cz/kontakty/it-oddeleni-a-elektro/)
- Commity v repozitářích účtu `johanovsky` mají autora „Johanovský Karel“ a e-mail `johanovsky@prumyslovkajihlava.cz`. Část starších commitů je autora „johanovsky“. — [commit 1d22469 (.patch ukazuje e-mail)](https://github.com/johanovsky/2026_PRM3/commit/1d22469d0334e11fe994a1c20bcda81421cbc3b7.patch); [historie commitů 2026_PRM3](https://github.com/johanovsky/2026_PRM3/commits/main)
- GitHub commit search `author-email:johanovsky@prumyslovkajihlava.cz` vrací 101 commitů, `author-email:johanovsky@ssptaji.cz` 12 commitů. Oba dotazy míří **jen** do pěti repozitářů `johanovsky/2026_*`. — [GitHub commit search](https://github.com/search?q=author-email%3Ajohanovsky%40prumyslovkajihlava.cz&type=commits)

**Účet `johanovsky`** — [github.com/johanovsky](https://github.com/johanovsky)
- Typ User, založen 2024-08-28. Nemá jméno ani bio, žádné organizace, gisty ani hvězdičky; má 5 veřejných repozitářů a 18 sledujících (studenti). — [GitHub API users/johanovsky](https://api.github.com/users/johanovsky)
- Všech 5 repozitářů vzniklo 2026-09-06 a commity jsou pojmenované datem hodiny (např. „20261203“). Repozitáře tedy slouží jako „tabule“, kam učitel po každé hodině nahraje kód. — [2026_MOA3 commits](https://github.com/johanovsky/2026_MOA3/commits/main)

| Repo | Popis (GitHub) | Jazyk | Poslední push | Obsah (1 řádek) |
|---|---|---|---|---|
| [johanovsky/2026_MOA3](https://github.com/johanovsky/2026_MOA3) | „Repozitář pro výuku MOA3.“ | JavaScript | 2026-11-26 | Vanilla-JS PWA (index.html, index.js, manifest.json, style.css, sw.js) HelloWorld, Counter, Kalkulacka, KamenNuzkyPapir, SpaceMarine; zvlášť pro skupiny IT3A_EPO, IT3A_PRM, IT3B_EPO, IT3B_PRM |
| [johanovsky/2026_MOA4](https://github.com/johanovsky/2026_MOA4) | „Repozitář pro výuku MOA4.“ | JavaScript | 2026-12-08 | PWA „KNPTS“ (kámen-nůžky-papír…) s **IndexedDB** (db.js, score.html/score.js), React + Vite + vite-plugin-pwa (Hello, Counter, Calculator); skupiny IT4A_EPO, IT4A_PRM, IT4B_IT |
| [johanovsky/2026_PRM3](https://github.com/johanovsky/2026_PRM3) | „Repozitář pro výuku PRM3.“ | Java | 2026-12-03 | Úvod do OOP v Javě: třídy, konstruktory s validací, gettery/settery, toString, dědičnost, výjimky (23 souborů) |
| [johanovsky/2026_PVA3](https://github.com/johanovsky/2026_PVA3) | „Repozitář pro výuku PVA3“ | C# | 2026-11-30 | Konzolové C# (.NET Framework) projekty: čtení/kopírování TXT souborů, statistiky z čísel v souboru, 3 max/min, parsování studentů ze souboru, vyhledávání (naivní, se zarážkou, binární) |
| [johanovsky/2026_PVA4](https://github.com/johanovsky/2026_PVA4) | „Repozitář pro výuku PVA4“ | C# | 2026-12-07 | ASP.NET WebForms projekt IT4B_2026: HTML formulář, zpracování GET/POST, proměnné, podmínky a cykly, funkce (vyhledání, quicksort), kvadratická rovnice, postupné dělení |

- Velikosti a ohlasy: 2026_MOA3 má 1 fork; 2026_MOA4 2 forky (jeden z nich [9551-Dev/2026_MOA4](https://github.com/9551-Dev/2026_MOA4)). 2026_PVA4 má ~26,8 MB, protože obsahuje commitnuté soubory projektu a balíčků. — [GitHub API repos/johanovsky/2026_MOA4](https://api.github.com/repos/johanovsky/2026_MOA4)

**Účet `Karel-Johanovsky`** — [github.com/Karel-Johanovsky](https://github.com/Karel-Johanovsky)
- Typ User, založen 2024-09-08, naposledy aktualizován 2024-09-11, 1 repozitář. — [GitHub API users/Karel-Johanovsky](https://api.github.com/users/Karel-Johanovsky)
- [Karel-Johanovsky/PWA_Apps](https://github.com/Karel-Johanovsky/PWA_Apps): bez popisu, JavaScript, vytvořen i naposledy pushnut 2024-09-11. Obsahuje jen `HelloWorld/` (app.js, index.html, manifest.json, package.json, service-worker.js, style.css). Dva commity „prvni commit“ a „Druhy pokus“ od autora „Karel“ s e-mailem `Karel@L-NB16.SSPTAJI.CZ`, tj. hostname školního notebooku v doméně SSPTAJI.CZ. — [commit f75f898 (.patch)](https://github.com/Karel-Johanovsky/PWA_Apps/commit/f75f898934dfa8928d4c9d768487e05c81e7b28e.patch)

**Účet `bakajstep` (Štěpán Bakaj) – pravděpodobně externí vyučující MOA ve 2024/25** — [github.com/bakajstep](https://github.com/bakajstep)
- Profil: jméno Štěpán Bakaj, company „@candlepin“, 27 veřejných repozitářů. Většina jsou VUT FIT školní projekty (IAL, IFJ, IDS, IPK, IPP, BP…). — [GitHub API users/bakajstep](https://api.github.com/users/bakajstep)
- [bakajstep/MOA](https://github.com/bakajstep/MOA) má popis i README „Repozitář pro výuku mobilních aplikací SSPTAJI“. JavaScript, 2024-09-22 až 2024-09-25. Obsahuje app.js, index.html, manifest.json, service-worker.js, style.css. Commity jsou číslované jako kroky výkladu: „2. Vytvoření základní aplikace“, „3. Přidání manifestu pro PWA“, „4. Přidání základního service workera pro podporu PWA“. — [bakajstep/MOA commits](https://github.com/bakajstep/MOA/commits/main)
- [bakajstep/Cinkacka](https://github.com/bakajstep/Cinkacka) („Herni automat“, JS, 2024-11-18 až 2024-12-02) je PWA herní automat se sázkami a záložkami Profil/Automat/Nastavení. — [Cinkacka](https://github.com/bakajstep/Cinkacka)
- [bakajstep/filmReview](https://github.com/bakajstep/filmReview) (JS, 2024-12-14 až 12-15) je PWA na hodnocení filmů s ukládáním do `localStorage`. PR #1 do něj poslal uživatel `adamkankovsky`, který zároveň sleduje účet `johanovsky`, tedy jde nejspíš o studenta školy. — [filmReview PR #1](https://github.com/bakajstep/filmReview/pull/1); [followers johanovsky](https://github.com/johanovsky?tab=followers)
- [bakajstep/Rollage](https://github.com/bakajstep/Rollage) (React + Vite PWA, 2024-12-23 až 2025-02-04) je spíš osobní projekt. Vazba na výuku není doložena. — [Rollage](https://github.com/bakajstep/Rollage)

**Organizace a ostatní nalezené účty (nejsou učitelské)**
- [1ITA-ssptaji](https://github.com/1ITA-ssptaji): organizace pojmenovaná „2ITA SPŠ Jihlava“, založená 2026-06-02. Má jen repozitář `.github` s README (návod na GitHub Desktop, fork a pull request). Všechny commity jsou od studenta Jonáše Hubeného a README odkazuje na „Jonáše, Vítka“. Je to **studentská** třídní organizace, ne učitelská. — [1ITA-ssptaji/.github profile README](https://github.com/1ITA-ssptaji/.github/blob/main/profile/README.md)
- [johanovskyt](https://github.com/johanovskyt) je Tomas Johanovsky (Praha, company Macaly, web johan.fyi) a se školou nesouvisí. [Johanovski](https://github.com/Johanovski) je prázdný účet z roku 2013 (0 repozitářů). — [GitHub API users/johanovskyt](https://api.github.com/users/johanovskyt); [GitHub API users/Johanovski](https://api.github.com/users/Johanovski)
- [davidchocholaty/ucebni-karticky](https://github.com/davidchocholaty/ucebni-karticky) je projekt VUT FIT 2022 a „SSPTAJI – Střední škola technická, průmyslová a automobilní Jihlava“ v něm figuruje jen jako ukázková skupina v seederu. Nejde o učitele. — [GroupSeeder.php](https://github.com/davidchocholaty/ucebni-karticky/blob/main/database/seeders/GroupSeeder.php)
- Vyhledávání uživatelů `spsjihlava`, `ssptaji`, `prumyslovkajihlava` vrací 0 výsledků. `SPSJI` vrací jen nesouvisející účty (např. spsjicin = SPŠ Jičín) a `sspta` účty SSPTAC (proteinová kalkulačka) a ssptakai. — [GitHub user search „spsjihlava“](https://github.com/search?q=spsjihlava&type=users)

**GitLab**
- GitLab API vrací `[]` pro uživatelská jména `johanovsky`, `kjohanovsky`, `karel.johanovsky`, `ssptaji` a `spsjihlava`. Vyhledávání skupin `ssptaji`, `spsjihlava`, `sspta` a `jihlava` je prázdné. Jediná skupina „prumyslovka“ patří pražské škole na Třebešíně. — [GitLab API users?username=johanovsky](https://gitlab.com/api/v4/users?username=johanovsky); [GitLab API groups?search=prumyslovka](https://gitlab.com/api/v4/groups?search=prumyslovka)

**Ostatní učitelé (negativní výsledky)**
- Commit search podle e-mailů dalších zaměstnanců vrátil 0 commitů: `matejicny@prumyslovkajihlava.cz` a `novotny.a@prumyslovkajihlava.cz` (oba z IT oddělení), `zajic@` a `kadlec@` v doménách prumyslovkajihlava.cz i ssptaji.cz. — [GitHub commit search](https://github.com/search?q=author-email%3Akadlec%40prumyslovkajihlava.cz&type=commits); [IT oddělení](https://www.prumyslovkajihlava.cz/kontakty/it-oddeleni-a-elektro/)
- Na školním webu nejsou odkazy na GitHub ani GitLab. E-learning běží na Moodlu `moodle.ssptaji.cz`. — [prumyslovkajihlava.cz](https://www.prumyslovkajihlava.cz/)
- Wayback Machine nemá žádný snímek `github.com/johanovsky*`, jen `johanovskyt`, takže starší repozitáře (např. 2024_/2025_*) nejdou dohledat. — [Wayback CDX](https://web.archive.org/cdx/search/cdx?url=github.com/johanovsky*&output=txt&collapse=urlkey)
- Vyhledávání forků s názvy `2025_MOA`, `2025_PRM`, `2025_PVA` a `2024_MOA` nenašlo žádné repozitáře s vazbou na Jihlavu. — [GitHub repo search](https://github.com/search?q=2025_MOA+in%3Aname+fork%3Atrue&type=repositories)

### Inferences
- Účet `johanovsky` je zjevně hlavní a aktivní výukový účet. Repozitáře se nejspíš zakládají každý rok znovu s prefixem roku (`2026_…`). Účet existuje od 08/2024, ale veřejné jsou jen repozitáře z 09/2026, takže starší ročníky byly pravděpodobně smazány nebo zneveřejněny. Nelze ověřit.
- `Karel-Johanovsky` je zkušební nebo opuštěný účet ze září 2024 (stejný měsíc jako první MOA výuka u bakajstep).
- `bakajstep` velmi pravděpodobně učil (nebo suploval či vedl praxi) MOA na SSPTAJI ve 2024/25. Svědčí pro to popis repozitáře, krokové commity a PR od studenta školy. Na webu školy to ale ověřeno není.
- Skupiny `IT3A_EPO`, `IT3A_PRM`, `IT4B_IT` atd. jsou nejspíš poloviny tříd. Význam zkratek EPO/PRM se z repozitářů nedá zjistit.

### Gaps
- Kompletní seznam IT učitelů s předměty není na webu školy veřejně dostupný; kontakty uvádí jen vedení a IT oddělení. Commit search podle e-mailu proto šlo spustit jen pro několik známých jmen. Dotazy pro `havel@`, `vejsada@`, `francalek@` atd. narazily na sekundární rate-limit GitHubu a nebyly dokončeny.
- Neautentizované GitLab vyhledávání projektů vrací prázdné výsledky, a to i pro obecná slova. Nelze tak vyloučit GitLab projekty, které nejsou pod hledanými uživatelskými jmény.
- Bakajovo působení na škole není potvrzeno oficiálním zdrojem.

## 2. Které repozitáře souvisí s maturitními předměty (PRM, IAP, PVA, MOA, APV)?

### Takeaway
Nejpřímější vazbu na maturitu má **MOA**: `2026_MOA4/*/KNPTS` je kompletní PWA s IndexedDB, tedy přesně typ úlohy „PWA s databází“. **PRM3** (Java) zatím pokrývá jen úvod do OOP a výjimek, ne maturitní algoritmy. **PVA3/PVA4** u Johanovského jsou v **C#/ASP.NET**, ne v PHP/MySQL. Algoritmy (soubory, vyhledávání, quicksort) a formuláře GET/POST jsou ale obsahově blízké PRM a PVA. Pro IAP (JavaFX) ani APV (Access/Excel/VBA) jsem žádný repozitář nenašel.

### Cited Findings
- **PRM (Java)**, [2026_PRM3](https://github.com/johanovsky/2026_PRM3):
  - třídy a objekty: `tridy/Student.java`, `koule/Koule.java` (validace v konstruktoru, setter s kontrolou, toString);
  - výjimky: `vyjimky/Vyjimky1–7.java` (`throw new IllegalArgumentException` v konstruktoru, try/catch);
  - dědičnost: `dedicnost/Soldier.java`, `Shooter.java`;
  - hierarchie a „souboj“: `pokemon/Pokemon.java`, `Pikachu.java`, `Raichu.java`, `Arena.java`, `Arena2.java`;
  - `beasts/EmberDragon.java`.

  Třídy `*Test.java` jsou ruční testovací `main()`, **ne JUnit**. Grafy BFS/DFS, Horner, bisekce, Newton, Morse/Caesar/VIC, řazení, ADT, kolekce, Eratosthenes, permutace, JUnit ani zápis do TXT v repozitáři nejsou. — [strom 2026_PRM3](https://github.com/johanovsky/2026_PRM3/tree/main)
- **MOA (JS/PWA)**:
  - [2026_MOA3](https://github.com/johanovsky/2026_MOA3) obsahuje základy PWA s manifestem a service workerem (cache): HelloWorld, Counter, Kalkulacka, KamenNuzkyPapir, SpaceMarine.
  - [2026_MOA4](https://github.com/johanovsky/2026_MOA4), aplikace `KNPTS`:
    - `db.js` s IndexedDB (`KNPTSAppDB`, store `games`, `autoIncrement`, funkce `initDB`, `addGame`, `getAllGames` a `deleteAllGames` vystavené přes `window`);
    - `score.html` a `score.js` (výpis výsledků);
    - `sw.js` (cache `v3`).
  - V MOA4 jsou dále React PWA (Vite, React 19, vite-plugin-pwa, workbox).

  — [IT4B_IT/KNPTS/db.js](https://github.com/johanovsky/2026_MOA4/blob/main/IT4B_IT/KNPTS/db.js); [IT4A_PRM/React_Calculator/package.json](https://github.com/johanovsky/2026_MOA4/blob/main/IT4A_PRM/React_Calculator/package.json)
- Další MOA zdroje (2024/25): PWA příklady [bakajstep/MOA](https://github.com/bakajstep/MOA), [Cinkacka](https://github.com/bakajstep/Cinkacka) a [filmReview](https://github.com/bakajstep/filmReview) (localStorage) a [Karel-Johanovsky/PWA_Apps](https://github.com/Karel-Johanovsky/PWA_Apps) (HelloWorld PWA).
- **PVA, Johanovského skupiny (C#)**:
  - [2026_PVA3](https://github.com/johanovsky/2026_PVA3) (konzole):
    - `20260921_Soubory` (kopírování TXT po znacích přes StreamReader);
    - `20261005_SouboryKopirovani2` (kopírování po řádcích, StreamWriter, konce řádků);
    - `20261005_3Max` a `3Min` (3 největší/nejmenší čísla ze souboru);
    - `DesCisla_stat` (součet, počet, průměr, min a max desetinných čísel ze souboru);
    - `20261026_Studenti` (parsování `studenti.txt` se středníky, nejlepší průměr ve třídě IT1B);
    - `20261102_Vyhledavani` (naivní, bez zarážky, se zarážkou a binární vyhledávání s počítáním pokusů).

    — [20261102_Vyhledavani/Program.cs](https://github.com/johanovsky/2026_PVA3/blob/main/20261102_Vyhledavani/20261102_Vyhledavani/Program.cs)
  - [2026_PVA4](https://github.com/johanovsky/2026_PVA4) (ASP.NET WebForms):
    - `Formulare/Formular.html` (text, password, checkbox, radio, select) → `Zpracuj.aspx.cs` (čtení `Request.QueryString` a `Request.Form`);
    - `Funkce/Funkce.aspx.cs` (vyhledání hodnoty, quicksort s pivotem);
    - `Scripts/KvRce.aspx.cs` (kvadratická rovnice s náhodnými koeficienty, diskriminant, reálné i komplexní kořeny);
    - `Scripts/Deleni.aspx.cs` (postupné dělení);
    - `PodmACykly` a `Promenne`.

    — [Formulare/Zpracuj.aspx.cs](https://github.com/johanovsky/2026_PVA4/blob/main/IT4B_2026/IT4B_2026/Formulare/Zpracuj.aspx.cs)
- **PVA PHP/MySQL**: v učitelských GitHub repozitářích nic není. Johanovského PHP/SQL prezentace z roku 2013 existují jen ve studentské záloze [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI), složka `PVA/Prezentace od Karla` a `FINAL_PDF/APV_PVA/21–26`: MySQL DDL, DML a SQL, PHP formuláře, cookies a sessions, propojení s DB. — [Ash258/SSPTAJI tree](https://github.com/Ash258/SSPTAJI/tree/master)
- **IAP (JavaFX)**: žádný repozitář od učitelů školy nenalezen.
- **APV**: žádný git repozitář. Výuková videa k MS Access (kardinality 1:N a M:N, návrhové zobrazení) jsou podle studentových poznámek sdílena přes školní SharePoint/OneDrive vyučujícího (`ssptaji-my.sharepoint.com/personal/kadlec_prumyslovkajihlava_cz/...`). — lokální zdroj: `/home/formijan/Documents/csCookbook/apv/my-work/access/access-kardinality/zadani-linky.txt`

### Inferences
- Pro maturitu z MOA je `KNPTS` nejlepší vzorové řešení CRUD nad IndexedDB v PWA. Struktura `index.html`, `db.js`, `score.html`, `sw.js` a `manifest.json` odpovídá typické praktické úloze.
- PVA3 (C#) je obsahově vlastně algoritmizace se soubory a vyhledáváním. Hodí se jako kontrolní reference k PRM maturitním tématům (čtení a zápis TXT, vyhledávání), jen v jiném jazyce. PVA4 je ASP.NET obdoba PHP formulářů bez DB.
- PHP materiály, které má student v `prm-pva/php/zajic/` („PHP - IT4A Java“), pocházejí z jiného zdroje (jiná skupina nebo vyučující) než Johanovského C# PVA. Maturitní PVA v PHP tedy nejspíš učí jiný vyučující bez veřejného gitu. Jde jen o odhad podle názvu složky.

### Gaps
- Na GitHubu jsem nenašel nic k IAP/JavaFX, APV/VBA/Access ani k maturitním PRM algoritmům (grafy, numerické metody, šifry). Pravděpodobně se distribuují přes Teams, SharePoint nebo Moodle (`moodle.ssptaji.cz`), které nejsou veřejné.
- PRM3 je teprve v polovině 3. ročníku. Pokročilá témata mohou přibýt během roku (nebo v PRM4), zatím ale nejsou veřejná.

## 3. Obsahují repozitáře explicitní maturitní materiály (zadání, vzorová řešení, kritéria)?

### Takeaway
**Ne.** Učitelské repozitáře (`johanovsky/*`, `Karel-Johanovsky/*`, `bakajstep/*`) neobsahují žádná maturitní zadání, vzorová řešení ani hodnotící kritéria. Jsou to jen kódy z hodin. Explicitní maturitní obsah mají jen studentské repozitáře: `Ash258/SSPTAJI` (2016) a `RohacekD/DMP` (2014). Exam-like („opakování“, „Test1“) je studentská kopie `leixnermarek/MOA_johanovsky`.

### Cited Findings
- Hledání v cestách všech pěti stromů `johanovsky/2026_*` na `zadani|maturit|test|pisemk|opakov|ukol|uloha` našlo jen soubory `test.txt` (obsah „pokus“) a ruční testovací třídy `*Test.java` v PRM3. — [2026_MOA4/test.txt](https://github.com/johanovsky/2026_MOA4/blob/main/test.txt); [2026_PRM3](https://github.com/johanovsky/2026_PRM3/tree/main)
- Potvrzení známého zdroje [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI): „Backup of files for "maturity" 2016“, Java, ~340 MB, poslední push 2017-12-26. Obsahuje `FINAL_PDF/PRAKTICKÁ/` s ukázkami praktické maturity:
  - `PVA/10b/Q_1–Q_5.sql` a `SQL_dotazy.txt`;
  - `PVA/15b/` s PHP úlohami: `Automat_VraceniPenez.php`, `Cif_soucet.php`, `Collatz.php`, `EratosthenovoSito.php`, `Euklides.php`, `Co_se_muze_objevit_v_15.php`.

  Dále obsahuje `PVA/Prezentace od Karla`. — [Ash258/SSPTAJI – FINAL_PDF/PRAKTICKÁ](https://github.com/Ash258/SSPTAJI/tree/master/FINAL_PDF/PRAKTICK%C3%81)
- Potvrzení známého zdroje [RohacekD/DMP](https://github.com/RohacekD/DMP): „Dlouhodobá maturitní práce pro SPS Jihlava“, TeX, 2014-04-30. — [GitHub API repos/RohacekD/DMP](https://api.github.com/repos/RohacekD/DMP)
- Studentský repozitář [leixnermarek/MOA_johanovsky](https://github.com/leixnermarek/MOA_johanovsky) (vytvořen 2026-12-09) obsahuje ve složce `normal/`:
  - `KNPTS_ucitel` (kopie učitelovy verze s db.js);
  - `KNPTS_opakovani` (opakování);
  - `Kamen_nuzky_papir`;
  - `test1` a `Test1_roblox_Leixner` (+ .zip), tj. PWA s `db.js`, `favorites.html`/`favorites.js` a `sw.js`. Vypadá jako písemný test „PWA s databází + oblíbené“.

  — [leixnermarek/MOA_johanovsky/normal](https://github.com/leixnermarek/MOA_johanovsky/tree/main/normal)

### Inferences
- Formát testu z MOA (2026/27) zřejmě je: „PWA nad IndexedDB s hlavní stránkou a druhou stránkou (oblíbené / skóre)“. KNPTS (`index` + `score`) je k tomu nejbližší učitelské vzorové řešení.
- Pro skutečná maturitní zadání (praktická zkouška, profilová ústní) je na veřejném gitu dál nejlepším zdrojem `Ash258/SSPTAJI` (2016). Je ale 10 let starý a z doby SŠPTA.

### Gaps
- Zadání samotného MOA testu („roblox“) ani hodnotící kritéria nejsou v žádném nalezeném repozitáři jako text. Jsou tam jen řešení.
- Aktuální (2026/27) maturitní zadání nebo kritéria od učitelů na GitHubu/GitLabu nejsou.

## 4. Konkrétní složky a soubory relevantní jako zadání nebo vzorová řešení (+ co bylo staženo)

### Takeaway
Nejcennější soubory jsou:
- `2026_MOA4/*/KNPTS/` (PWA + IndexedDB);
- `2026_PVA3/20261102_Vyhledavani`, `20261026_Studenti`, `DesCisla_stat` (soubory + vyhledávání);
- `2026_PVA4/.../Formulare`, `Funkce`, `Scripts/KvRce` (formuláře, quicksort, kvadratická rovnice);
- celá `2026_PRM3` (OOP + výjimky).

PVA3/PVA4 a malé MOA příklady (bakajstep, Karel-Johanovsky) jsem stáhl. MOA3, MOA4 a PRM3 už má csCookbook jako submoduly.

### Cited Findings
- **2026_MOA4**, vzorové řešení PWA s DB, třikrát pro skupiny `IT4A_EPO`, `IT4A_PRM` a `IT4B_IT`. V `KNPTS/` jsou soubory `db.js`, `index.html`, `index.js`, `manifest.json`, `score.html`, `score.js`, `style.css`, `sw.js`. Dále obsahuje `React_Counter/`, `React_Calculator/` a `React_Hello(World)/` (src/App.jsx, PWABadge.jsx, vite.config.js, pwa-assets.config.js). — [2026_MOA4/IT4B_IT/KNPTS](https://github.com/johanovsky/2026_MOA4/tree/main/IT4B_IT/KNPTS)
- **2026_MOA3**: `IT3{A,B}_{EPO,PRM}/{HelloWorld,Counter,Kalkulacka,KamenNuzkyPapir,SpaceMarine}/`, vždy index.html, index.js, manifest.json, style.css a sw.js. SpaceMarine má navíc Shooting.gif. — [2026_MOA3/IT3A_PRM](https://github.com/johanovsky/2026_MOA3/tree/main/IT3A_PRM)
- **2026_PRM3**:
  - `prvniHodina/SudaLicha.java`;
  - `tridy/Student.java` + `TestStudent.java`;
  - `koule/Koule.java` + `TestKoule.java`;
  - `vyjimky/Vyjimky1–7.java`;
  - `dedicnost/Soldier.java`, `Shooter.java`, `TestSoldier.java`;
  - `pokemon/Pokemon.java`, `Pikachu.java`, `Raichu.java`, `Arena.java`, `Arena2.java`, `PokemonTest.java`;
  - `beasts/EmberDragon.java` + `EmberDragonTest.java`.

  — [2026_PRM3](https://github.com/johanovsky/2026_PRM3/tree/main)
- **2026_PVA3**: `20260921_Soubory`, `20261005_3Max`, `20261005_SouboryKopirovani2`, `20261026_Studenti`, `20261102_Vyhledavani`, `3Min`, `DesCisla_stat` a `IT3A_EPO`, vždy `<projekt>/<projekt>/Program.cs`. Cesty k souborům jsou natvrdo `C:\Users\johanovsky\Desktop\*.txt`. — [2026_PVA3](https://github.com/johanovsky/2026_PVA3/tree/main)
- **2026_PVA4**: v `IT4B_2026/IT4B_2026/` jsou `Formulare/` (Formular.html, Zpracuj.aspx[.cs]), `Formulare2/` (Formular2.aspx, KvRce.aspx), `Funkce/`, `HelloWorld/`, `PodmACykly/`, `Promenne/` a `Scripts/` (Deleni.aspx, KvRce.aspx). — [2026_PVA4/IT4B_2026/IT4B_2026](https://github.com/johanovsky/2026_PVA4/tree/main/IT4B_2026/IT4B_2026)

**Staženo do `/home/formijan/Documents/csCookbook/maturita/z-internetu/stazene/`** (jen textové zdrojáky, nic nebylo spouštěno ani buildováno):
- `PVA/2026_PVA3/`: 8× `Program.cs` + `test.txt`. Zdroj: [johanovsky/2026_PVA3](https://github.com/johanovsky/2026_PVA3)
- `PVA/2026_PVA4/`: `.aspx`, `.aspx.cs` a `.html` ze složek Formulare, Formulare2, Funkce, HelloWorld, PodmACykly, Promenne a Scripts (bez `*.designer.cs` a AssemblyInfo). Zdroj: [johanovsky/2026_PVA4](https://github.com/johanovsky/2026_PVA4)
- `MOA/PWA_Apps/HelloWorld/`: 6 souborů. Zdroj: [Karel-Johanovsky/PWA_Apps](https://github.com/Karel-Johanovsky/PWA_Apps)
- `MOA/MOA/`: bakajstep, 6 souborů. Zdroj: [bakajstep/MOA](https://github.com/bakajstep/MOA)
- `MOA/Cinkacka/`: 5 souborů. Zdroj: [bakajstep/Cinkacka](https://github.com/bakajstep/Cinkacka)
- `MOA/filmReview/`: 5 souborů. Zdroj: [bakajstep/filmReview](https://github.com/bakajstep/filmReview)
- **Nestaženo** (už v csCookbook jako git submoduly forků, viz `.gitmodules`): `2026_MOA3` a `2026_MOA4` → `moa/johanovsky/`, `2026_PRM3` → `prm-pva/java/johanovsky/`. Synchronizuje je denní workflow `.github/workflows/sync-johanovsky-forks.yml`. — lokální zdroj: `/home/formijan/Documents/csCookbook/.gitmodules`

### Inferences
- Stažené PVA3/PVA4 soubory doplňují submoduly o dva Johanovského repozitáře, které v csCookbooku chyběly. Pokud se mají průběžně aktualizovat, stojí za to přidat i `2026_PVA3` a `2026_PVA4` do sync workflow.

### Gaps
- `Ash258/SSPTAJI` je velký (~340 MB). Podle zadání jsem ho nestahoval, jen odkazuji na složky `FINAL_PDF/PRAKTICKÁ` a `PVA/Prezentace od Karla`.
