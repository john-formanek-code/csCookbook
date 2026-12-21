# Ash258/SSPTAJI: kompletní vytěžení zadání praktické maturity (SŠPTA Jihlava, IT, 2015/2016)

Stav k 9. 12. 2026. Zdroj: https://github.com/Ash258/SSPTAJI (autor Jakub Čábera, třída IT4A, maturita 2016; popis repa „Backup of files for "maturity" 2016“).
Výstup: `/home/formijan/Documents/csCookbook/maturita/z-internetu/ostre-zadani/<rok>/<PŘEDMĚT>/<NN_body_název>/` (zadání, `INFO.md`, `reseni/`, případně `podklad_*.sql`).

## 1. Repozitář a historie (co je v gitu)

- 1 větev (`master`, HEAD `6781b36817df1aee0f7d961eb8fc88384a8e341a`), žádné tagy, releases, PR, issues ani forky. Refs: jen `refs/heads/master`.
- **36 commitů**, všechny z 22.–26. 12. 2017. Každý commit jsem prošel přes `gh api repos/Ash258/SSPTAJI/commits/<sha>`. Je v nich **820× „added“, 3× „modified“** (README.md 2×, .gitignore 1×) a **0× removed/renamed**. Množina přidaných souborů se přesně shoduje se stromem HEAD.
  - **V historii nic smazaného ani skrytého není.** Repo je jednorázový upload zálohy, takže starší verze souborů neexistují.
- `.gitignore` vylučuje `.idea/` a dva velké PDF, které nikdy nebyly commitnuté: `FINAL_PDF/OSTATNÍ/ELM_protokoly_zapisky/ELM_Čislicové_generátory_a_dál.pdf` a `FINAL_PDF/OSTATNÍ/Scio - Jak na OSP.pdf`. V repu jsou jen jejich „liteVerze“. Zadání to nejsou.
- Relevantní commity:
  - `8d9a5d4` „Add PVA asignment“: `PRAKTICKÁ/PVA/Zadání/…`, všechny screenshoty zadání 2016 a složka ZADANI s 2015
  - `131c1b6` „Add 10 points PVA“: `PVA/10b`
  - `3dbeefd`, `7698349`, `35f3c87`, `eccb74e` „Add some PVA 15 points“: `PVA/15b`
  - `f5dd563`, `c5f2181`, `9fc0bbd`, `6781b36`: `PVA/25b`
  - `f12de23` „Add final PRM“, `3941ebc` „Add PRM source files“, `4d9bf6f` „Add java classes decompiled from JAR“: PRM
  - `a4e5b4a` „Add APV from C group“: `APV/Céčko`; `58e68e1` „Add APV“
  - `0305d71` „Add APV practival“: `OSTATNÍ/APV`, tedy Word/Excel 25b prepare

## 2. Rok a původ zadání PVA (klíčové zjištění)

- Učitel měl referenční aplikace na školním serveru `http://192.168.221.4/maturita<rok>/PVA_<body>_<NN>_<Název>/…`.
- **Sada 2015** (složka `PVA/Zadání/ZADANI/`) obsahuje celoobrazovkové screenshoty z Windows XP a Firefoxu, v adresním řádku je `maturita2015/`. Patří sem např. `maturita2015/PVA_15_01_Complex/complex.php`, `maturita2015/PVA_25_01_Eshop/eshop_index.php` a `maturita2015/PVA_25_09_Stany/stany_index.php`. Jde o BMP 1280×1024, které jsem lokálně převedl bezeztrátově na PNG.
- **Sada 2016** (složky `PVA/Zadání/PVA NN_xxB …`) jsou ořezané screenshoty autora (novější Firefox s AdBlockem), v adresním řádku je `maturita2016/`. Patří sem např. `maturita2016/PVA_25_01_Eshop/eshop_index.php`.
- **Obě sady obsahují stejných 12 úloh se stejným číslováním na serveru**:
  - 15b: 15_01 Complex, 15_02 Odpory, 15_03 Perfect
  - 25b: 25_01 Eshop, 25_02 Forum, 25_03 Učebny, 25_04 Zkoušky, 25_05 Telefony, 25_06 Hotel, 25_07 Kino, 25_08 Aukce, 25_09 Stany
  - Autor si úlohy přečísloval na „PVA 01–12“. V lokální struktuře používám **číslování podle serveru**.
  - Pool úloh PVA se tedy mezi lety 2015 a 2016 nezměnil. Jde o zveřejněnou sadu, ze které se losovalo nebo přidělovalo. Která konkrétní úloha padla komu, repo neříká.
