# Ostrá zadání praktické maturity SPŠ Jihlava (SŠPTA, SSPTAJI): hledání podle „otisků“ na GitHubu a GitLabu

Stav k 2026-12-09. Rozsah: jen materiály ze SPŠ Jihlava / SŠPTA Jihlava, obor IT, roky 2010–2026.

Zdroj otisků je https://github.com/Ash258/SSPTAJI (maturita 2016). Ten repozitář zpracovává jiný agent, já ho používám jen jako zdroj otisků.

## Shrnutí

- **Ostré zadání ani jeho kopii jsem nenašel.** Do `ostre-zadani/` jsem proto nic neuložil.
- **Smazaný repozitář `maturita-ssptaji-2024`:** `blckmnt` a `emd4e` jsou tentýž účet (přejmenovaný). Repozitář je smazaný a na GitHubu po něm nezůstal žádný fork, kopie ani indexovaný commit. Obnovit ho jde jen přes Software Heritage nebo Wayback, to řeší jiný agent. Podrobnosti v sekci B.
- **Rokisek/Maturit-Bypass (maturita 2025):** jediný nový repozitář s praktickou maturitou z této školy. Obsahuje přípravné poznámky, ne zadání. Potvrzuje dvě věci:
  - PVA 2025 se psala v ASP.NET Web Forms (C#) nad MS SQL;
  - používalo se stejné učitelské schéma DB jako v roce 2016 (`uziv`/`uziv_login`/`uziv_heslo` + MD5, `puj_knihy_*`).
- **Enumerace školních e-mailů `L<rok><NNNN>@SSPTAJI.CZ`:** spolehlivě najde studentské GitHub účty, ale jen pro kohortu 2022 (maturita 2026). Ta commitovala ze školních PC až od září 2024 (MOA). Kohorty 2020 a 2021 (ID 0001–0150) a vzorky 2012–2019 nemají v indexu žádný commit. Nalezené účty obsahují jen cvičení z hodin, žádnou maturitu.

## Otisky (fingerprinty) školy

- **Učitelův server** `http://192.168.221.4/maturita201x/PVA_<body>_<nn>_<Název>/…`. Je vidět jen na screenshotech (adresní řádek prohlížeče), fulltextem se dohledat nedá.
- **Schéma DB z učitelových zadání 2016**, které se drží i v ASP.NET éře 2025:
  - `uziv` (`uziv_id`, `uziv_login`, `uziv_heslo` = MD5), testovací účty `uziv1..3`, hash `be747d173d5d70c84372229465bb9d3d`
  - Knihovna (DB `pujcovna`): `puj_knihy_*`, `puj_vypujcky`/`puj_vyp_*`
  - REZERVACE POKOJU: `hotel_pokoje_*`, `hotel_rezervace_*`
  - Rezervace sedadel: `kino_saly_*`, `kino_rezervace_kreslo`
  - Rezervace stanů: `stany_stany_*`, `stany_rezervace_*`
  - TELEFONNI SEZNAM: `telefony_domacnosti_*`, `telefony_firmy_*`
  - ESHOP a Aukce: `zbozi`, `zbozi_uziv`
- **E-maily v commitech:**
  - studenti `L<rok nástupu><4 číslice>@SSPTAJI.CZ`, např. `L20220038@SSPTAJI.CZ`
  - učitel `Karel@L-NB16.SSPTAJI.CZ`
  - Commit search umí jen přesnou shodu `author-email:`, takže jedinou cestou je enumerace ID.
- **Pomocné metody z ASP.NET šablony (2025):** `Security.PrihlaseniUzivatele`, `Security.JePrihlasen`, `Security.OdhlaseniUzivatele`.
- **Názvy tříd** `3ITA`, `4ITA`, `IT4B`. Pozor, totéž značení i předmět PVA používají i jiné školy, viz sekce „Jiné školy“.

## Omezení nástrojů

- **REST code search** (`search/code`) jede nad starým, neúplným indexem. Ash258/SSPTAJI v něm vůbec není (`repo:Ash258/SSPTAJI class` → 0, `HornerMoje` → 0). Starší repozitáře tak fulltextem nenajdu, prohledat jde jen novější nebo aktivní.
- **Sourcegraph.com** (`/.api/search/stream`) funguje bez přihlášení, ale indexuje jen populární repozitáře. Rokisek/Maturit-Bypass ani Ash258/SSPTAJI v něm nejsou („No repositories found“). Nepoužitelné.
- **GitLab** API `projects?search=` pro `ssptaji`, `sspta`, `maturita jihlava`, `pva maturita`, `prakticka maturita`, `spsji` → 0.
- **Rate limity:** search API (repo, commit, user) 30/min, code search 10/min. Token sdílím s dalšími agenty, takže opakovaně padal sekundární rate-limit.

## Kandidáti ze SPŠ Jihlava a verdikty

### A. Rokisek/Maturit-Bypass: maturita 2025, příprava, NE zadání
- URL: https://github.com/Rokisek/Maturit-Bypass. Obsidian vault Adama Rokose, 79 commitů (2024-08 až 2025-07-15), poslední commit „Final“.
- **Proč SPŠ Jihlava:**
  - používá učitelovo schéma `uziv_login`/`uziv_heslo` + MD5 a tabulky `puj_knihy_*` (Knihovna, stejné jako zadání 2016);
  - témata HW 1–8 se doslova shodují s Ash258 (HW 01–08), OPS a POS taky;
  - EPO (ATmega, PLC WAGO) se shoduje s „Maturita - EPO“ studenta SSPTAJI;
  - fork `SimonSob/Maturit-Bypass` (2025-11-27) patří potvrzenému studentovi SSPTAJI (`L20220051@SSPTAJI.CZ`).
- **Struktura (MATURITA OVERVIEW.md):**
  - „Programovací technologie“ = APV + Elektronické počítače (EPO) + Programming (PVA), každý s teorií i praktickou částí;
  - „Stavba a provoz PC“ = Hardware + Operační systémy + Počítačové sítě, jen teorie.
- **Praktická PVA** (`Programming/Praktická maturita/*.md`): úryvky C# ASP.NET Web Forms + ADO.NET (`SqlConnection`, `SqlCommand` s parametry):
  - `Security.PrihlaseniUzivatele` a `JePrihlasen` (session),
  - MD5 hash hesla,
  - plnění `asp:Table` z `puj_knihy` (název, autor, žánr, počet, sloupec „Musis se prihlasit“),
  - odkaz `RemoveFromCart.aspx?id=` („Odebrat z kosiku“),
  - `asp:Literal` s odkazy Kosik/Odhlas se/Prihlas se/Vytvor ucet,
  - T-SQL (CREATE, INSERT, SELECT, JOIN/GROUP BY, DATEADD/DATEDIFF),
  - soubory (StreamReader/Writer),
  - řadicí algoritmy.
  
  Z toho plyne, že se v roce 2025 trénovaly úlohy typu **Knihovna (výpůjčky)** a **E-shop (košík)** s přihlášením.
- **Praktická APV:** VBA v Accessu (slidery a barvy RGB, DoCmd.OpenForm/Close/Quit, kvadratická rovnice a komplexní kalkulačka, matice, typové konverze hex/oct/bin) a Excel (WORKDAY, DAYS, BUDHODNOTA, SOUČHODNOTA, POČET.OBDOBÍ, ÚROKOVÁ.MÍRA).
- **Praktická EPO:** 4×7 segmentovka, generování náhodných čísel, LCD, PLC, PWM, potenciometr, tlačítka.
- Obrázky (104) jsou ilustrace k teorii, ne screenshoty zadání.
- **Verdikt:** potvrzená škola i rok, ale **ostré zadání ani jeho přepis neobsahuje**, takže do `ostre-zadani/` nestaženo. Poznámky jsou jen dočasně v `/tmp/claude-1000/s/404285736895/scratchpad/dl/rokisek*`. Pokud by je uživatel chtěl, patří do `stazene/`, ne do `ostre-zadani/`.

### B. `blckmnt/maturita-ssptaji-2024` = `emd4e/maturita-ssptaji-2024` („My files for maturita finals“): smazáno
- `blckmnt` a `emd4e` jsou **tentýž účet** (GitHub user id 78271603):
  - gist https://gist.github.com/emd4e/1d7d731c324ca6737cee41f965d317fb je Keybase proof „I am blckmnt on github“;
  - v `emd4e/emd4e` jsou commity z roku 2021 s e-mailem `78271603+blckmnt@users.noreply.github.com` a z roku 2025 s `78271603+emd4e@users.noreply.github.com`.
- Profil https://github.com/emd4e: Martin Doucha, Czech Republic, „Student in the programming industry, currently learning Java“.
  - Dnes má jen `emd4e/emd4e` a `emd4e/emd4e-client-tweaks` (Minecraft mod, 2025-11).
  - Mezi hvězdičkami má **Ash258/SSPTAJI**.
- **Co jsem zkoušel:**
  - API: `repos/emd4e/maturita-ssptaji-2024` i `repos/blckmnt/maturita-ssptaji-2024` → 404, `users/blckmnt` → 404, `users/emd4e/events/public` → prázdné, gisty jen keybase.md.
  - Repo search `maturita-ssptaji`, `maturita ssptaji`, `maturita-ssptaji in:name`, `ssptaji-2024`, `"My files for maturita"` → 0. `maturita finals` a `maturita-2024 in:name` → jen cizí školy.
  - Code search `"maturita-ssptaji"`, `maturita-ssptaji-2024` → 0. `blckmnt` a `emd4e` → jen šum.
  - Commit search:
    - `author:emd4e`, `author-email:78271603+blckmnt@…`, `author-email:78271603+emd4e@…`, `author-email:martin.doucha@post.cz` → jen commity ve 2 dnešních repozitářích; commity smazaného repa index už nedrží;
    - `author-name:"Martin Doucha"` → jiný člověk.
  - Síť: jediný follower `Omelug` (VUT FIT), v jeho `NesnupejteDrozdi_MP` je jen README. `emd4e` nikoho nesleduje.
- **Verdikt:** na GitHubu kopie neexistuje. Další stopa je jen Software Heritage nebo Wayback (jiný agent).

### C. Kohorta 2022 (maturita 2026), účty z enumerace e-mailů: nic maturitního
- Hity `L20220031`–`L20220086` a `L20220125`–`126`. Jde o 2 třídy IT, MOA u Johanovského a u Bakaje, cvičení 2024/25.
- Účty: Backyss, St3pSister, KredencFerenc, Hejmoretady, hovorak8 = matejhovorka, PavelBernard, DavidSkibidi, MikesJan06, l20220047, SimonSob, OndraSenekl, lolmaner62, RFKRV, tomasVanek3, bumbalekj, havel2013, samueljansa2002, lekonad, Miksi-M, hoik1, TomasNovicky, L20220084, daevideeek, Lo4liez, OleksSakhanskyi.
- Prošel jsem všech zhruba 230 jejich repozitářů. Jsou to jen JS/React/PWA cvičení (kvadratické rovnice, počasí, převod kurzu, Ohmův zákon, Cinkačka, Tvůrce příběhů, React Camera, …).
- `matejhovorka/PrumkaJihlava_4ITA_Karak` a `havel2013/Karak` (duben až květen 2026) jsou projekt MOA (React PWA, desková hra Karak), ne zadání PVA/PRM/APV/IAP.
- Jediný „maturitní“ obsah je fork `SimonSob/Maturit-Bypass` (kopie A, beze změn).

### D. Další účty s vazbou na SSPTAJI, bez maturitního obsahu
- `davidchocholaty/ucebni-karticky`: seeder obsahuje skupinu „SSPTAJI – Střední škola technická, průmyslová a automobilní Jihlava“. Jde o projekt na VUT FIT, bez maturity.
- `Chaloupkaa/Chaloupkaa.github.io`: SSPTAJI v patičce webu. Účet sleduje Rokiska a Rokisek jeho, takže jde nejspíš o spolužáka z ročníku 2025. Nic maturitního.
- `STPN-JPG/STPN-JPG.github.io`: osobní web s odkazem na prumyslovkajihlava, nic maturitního.
- `Drakysak/Web-Application`: commity „ssptaji-formular“ (Node/EJS dotazník), nic maturitního.
- Síť kolem Rokiska (NovapCZE, ylxzf, dandaman753, rakos001, FAUXINO, Vezz69, semi-rotten-coyote, Kosik101cz, Tomphii, LukosNub): bez veřejných repozitářů nebo bez maturity. `Lex-ion` je z jiné školy, viz níže.
- Učitelé a jejich síť (`johanovsky`, `Karel-Johanovsky`, `bakajstep` + followers a forky, 34 účtů a 799 repozitářů): nic maturitního.

## Dotazy, které jsem zkoušel

### Code search (GitHub REST `search/code`)
| dotaz | výsledek |
|---|---|
| `"192.168.221.4"` | 285 hitů, všechno šum |
| `"192.168.221.4" maturita`, `"192.168.221.4" language:php`, `"192.168.221" maturita` | 0 |
| `"maturita2016"`, `"maturita2015"` | šum (italské datasety) |
| `ssptaji`, `SSPTAJI.CZ`, `prumyslovkajihlava` | seznamy domén a škol + účty v sekci D |
| `GeneratorZkouseniPRM`, `PrevodyGIFTGenerator`, `Cetnostznakudoxls`, `HornerMoje` | 0 |
| `chessPositions`, `Caesarova_sifra`, `Zasobnik_fronta`, `BinScit` | šum / jiné školy |
| `eshop_index.php`, `kino_index.php`, `filename:eshop_index.php`, `filename:kino_index.php` | 0 |
| `be747d173d5d70c84372229465bb9d3d`, `kino_rezervace_kreslo`, `hotel_rezervace_idPokoj`, `stany_stany_nazevVyletu`, `puj_vyp_idKniha`, `puj_vypujcky`, `telefony_domacnosti`, `telefony_firmy`, `kino_saly`, `kino_saly_program`, `hotel_pokoje`, `stany_rezervace`, `zbozi_uziv`, `zbozi_uziv id_uzivatele` | 0 |
| `uziv_login uziv_heslo`, `uziv_login`, `puj_knihy`, `puj_knihy_nazev` | **jen Rokisek/Maturit-Bypass** |
| `uziv_heslo`, `uziv_id`, `uziv1 uziv2 uziv3`, `from uziv where`, `SqlConnection uziv` | Rokisek/Maturit-Bypass, jinak cizí školy nebo šum |
| `PrihlaseniUzivatele`, `JePrihlasen`, `OdhlaseniUzivatele` | Rokisek/Maturit-Bypass, jinak cizí školy |
| `nazevVyletu pocetMist`, `"rezervace stanů"`, `idPokoj rezervace language:php`, `"telefonní seznam" firmy domacnosti`, `"PVA 25 b"`, `"praktická maturita" PVA`, `"praktická maturita" PRM` | 0 |
| `kreslo rezervace sal language:php`, `"Aukční portál" language:php`, `"rezervace učeben"`, `"přihlašování na zkoušky"`, `PVA 25b`, `PVA 15b`, `APV 25b`, `PRM 25b`, `IAP 15b` | šum |
| `filename:chessPositions.txt`, `filename:SQL_dotazy.txt`, `filename:Co_se_muze_objevit_v_15.php`, `filename:Automat_VraceniPenez.php`, `filename:pujcovna.sql`, `filename:stany.sql`, `filename:telefony.sql uziv`, `filename:kino.sql kino_saly`, `filename:aukce.sql uziv`, `filename:hotel.sql hotel_pokoje` | 0 nebo cizí šum |
| `"maturita-ssptaji"`, `maturita-ssptaji-2024`, `blckmnt`, `emd4e` | 0 / šum |

### Sourcegraph
- `uziv_login`, `uziv_heslo`, `HornerMoje` (+ `archived:yes fork:yes`) → 0.
- `repo:^github\.com/Ash258/SSPTAJI$`, `repo:^github\.com/Rokisek/Maturit-Bypass$` → „No repositories found“.

### Repo search (GitHub `search/repositories`)
- **0 výsledků:**
  - `jihlava maturita`, `spsjihlava`, `jihlava in:readme maturita`
  - `"SPŠ Jihlava" in:readme`, `"SPS Jihlava" in:readme`, `"průmyslová škola Jihlava" in:readme`, `"prumyslovka jihlava" in:readme`, `"Průmyslovka Jihlava" in:readme,description`
  - `"SŠPTA"`, `"SSPTA Jihlava"`
  - `maturita prm`, `maturita apv`, `maturita aspx`, `maturita webforms`, `maturita epo`, `maturita wago`
  - `backup maturita`, `maturita zaloha`, `maturita 2016 php`
  - `rezervace stanu`, `rezervace sedadel`, `komplexni cisla php`, `odpory php`, `dokonala cisla`
  - `maturita-ssptaji`, `maturita ssptaji`, `maturita-ssptaji in:name`, `ssptaji-2024`, `"My files for maturita"`
- **Výsledky jen ze SPŠ Jihlava:**
  - `ssptaji` → Ash258/SSPTAJI, `bakajstep/MOA` (učitel)
  - `PrumkaJihlava`, `prumka jihlava` → `matejhovorka/*` (cvičení, sekce C)
  - `sps jihlava` → `RohacekD/DMP` (DMP 2014)
- **Bez nálezu z Jihlavy:** `sspta`, `jihlava in:description`, `maturita pva`, `prakticka maturita`, `praktická maturita`, `maturita asp.net`, `maturita obsidian`, `maturitni otazky IT`, `4ITA`, `4ITB`, `IT4A`, `IT4B`, `3ITA`, `3ITB`, `maturity 2016`, `maturita 2016` až `maturita 2019`, `maturita2016`, `maturita2017`, `maturita php mysql`, `topic:maturita`, `telefonni seznam`, `aukcni portal`, `rezervace uceben`, `prihlasovani na zkousky`, `rezervace pokoju`, `maturita finals`, `maturita-2024 in:name`

### User search
- `location:Jihlava` → 69 uživatelů s 310 repozitáři, nic ze SPŠ.
- `ssptaji`, `ssptaji in:login`, `ssptaji type:org`, `spsjihlava in:login`, `ITA-ssptaji`, `ITB-ssptaji` → 0.
- `jihlava type:org`, `SPŠ Jihlava` → `1ITA-ssptaji` (jen profil).
- `sspta`, `spsji`, `prumka in:login`, `prumyslovka jihlava` → nesouvisí.
- `l2022 in:login` až `l2018 in:login` → `l20220047`, `L20220084` (kohorta 2022), ostatní nesouvisí.
- `johanovsk`, `Johanovský in:name` → jen známé učitelské účty.

### Commit search
- `author-email:ssptaji.cz`, `committer-email:ssptaji.cz`, `author-email:SSPTAJI.CZ` → 0. Kvalifikátor vyžaduje přesný e-mail.
- `author-email:Karel@L-NB16.SSPTAJI.CZ` → `Karel-Johanovsky/PWA_Apps` (učitel).
- `author-email:L20220038@SSPTAJI.CZ` → 38 commitů. Na tomhle stojí enumerace v následující sekci.
- Volný text:
  - `ssptaji` → `Drakysak/Web-Application`
  - `SSPTAJI.CZ`, `prumyslovkajihlava` → rate-limit
  - `maturitni zadani`, `zadani maturita`, `ostra maturita`, `prakticka maturita php`, `maturita javafx`, `maturita jihlava` → nic z Jihlavy
- `author-name:Johanovsky`, `author-name:Johanovský` → jen `johanovsky/2026_*`.
- Dotazy kolem `emd4e`/`blckmnt` jsou v sekci B.

### Enumerace `author-email:L<rok><NNNN>@SSPTAJI.CZ` (commit search, přesná shoda)
| kohorta (nástup) | maturita | rozsah ID | hity |
|---|---|---|---|
| 2012–2016 | 2016–2020 | 0001–0008 (vzorek) | 0 |
| 2017, 2018 | 2021, 2022 | 0001–0008 (vzorek) | 0 |
| 2019 | 2023 | jen 0001–0010 (dál nedokončeno kvůli rate-limitu; vzhledem k nulám u 2020 a 2021 nízká priorita) | 0 |
| 2020 | 2024 (ročník emd4e) | 0001–0150 | 0 |
| 2021 | 2025 | 0001–0150 | 0 |
| 2022 | 2026 | 0001–0203 | 25 ID (0031–0086, 0125–0126), účty v sekci C |
| 2023 | 2027 | 0001–0008 (vzorek) | 0. Kohortu 2027 záměrně neprocházím (nadcházející maturita). |

Vysvětlení: učitel začal GitHub ve výuce používat až v září 2024 (`Karel-Johanovsky/PWA_Apps`, 2024-09-11). Starší kohorty proto ze školních PC na GitHub prakticky necommitovaly.

## Staženo

- Do `/home/formijan/Documents/csCookbook/maturita/z-internetu/ostre-zadani/` **nic**. Žádné potvrzené ostré zadání ze SPŠ Jihlava mimo Ash258/SSPTAJI (to řeší jiný agent) jsem nenašel.
- Pracovní kopie poznámek z Rokisek/Maturit-Bypass (nic nespuštěno): `/tmp/claude-1000/s/404285736895/scratchpad/dl/rokisek/`, `/tmp/claude-1000/s/404285736895/scratchpad/dl/rokisek_md/`.

## Nadcházející maturita 2027

Nic, co by vypadalo jako zadání pro rok 2027, jsem nenašel.

---

### Jiné školy (vyřazeno, jen pro úplnost, nic nestaženo)
SPŠ Trutnov (`mihaliksps`, `plechipt`, `souckovan23`), SPŠ Resslova Ústí n. L. (`vratislavino`, `doudik`, třídy 3ITA/4ITA s PVA), SSŠVT Praha (`Jbohacek`, `AndreasMerhaut`, `Lex-ion` – host `L211PCxx`), SČMSD Humpolec (`MrazekJakub`/`HurikanJM`, `Lynder063`), SPŠ Smíchov (`Omyxun`), OA Opava (`vojtechsilhanek`), UJEP (`pliskaj`), SPŠ Třebíč (`0xaa55h`), Mensa gymnázium (`hakenr`, `RiMiDo420`), Písek, Prosek, Ječná, SPŠ Spoje (`Shade-Highschool`), `GallaxyGS` (předměty wp4/wp5), `genderlessblobofclay`, `Ufon55`, `nikiini` a další.
