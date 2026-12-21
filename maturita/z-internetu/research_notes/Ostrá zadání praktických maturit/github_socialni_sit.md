# Ostrá zadání praktických maturit: průchod sociálním grafem GitHubu kolem SPŠ Jihlava (SSPTAJI)

Stav k 2026-12-09. Cíl: najít další **skutečná** zadání (nebo řešení) praktické maturity z IT oboru SPŠ Jihlava / SŠPTA Jihlava. Hledal jsem přes followery, following, forky, contributory a autory PR/issues kolem známých školních účtů. Repozitář Ash258/SSPTAJI těží jiný agent, tady sloužil jen jako zdroj jmen a vazeb.

## Výsledek v kostce

- **Nové ostré zadání jsem nenašel.** Žádný z 250+ prověřených účtů nemá veřejný repozitář se zadáním nebo řešením praktické maturity z SPŠ Jihlava. Jediný veřejný zdroj zůstává [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI) (2016).
- **Nic jsem nestahoval.** Do `ostre-zadani/` nepřibyl žádný soubor.
- **„Aisik“ je identifikovaný.** Jde o spolužáka Pavla Eise, GitHub [Aisik00](https://github.com/Aisik00) (jméno „Pavel Eis“, účet z 2018). Má jen 2 forky cizích projektů, žádný maturitní obsah.
  - Doklad: v `PRAKTICKÁ/PVA/15b/PVA 02_15B Odpory/VerzeAisik/Prumer.php` je komentář „nejspíše Líby nebo Aisik“ a v `PRM/Chess/Aisik/*.java` je `@author Pavlos`.
- **Identifikoval jsem část třídy IT4A (maturita 2016).** Jména jsem vzal z rozpisu ústních zkoušek [`FINAL_PDF/OSTATNÍ/Rozpis_4ITA.pdf`](https://github.com/Ash258/SSPTAJI/blob/master/FINAL_PDF/OSTATN%C3%8D/Rozpis_4ITA.pdf) a dohledal přes GitHub user search. Nikdo z nalezených nemá veřejné maturitní materiály (podrobně v sekci 3).
- **Aktuální studenti (followeři učitelů, ročníky 2024–2027) mají veřejně jen běžnou výuku** (MOA/JS, PVA C#, EPO Arduino). Maturitní obsah u nich není.

## 1. Metoda a omezení API

- Používal jsem `gh api` core endpointy:
  - `users/<u>/followers`, `users/<u>/following`, `users/<u>/repos`, `users/<u>/gists`
  - `repos/O/R/forks`, `repos/O/R/contributors`, `repos/O/R/pulls?state=all`, `repos/O/R/issues?state=all`
  - `repos/O/R/git/trees/HEAD?recursive=1`
- Navíc jsem použil GraphQL `search` (USER/REPOSITORY), protože nečerpá sdílenou REST search kvótu.
- REST search jsem volal jen 6× (code search).
- **Stargazers:** `repos/O/R/stargazers` vrací pro všechny repozitáře HTTP 404 a GraphQL vrací prázdný seznam, i když počítadlo hvězd je nenulové (např. SSPTAJI = 2). Hvězdáře proto nejde zjistit. Watcher jsem z GraphQL dostal jediného: `Ashwel` sleduje RohacekD/DMP.
- **Code search neindexuje Ash258/SSPTAJI.** Dotazy `192.168.221 repo:Ash258/SSPTAJI` i `maturita repo:Ash258/SSPTAJI` vrátily 0 výsledků. Staré neaktivní repozitáře v code search nejsou, takže fingerprint `192.168.221.4/maturita20xx/PVA_..` přes code search najít nejde.
  - Dotaz `"192.168.221.4/maturita"` vrátil 0, `192.168.221.4 maturita` 0, `"maturita2016" PVA` 0.
  - Samotné `"192.168.221.4"` vrátilo 285 nesouvisejících zásahů.
- Repozitář uživatele a jeho účet jsem ze všech výsledků vyřadil (objevil se mezi forkery johanovsky/2026_MOA3/MOA4/PRM3 a mezi followery johanovsky).

## 2. Seedy: profily a vazby

| Seed | Profil | Followers / following | Repozitáře | Verdikt |
|---|---|---|---|---|
| [Ash258](https://github.com/Ash258) | Jakub Čábera, Brno | 103 / 3 (safetica, shovel-org, Smatlactvo) | 27 (Shovel/Scoop, VUTFIT, SSPTAJI) | Followeři jsou téměř výhradně uživatelé Shovel/Scoop z celého světa a lidé z VUT FIT. Spolužáci mezi nimi nejsou. |
| [Smatlactvo](https://github.com/Smatlactvo) | org „Šmatláctvo“, 2022 | 0 veřejných členů | 0 | Prázdné |
| [Ash258/VUTFIT](https://github.com/Ash258/VUTFIT) forkeři | DonRobertoBB, JirkaPodrazil, SIsak18, nod3zer0, Adsjnfik, denny101603 | – | jen projekty VUT FIT | Nesouvisí se SSPTAJI. [nod3zer0/LogicSimulator](https://github.com/nod3zer0/LogicSimulator) je „my Maturita project“ (2020, René Češka, Brno), škola neuvedena, žádná vazba na Jihlavu. |
| [RohacekD](https://github.com/RohacekD) | Dominik Roháček | 9 / 8 | 24 | [RohacekD/school](https://github.com/RohacekD/school) (2014) obsahuje jen `ES/index.php` (cache + Eratosthenovo síto, školní úloha). Maturitní zadání to není. Síť tvoří kolegové z MFF/MU (tomasiser, adam-sporka, daliborjelinek, tremors0, kzaklova, 1-John, bakajvo…), žádný z nich nemá maturitní repozitář. `Ashwel` (watcher DMP) má 0 repozitářů. |
| [johanovsky](https://github.com/johanovsky) | učitel | 19 / 0 | 5 (2026_*) | Forky má jen uživatelův účet a [9551-Dev](https://github.com/9551-Dev). PR existuje jediný (9551-Dev, #1 „bugfixes and cleanliness“ v 2026_MOA4). Issues nejsou. |
| [Karel-Johanovsky](https://github.com/Karel-Johanovsky) | učitel | 0 / 0 | PWA_Apps (JS, ignorováno) | – |
| [bakajstep](https://github.com/bakajstep) | Štěpán Bakaj, absolvent VUT FIT, učí MOA | 14 / 11 | 27 | Síť je VUT FIT/Red Hat kohorta 2020 (adamkankovsky, svobodovaLucie, paetricc, vaceksimon, davidchocholaty, jakubKuznik, TonyPham9, mtichavsky, avitova…). Repozitáře ze střední školy nikdo z nich nemá. Contributory jsou [adamkankovsky](https://github.com/adamkankovsky) (filmReview) a MudrakIvan (ThirstQuest, VUT). |
| [1ITA-ssptaji](https://github.com/1ITA-ssptaji) | org „2ITA SPŠ Jihlava“, 2026-06-02 | 0 veřejných členů | jen `.github` (contributor jonashubeny) | Jen aktuální třída |
| [leixnermarek](https://github.com/leixnermarek) | účet z 2026-12-09 | 1 (sKubes-hub) / 0 | MOA_johanovsky (MOA, ignorováno) | – |

## 3. Třída IT4A, maturita 2016: identity podle rozpisu zkoušek

Zdroj jmen: [Rozpis_4ITA.pdf](https://github.com/Ash258/SSPTAJI/blob/master/FINAL_PDF/OSTATN%C3%8D/Rozpis_4ITA.pdf). V rozpisu je 32 jmen a předměty ČJL, PrgT, SPPC, ANJ. Datum v hlavičce je „30.5.2015“, ale repozitář je „maturity 2016“.

Další přezdívky z `@author` v souborech praktické části: „Pavlos“, „Aisik“, „Líby“, „Ondry/Ondra“, „Jonyberry“, „Tomas Vondracek“, „Jan Bártl“.

| Jméno | GitHub | Jistota | Obsah |
|---|---|---|---|
| Pavel Eis („Aisik“, „Pavlos“) | [Aisik00](https://github.com/Aisik00) | vysoká (shoda jména i přezdívky) | 2 forky (article-resources, misp-objects). Nic maturitního. |
| Jan „Honza“ Bártl („Jonyberry“) | [Jonyberry](https://github.com/Jonyberry) | vysoká (přezdívka v `<!-- Created by: Jonyberry -->` v PVA 15b řešeních, profil „Honza Bártl“, účet z 2016-03) | 1 repozitář `whatTodo` (2018). Nic maturitního. |
| Michal Tichý | [MichalTichy](https://github.com/MichalTichy) | střední (jméno; VUT FIT od 2016; repozitáře od 01/2016) | [aGrader](https://github.com/MichalTichy/aGrader) (02–03/2016, „Automatically grading of programming assignments“, C# WinForms, podpora C a Java). Časově odpovídá maturitnímu roku, mohla by to být jeho DMP, ale není to ověřené. Obsahuje jen kód, žádná zadání. |
| Tomáš Vondráček | [Vondry](https://github.com/Vondry) (Brno, 2017) nebo [TomVondracek](https://github.com/TomVondracek) | nízká | Nic maturitního |
| Tomáš Chocholatý | [xchoch07](https://github.com/xchoch07) (login VUT FIT) | střední | Jen forky (CSSBox, VUT-FIT) |
| Tomáš Vostřejž | [xvostr08](https://github.com/xvostr08) (login VUT FIT) | střední | 0 repozitářů |
| Tomáš Líbal („Líby“) | [whirduster](https://github.com/whirduster) | střední | 1 fork (darknet) |
| Vojtěch Bargl | [vbargl](https://github.com/vbargl) | nízká–střední | Nix/Terraform, nic maturitního |
| Matěj Prášek | [MatejPrasek](https://github.com/MatejPrasek) (Kodaň) | nízká–střední | VUT projekty, bakalářka. Nic maturitního. |
| Adam Punčochář | [FeelsDeadMan](https://github.com/FeelsDeadMan) | nízká | Nic maturitního |
| Michal Vlček | [MichalVlcek](https://github.com/MichalVlcek) | nízká | Nic maturitního |
| Jan Petrák | [DBHoPe](https://github.com/DBHoPe) | nízká | 0 repozitářů |

Na GitHubu jsem nenašel zbylých 20 jmen. Hledal jsem s diakritikou i bez ní: Trifanov, Krčál, Havránek, Parma, Zajíc, Smrčka, Makovička, Kubů, Kozina, Fic, Vítek, Ondrák, Klapal, Majdič, Zemek, Zabloudil, Krátký (jen nesouvisející `hm-konto-k`), Halama, Hubert, Novák (příliš mnoho shod).

Gisty jsem prošel u všech identifikovaných spolužáků. Jsou prázdné.

## 4. Aktuální a nedávní studenti (followeři johanovsky / bakajstep a jejich síť)

Prošel jsem repozitáře všech uvedených účtů a jejich followerů a followingů, celkem ~200 účtů ve 2. skoku. Vyřadil jsem masové followery (SeshatCZ s 9853 following, NiwreK, kpopdev).

- **Ročník maturity 2026** (3ITA ve školním roce 2024/25, 4ITA v 2025/26):
  - [matejhovorka](https://github.com/matejhovorka) (repozitáře `PrumkaJihlava_3ITA_*` a `PrumkaJihlava_4ITA_*`)
  - [Backyss](https://github.com/Backyss), [St3pSister](https://github.com/St3pSister), [OleksSakhanskyi](https://github.com/OleksSakhanskyi), [KredencFerenc](https://github.com/KredencFerenc), [Krazazi](https://github.com/Krazazi)
  
  Mají jen MOA/JS úlohy z hodin u adamkankovsky (moa_first_js, kvadratické rovnice, Ohmův zákon, počasí, Cinkačka, převod kurzu). Maturitní obsah žádný. **Verdikt: nic.**
- [ClanyX](https://github.com/ClanyX) (Filip Šandera) uvádí v profilu „technical high school 2022→“, obor IT na průmyslovce, nyní FIT VUT. Sleduje bakajstep. Má [MaticePVA_homework](https://github.com/ClanyX/MaticePVA_homework) („Ukol do PVA“, C#, 2024), Sorting-Methods, FormWebApp (ASP.NET Core) a [GymRank](https://github.com/ClanyX/GymRank) (SvelteKit, 03–06/2026). GymRank může být jeho maturitní projekt, ale v repozitáři to nikde neuvádí. **Verdikt: žádné zadání praktické zkoušky. Škola je pravděpodobně SSPTAJI, ale neověřeno.**
- [9551-Dev](https://github.com/9551-Dev) (třída 3ITA 2025/26, tedy maturant 2027): [zapisy](https://github.com/9551-Dev/zapisy) jsou zápisky z 1. ročníku (2023/24: ČJL, dějepis, fyzika…). Žádná maturitní cesta. **Verdikt: nic.**
- Žádný maturitní obsah nemají ani tito:
  - [smoliicek](https://github.com/smoliicek) (Vít Smolík, Jihlava; ZPR-civilizace-projekt)
  - [jonashubeny](https://github.com/jonashubeny) (company „SSPTAJI“)
  - [Banderascz](https://github.com/Banderascz) (Zapisy_psane, už pokryto dřívějšími poznámkami: „Maturita – EPO“)
  - [matytyma](https://github.com/matytyma), [vlcak27](https://github.com/vlcak27), [ny-x86](https://github.com/ny-x86), [sKubes-hub](https://github.com/sKubes-hub)
  - [OndrejLudvik](https://github.com/OndrejLudvik), [SvobyTom](https://github.com/SvobyTom) (MOA/PVA z hodin)
  - [Vjatek](https://github.com/Vjatek) (APV, EPO, HW, MOA, PVA z hodin 2ITA, včetně „pisemna prace“ z EPO)
  - [LoseYourADC](https://github.com/LoseYourADC) (bio „střední Průmyslová škola Jihlava“, 0 repozitářů)
  - Rapro123, domikinHonsarek, Lip46, vojtiseek, fdzguizhgtfu
  - Bez veřejných repozitářů: AspertameWarrior, ErikSskolni, MichalHajek6, Mira-codes-dev, PasBury15, ProkesJakub, tobikherman
- [adamkankovsky](https://github.com/adamkankovsky): absolvent VUT FIT, podle demo repozitářů z roku 2024 vyučující MOA. Maturitní obsah nemá.
- Kohorta VUT FIT kolem bakajstep (davidchocholaty, paetricc, vaceksimon, svobodovaLucie, jakubKuznik, RadekSerejch, xkubaj03, honzavalusek, matusHubinsky…): nikdo nemá repozitáře ze střední školy. Vazba na SSPTAJI je jen nepřímá: seeder skupiny „SSPTAJI“ v [davidchocholaty/ucebni-karticky](https://github.com/davidchocholaty/ucebni-karticky), autoři davidchocholaty, paetricc a vaceksimon.

## 5. Uživatelé s lokací Jihlava (GraphQL `location:Jihlava`, 69 účtů)

Prošel jsem repozitáře všech 69 účtů. Maturitní repozitář ze SPŠ Jihlava nemá žádný. Většinou jde o VŠPJ, profesionály nebo hobby projekty.

Zmínky:
- [HurikanJM](https://github.com/HurikanJM) (Jakub „Hurikan“ Mrázek, Jihlava) je druhý účet [MrazekJakub](https://github.com/MrazekJakub). Forkuje jeho KalkulackaJavaFX, TimerJavaFX a ResservationDB. Jde o SČMSD Humpolec, tedy už dříve vyřazený falešný pozitiv [MrazekJakub/Maturita](https://github.com/MrazekJakub/Maturita). **Není SPŠ Jihlava.**
- [Mves72](https://github.com/Mves72) (2014–2016, Arduino, „naplneni“): nic maturitního.

## 6. Falešně pozitivní nálezy (jiné školy)

- [0xaa55h/maturita-formalita](https://github.com/0xaa55h/maturita-formalita): Jan Prokůpek, „Secondary Technical High School **Třebíč**“. Rozbory četby a `others/pos-packet-tracer.typ`. Jiná škola.
- [Kolombooo/Maturita2024](https://github.com/Kolombooo/Maturita2024): Jonáš Holub, Praha, „IVT MG“ (gymnázium). Jiná škola.
- [Matav5](https://github.com/Matav5) (repozitáře `4ITAsk1PVA23`, `3ITAPVA23`, `2ITCPVA23`, WEA) a [vratislavino](https://github.com/vratislavino) (`Opakovani_4ITA`, `Minigames_4ITA` „Maturita4fun“): stejné značení tříd a předmět PVA, ale podle „StribrnikyGameJam23“ a UJEP předmětů jde o školu v **Ústí nad Labem**. Jiná škola.
- [RadekPelikan](https://github.com/RadekPelikan) (`cSharpSPSMB`, `Final-school-project`): SPŠ Mladá Boleslav. Jiná škola.
- [nod3zer0/LogicSimulator](https://github.com/nod3zer0/LogicSimulator): maturitní projekt 2020 neznámé školy (Brno). Bez vazby na Jihlavu.

## 7. Nematuritní, ale maturitně příbuzný materiál (jen odkazy, nestahováno)

- [MichalTichy/aGrader](https://github.com/MichalTichy/aGrader) (2016): možná DMP spolužáka z IT4A 2016. Jen kód, bez zadání.
- [RohacekD/DMP](https://github.com/RohacekD/DMP) (2014) a [RohacekD/school](https://github.com/RohacekD/school) (2014, jedna PHP školní úloha): už známé.
- [ClanyX/GymRank](https://github.com/ClanyX/GymRank) (2026): možná maturitní projekt, neověřeno.
- Materiál k maturitě 2027 jsem nenašel. Nic jsem tedy nemusel vynechat kvůli pravidlu „jen minulé zkoušky“.

## 8. Stažené soubory

Žádné. Žádný nový účet neobsahuje zadání ani řešení praktické maturity. Pro identifikaci spolužáků jsem si jen dočasně do scratchpadu stáhl `Rozpis_4ITA.pdf` (PDF, převedeno přes `pdftotext`) a přečetl hlavičky `@author` ve zdrojácích praktické části Ash258/SSPTAJI přes raw.githubusercontent.com. Nic jsem nespouštěl.

## 9. Mezery a další možné kroky

- Hvězdáři repozitářů Ash258/SSPTAJI a RohacekD/DMP nejsou přes API vidět (HTTP 404 / prázdný GraphQL). Pokud budou někdy viditelní, stojí za kontrolu.
- Spolužáky RohacekD (2014) ani ročníky 2017–2025 nejde podle jmen dohledat, protože pro ně nemám seznam tříd. Pro starší ročníky je jediná cesta jmenný seznam třídy (např. z výroční zprávy školy nebo absolventských tabel) a pak GraphQL `fullname:"…"`.
- Code search neindexuje staré repozitáře, takže fingerprint `192.168.221.4/maturita20xx` může existovat v nenalezených starých repozitářích. Najít je jde jen procházením stromů známých účtů, a to jsem u všech výše uvedených udělal na úrovni názvů repozitářů.