- **PVA 10b** (`PVA/10b/zadani.jpg`): fotka **vytištěného ostrého zadání** „PVA 10b – SQL Dotazy nad DB Telefonní seznam“ (5 dotazů). Pod ním prosvítá list „…maturitní zkoušky… Programovací technologie… – A“. Je to jediná věc v repu, která je nepochybně papírové zadání z maturitního dne, rok 2016 (archiv autora).
- SQL dumpy u 25b úloh jsou z phpMyAdmin 3.3.3, stejné verze jako na učitelově serveru a v Server2GO. Data vygenerování: forum 6. 4. 2014, kino 2. 3. 2014, pujcovna (Knihovna) 25. 2. 2013, stany 21. 2. 2015, eshop/telefony/hotel 15. 4. 2015, aukce 11. 4. 2015, prezident 31. 3. 2016.
  - Nejspíš jde o podklady dodávané se zadáním: 10b zadání výslovně říká „Spolu se zadáním dostanete SQL script DB“.
  - Některé úlohy (Knihovna 2013, Forum a Kino 2014) tedy byly v poolu už dřív.
- `FINAL_PDF/OSTATNÍ/Terminy_2015_2016.xlsx` je rozpis termínů školního roku 2015/16 (podepsán ředitelem 15. 1. 2016). Uložená data jsou ze šablony posunutá o rok, ale svátek 28. 3. (Velikonoční pondělí 2016) je sedí.
  - **IT4B: „praktická zk. (Java)“ v týdnu od 11. 4. 2016**
  - **IT4A (třída autora): praktická zkouška v týdnu od 18. 4. 2016**
  - Ústní profilové zkoušky byly koncem května. IT4B tedy měla praktickou maturitu v Javě (PRM), IT4A v PVA/APV, což odpovídá obsahu repa: PVA a APV zadání, PRM jen cvičná řešení.
- `FINAL_PDF/OSTATNÍ/Rozpis_4ITA.pdf` je rozpis ústních zkoušek se jmény žáků. Nestaženo, neobsahuje zadání a jde o osobní údaje.

## 3. Seznam úloh podle roku a předmětu (lokální složky)

### 2015 / PVA (zdroj `PRAKTICKÁ/PVA/Zadání/ZADANI/`, server `maturita2015`)
Všechny jsou ze screenshotů referenční aplikace (Win XP), URL je vidět vždy.

| Složka | Úloha | URL na serveru | Obsah zadání |
|---|---|---|---|
| `01_15b_KomplexniCisla` | Převody komplexních čísel | `maturita2015/PVA_15_01_Complex/complex.php` | Radio volba převodu, algebraický (Re, Im) ↔ goniometrický (|z|, úhel) tvar, výsledek. 3 obrázky. |
| `02_15b_Odpory` | Výpočet odporů | `maturita2015/PVA_15_02_Odpory/odpory.php` | Počet odporů → vstupní pole, sériové/paralelní zapojení, celkový odpor. Přiložen `odpory_15b.php`: starší/ukázková implementace s jiným UI (nejisté, čí). |
| `03_15b_Perfect` | Abundantní, perfektní a deficientní čísla | `maturita2015/PVA_15_03_Perfect/perfect.php` | Horní mez + 3 checkboxy, výpis čísel každého zaškrtnutého typu. |
| `01_25b_Eshop` | Eshop | `…/PVA_25_01_Eshop/eshop_index.php` | Odhlášený pohled: zboží (Nazev, Kategorie, Cena) „musite se prihlasit“, login. |
| `02_25b_Forum` | Forum | `…/PVA_25_02_Forum/forum_index.php` | Příspěvky s odsazenými odpověďmi, login. |
| `03_25b_RezervaceUceben` | Rezervace učeben | `…/PVA_25_03_Ucebna/ucebna_index.php` | Učebny (vybavení, kapacita) × hodiny 8–16, „Obsazeno“, login. |
| `04_25b_PrihlasovaniNaZkousky` | Přihlašování na zkoušky | `…/PVA_25_04_Zkousky/zkousky_index.php` | Zkoušky (Předmět, Zkoušející, Volná místa), login. |
| `05_25b_TelefonniSeznam` | Telefonní seznam | `…/PVA_25_05_Telefony/telefony_index.php` | Tabulky Domácnosti a Firmy, odkaz Vyhledávání, login. |
| `06_25b_RezervacePokoju_Hotel` | Rezervace pokojů v hotelu | `…/PVA_25_06_Hotel/hotel_index.php` | Pokoje × Po–Ne, Volno/Obsazeno, login. |
| `07_25b_Kino_RezervaceSedadel` | Rezervace sedadel (kino) | `…/PVA_25_07_Kino/kino_index.php`, `kino_moje.php` | 4 sály s filmem a 10 sedadly, „Moje rezervace“ se Zrušit. `kino_moje.jpg` je učitelova stránka, ne žákova. |
| `08_25b_AukcniPortal` | Aukční portál | `…/PVA_25_08_Aukce/aukce_index.php` | Položky (název, popis, kategorie, počet, cena, uživatel), „Nikdo neprihazuje“. |
| `09_25b_RezervaceStanu` | Rezervace stanů | `…/PVA_25_09_Stany/stany_index.php` | Výlety, vlastník stanu, místa (login nebo „volno“). |

### 2016 / PVA (zdroj `PRAKTICKÁ/PVA/Zadání/PVA NN_…`, server `maturita2016`; řešení v `PVA/15b`, `PVA/25b`)
Screenshoty autora (2016) ukazují i přihlášené stavy a výsledky. URL je vidět jen u 15_01 Complex a 25_01 Eshop, u ostatních je screenshot oříznutý a rok se odvozuje od sady. Obsah a data se shodují s verzí 2015.

| Složka | Úloha | Co screenshoty navíc ukazují / požadavky | DB (z dumpu u řešení) | Řešení |
|---|---|---|---|---|
| `01_15b_KomplexniCisla` | Komplexní čísla | např. 23+312i → 312.847·(cos 85.784 + i sin 85.784), úhel ve stupních, 3 desetinná místa | – | ano |
| `02_15b_Odpory` | Odpory | max. 5 odporů. 10, 10, 10, 5, 5 → sériově 40, paralelně 1.4285714… | – | ano (+ alt. kopie) |
| `03_15b_Perfect` | Dokonalá čísla | pro mez 25 dává „Perfekni cisla: 6,“. Rozsah 2…mez včetně (žákovo řešení to má špatně) | – | ano |
| `01_25b_Eshop` | Eshop | přihlášený přidá množství „pridat do kosiku“, košík s „Celkem“ a „Odebrat z kosiku“. Červené poznámky „PRIHLASENY uziv1, uziv1“, „KOSIK“ | `uziv`, `zbozi`, `zbozi_uziv` | ano |
| `02_25b_Forum` | Forum | „Odpoved“, „Vlozit novy prispevek“ (Nazev, Text) | `uzivatele`, `zaznamy`, `reply` | ano |
| `03_25b_RezervaceUceben` | Rezervace učeben | Rezervovat / Zrušit (vlastní) / Obsazeno, stránka „Moje rezervace“ | odvozeno | **ne** |
| `04_25b_PrihlasovaniNaZkousky` | Přihlašování na zkoušky | Přihlásit (volná místa −1) / Odhlásit, „Moje zkousky“ se Zrušit | odvozeno | **ne** |
| `05_25b_TelefonniSeznam` | Telefonní seznam | po přihlášení upravit/smazat, „Novy zaznam“ (nejdřív volba Domácnost/Firma), veřejné vyhledávání s checkboxy, „Nenalezen zadny vyskyt“ | `telefony_domacnosti`, `telefony_firmy`, `uziv` | ano |
| `06_25b_RezervacePokoju_Hotel` | Rezervace pokojů | Rezervovat / Zrušit / Obsazeno, „Moje rezervace“. Červená poznámka „po zrusit presmeruje na hl.stranku“ | `hotel_pokoje`, `hotel_rezervace`, `uziv` | ano |
| `07_25b_Kino_RezervaceSedadel` | Kino | Rezervovat / Zrušit / Obsazeno, „Moje rezervace“ se zrušením | `kino_saly`, `kino_rezervace`, `uziv` (**dump se shoduje se screenshoty → `podklad_kino.sql`**) | ano |
| `08_25b_AukcniPortal` | Aukční portál | pole + „Prihodit“ u každé položky, příhoz změní cenu a uživatele, „Moje aukce“ (kde vedu) | `uziv`, `zbozi` | ano |
| `09_25b_RezervaceStanu` | Rezervace stanů | formulář „Novy stan“ (výlet, počet míst), „Zrusit rezervaci“. Rezervace místa na screenshotu chybí | `stany_stany`, `stany_rezervace`, `uziv` (`stany.sql` **ve složce zadání**, shoduje se) | **ne** |
| `10_10b_SQL_TelefonniSeznam` | SQL dotazy nad DB Telefonní seznam (**fotka papíru**) | 5 dotazů: WHERE Praha, GROUP BY počet domácností na město, firmy z měst bez domácností (NOT IN), města bez opakování (UNION), UPDATE Praha → Jihlava. Každý do dokumentace s popisem | `telefony_*` | ano (`Q_1–Q_5.sql`) |

Poznámky ke všem 25b:
- Hesla v tabulkách `uziv` jsou MD5 loginu (uziv1/uziv1 …).
- Dumpy u eshop, forum, telefony, hotel, aukce a prezident obsahují testovací data, která neodpovídají screenshotům. Jde spíš o žákovy DB, proto jsou přejmenované na `db_z_reseni_*.sql`.
- Ze screenshotů chybí některá čísla: Forum 4, Zkoušky 4, Hotel 5–9, Kino 4, Stany 5. Autor je zřejmě nenahrál.

### 2016 / APV (přípravná, ne ostrá zadání; `FINAL_PDF/OSTATNÍ/APV/`)
- `01_25b_Word_Prepare`: **Word_25b_Prepare.pdf** (7 stran, 76 kroků) od vyučující, vytvořeno 15. 11. 2015. Formátování, styly, šablona, tabulky, oddíly, obsah, rejstřík, rovnice, hlavní/dílčí dokument, revize, hromadná korespondence, makro, formulář.
  - Žákovo vypracování je v `Word_25b_Prepare.zip`: vypsáno, ne rozbaleno.
  - `Word_25b_Prepare.doc` jsem nestáhl (.doc může nést makra).
- `02_25b_Excel_Prepare`: **Excel_25b_prepare.docx**. Prodeje firem po čtvrtletích, formáty, podmíněné formátování, list TOP5 s propojením, přepočet kurzem ČNB, 3D plošný graf, sloupcový graf s obrázkovou výplní a vedlejší osou.
  - Vypracování je v `Excel_25b_prepare.xlsx` (bez maker).
  - Chybí zdrojový `zdroj.txt`.

### nezname / PVA (jen řešení nebo cvičné sady, zadání odvozeno)
| Složka | Odvozené zadání |
|---|---|
| `01_15b_VazenyPrumer` | 3 stránky: počet známek → pole známka (1–5) a váha (1–10) → vážený průměr, odkaz Zpět |
| `02_15b_Prumer_VerzeAisik` | Totéž na jedné stránce se session, chyba „Zadali jste chybny pocet znamek!“. Do složky Odpory se dostalo omylem |
| `03_15b_PingPong` | Dvě stránky Ping/Pong: náhodné session ID, společný čítač návštěv, Reset |
| `04_15b_CvicneUlohyPHP` | Seznam 21 cvičných skriptů (automat na vracení peněz, ciferný součet, Collatz, Eratosthenovo síto, Euklides, faktoriál, faktorizace, Fibonacci, generování tabulky, kladní dělitelé, kvadratická rovnice, mocniny, π, palindrom, převod bin/dec, průměr, prvočíselný rozklad, signum, text velikost/barva, šablona, „Co_se_muze_objevit_v_15“ = knihovna funkcí) |
| `05_25b_Knihovna_Pujcovna` | Půjčovna knih: seznam knih (název, autor, žánr, počet kusů), login a registrace, půjčit/vrátit mění počet. DB `puj_knihy`, `uziv`, `puj_vypujcky` (dump 2013) |
| `06_25b_Prezident` | Volby prezidenta: kandidáti s počtem hlasů, login a registrace, jeden hlas na uživatele. DB `prezident`, `uziv` (dump 31. 3. 2016) |
| `07_10b_SQL_SadaDotazu` | `SQL_dotazy.txt`: asi 100 cvičných SQL úloh v 10 kategoriích (WHERE, negace, BETWEEN, LIKE, agregace, JOIN, INSERT, DELETE, UPDATE) nad DB Osoba/Auto/Film/Kniha, s žákovými odpověďmi |

### nezname / APV
- `01_VBA_Access_SkupinaC_Seznam`: **Seznam.txt** se seznamem 20 VBA úloh pro MS Access „skupiny C“ (ColorMixer RGB, sudé/liché/prvočíslo/ciferný součet, 4 cykly, cena+DPH, kvadratická rovnice, řazení 10 prvků, vytvoření tabulky, navazující tlačítka, otevření/zavření formuláře a DB, kvádr/krychle/koule, roky/týdny/dny + diskriminant + průměr, matice ruční a náhodné, převod času, kalkulačka, četnost znaků, převod měn, komplexní čísla, maximum z 10 čísel).
  - K tomu 22 + 6 souborů `.accdb` s řešením. **Nestaženo** (VBA makra), jen vypsáno v INFO.md.

### nezname / PRM (Java; jen řešení, zadání odvozeno)
Balík `FinalMaturitaCodes` obsahuje řešení spolužáků s daty v komentářích 3.–16. 4. 2016, tedy přípravu na praktickou maturitu 2016. Žádný soubor není textem ostrého zadání a nikde nejsou uvedeny body. Typ úlohy je můj odhad.

| Složka | Odvozené zadání | Odhad typu |
|---|---|---|
| `01_…_BinarySum` | Sčítání dvou binárních čísel konečným automatem (stavy bez přenosu, přenos, konec, chyba). Výsledek je pozpátku, což autor sám v komentáři uznává | drobná úloha |
| `02_…_CaesarovaSifra` | Caesarova šifra, (de)šifrování znaku. Jen fragment bez main | drobná |
| `03_…_CetnostZnaku` | Četnost znaků ve větě z konzole, výstup do `vystup.xls` (ve skutečnosti TSV) | menší až střední, se souborem |
| `04_…_Chess_SachovnicePozice` | Načte rozmístění figur ze **`chessPositions.txt`** (32 řádků `Figura:pole`, vtipné názvy figur), ověří ho a vykreslí šachovnici do konzole a do `chessRendered.txt`. Varianta „Aisik“ používá jiný formát vstupu | **25b-typ, práce se souborem** |
| `05_…_Morseovka` | Text ↔ Morseovka, dekódování přes index binárního stromu | drobná |
| `06_…_ZasobnikFronta` | Zásobník a fronta (spojový seznam, obousměrná fronta, zásobník v poli) | drill ADT |
| `07_…_FourDigits` | Swing: 4 posuvníky = tip čtyřmístného čísla, losuje se 23 různých čísel 0–9999, výhra/prohra | malé GUI |
| `08_…_HornerovoSchema` | Swing: Hornerovo schéma pro polynom 3. stupně s celou tabulkou | malé GUI |
| `09_…_Josephus` | Ze souboru načte m, n, p, simuluje Josephův problém, výsledek zapíše do souboru | **25b-typ, práce se souborem** |
| `10_…_LoremIpsum` | Generátor slov, vět a odstavců ze slovníku `LoremIpsum.txt` přes menu, výstup do konzole a souboru | **25b-typ, práce se souborem** |
| `11_…_Matrix` | Třída Matice: náhodné plnění, součet, rozdíl, součin, násobení číslem, transpozice | drill |
| `12_…_Mobil` | Swing: psaní na klávesnici starého mobilu opakovaným mačkáním | malé GUI |
| `13_…_Numbers` | Knihovna číselných funkcí (prvočísla, síto, dokonalá čísla, palindrom, NSD, Collatz, Fibonacci, Mersenne). Test prvočísel je chybný | tahák |
| `14_…_PermutationGenerator` | Náhodná permutace 1..n třemi způsoby a rekurzivní generátor řetězců podle vzoru | drill |
| `15_…_Sorty` | Bubble, Select, Insert, Quick sort | tahák |
| `16_…_VraceniPenez` | Hladové vracení peněz v CZK | drobná |
| `17_…_VykradenoZjaru_MersPrimeJar` | 30 cvičení dekompilovaných z `MersPrime.jar`: čítače, míchání barev, testy čísel, kalkulačky, RPN kalkulačka, ruleta, kámen-nůžky-papír, vzorečky, adresář. K tomu 2 generátory (viz kap. 4) | sbírka malých GUI cvičení |

Datové soubory: v repu je jen `chessPositions.txt`. `LoremIpsum.txt`, vstup pro Josephus a `DB.bin` (Adresář) chybí.

### IAP
- Nic. Předmět IAP (JavaFX) v roce 2016 neexistoval a repo nic takového neobsahuje.

## 4. Generátory (GeneratorZkouseniPRM.java, PrevodyGIFTGeneratorGUI.java)

- Obě jsou dekompilované z `G:\DOWN\MersPrime.jar`, stejně jako všech 44 tříd v `PRM/VykradenoZjaru/` (podle JD-Core hlaviček „Location:“).
- `GeneratorZkouseniPRM`: tlačítko „Generuj“ náhodně vybere příjmení z pole 14 žáků (jiný ročník) a číslo otázky `rd.nextInt(26)+1`, tedy 1–26, což odpovídá 26 ústním okruhům PRM.
  - Obsahuje „cheat mode“: tajná hesla v textovém poli vynutí konkrétního žáka.
  - **Žádný seznam úloh ani otázek v něm není.** Jména žáků jsem do poznámek nepřebíral.
- `PrevodyGIFTGeneratorGUI`: generuje soubor Moodle GIFT s otázkami „Převeďte z <soustava> do <soustava> soustavy“ (soustavy 2–16, rozsah čísel, počet otázek). Je to generátor testu převodů, ne zadání praktické maturity.

## 5. Forky, další repozitáře, „Aisik“

- Forky Ash258/SSPTAJI: **0**.
- Ash258 má 27 veřejných repozitářů. Maturitní je jen SSPTAJI. Další školní je `VUTFIT` (bakalář VUT FIT 2016–2019), zbytek tvoří nástroje (Scoop/Shovel, Docker…).
  - 6 gistů, mezi nimi „Půlsemka INP“ (VUT), nic k maturitě.
  - Following: `safetica`, `shovel-org`, `Smatlactvo` (0 repozitářů).
- „Aisik“ se v repu objevuje jako spolužák ve složkách `PRM/Chess/Aisik/` a `PVA/15b/PVA 02_15B Odpory/VerzeAisik/`.
  - GitHub účet `aisik` existuje (vytvořen 2013, jediné repo `aisik/tileJs` „Windows Metro Tiles with css3 and javascript“, žádné jméno ani lokace). Nic maturitního a vazba na spolužáka je nepodložená.
  - `Ajsik` má 0 repozitářů. `gh api search/users?q=Aisik` vrátil 150 účtů, žádný zjevně z Jihlavy.
  - Výsledek: **nenalezen žádný maturitní repozitář spolužáka.**

## 6. Co jsem stáhl a co ne

- Stahování: blobless sparse clone jen `FINAL_PDF/PRAKTICKÁ/` a `FINAL_PDF/OSTATNÍ/APV/` bez `*.accdb`, `*.jar`, `*.nbm` a `*.doc`. Dočasně ve scratchpadu.
- 143 souborů, které už dřív ležely v `stazene/PVA|PRM/Ash258-SSPTAJI/`, jsem ověřil přes git blob SHA-1 (shoda 143/143) a nestahoval znovu. Do `ostre-zadani/` jsem je zkopíroval, nepřesouval.
- **Nově oproti `stazene/`**:
  - 11 BMP screenshotů sady 2015 (eshop, forum, učebna, zkoušky, telefony, hotel, kino, aukce, stany, odpory ×2)
  - `odpory_15b.php` (nejspíš referenční implementace 15_02)
  - PVA 25b řešení a SQL dumpy, `stany.sql`, `VazenyPrumer`, `Klasickej_Ping_Pong`, `VerzeAisik/Prumer.php`
  - 31 PRM souborů (6× Zasobnik_fronta, 25 tříd z VykradenoZjaru včetně obou generátorů)
  - APV: Seznam.txt, Word_25b_Prepare.pdf a .zip, Excel_25b_prepare.docx a .xlsx
- **Nestaženo záměrně**:
  - všechny `.accdb` (28 souborů: 22 v `APV/Céčko`, 6 v `APV/`; obsahují VBA)
  - `Word_25b_Prepare.doc`
  - `PRM/Offline Decompiler.jar`, `PRM/Decompiler - plugin Netbeans.nbm` (nástroje)
  - `Rozpis_4ITA.pdf` (osobní údaje)
  - `.dotm` šablony (makra, nejsou zadáním)
  - ústní otázky, ANJ, ČJL, MAT, FIT/FIMU, ELM (nejsou praktická maturita)
- Nic se nespouštělo ani nekompilovalo. PHP, Java, SQL a Office soubory jsou jen data.

## 7. Co chybí / mezery

- Neznámo, kterou konkrétní 15b a 25b úlohu autor nebo kdokoli jiný dostal. Repo obsahuje celý pool screenshotů, ne „moje zadání“.
- Ostré APV zadání 2016 (Access/Excel/Word, jak bylo rozdané v den zkoušky) v repu **není**, jsou tam jen přípravná zadání 25b Word/Excel a seznam VBA úloh.
- Ostré PRM zadání (IT4B, Java, duben 2016) v repu **není**, jsou tam jen cvičná řešení bez textu zadání.
- K úlohám 25_03 Učebny, 25_04 Zkoušky a 25_09 Stany chybí řešení. U Stany je ale SQL dump `stany.sql` ve složce zadání.
- Ke všem úlohám kromě 10b chybí textové zadání: zadání PVA bylo zřejmě jen „udělej to jako referenční aplikace“. Případné doprovodné texty a bodovací schéma nejsou.
- Nic, co by vypadalo jako zadání pro maturitu 2027, jsem nenašel. Repo je z roku 2017 a obsahuje jen materiál 2015/2016.
