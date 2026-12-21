# Studentské repozitáře SPŠ Jihlava (dříve SŠPTA / SSPTAJI), obor IT 18-20-M/01 – jen maturitní materiály

Stav k 2026-12-09. Rozsah podle zadání uživatele: jen materiály přímo k maturitě (maturitní otázky, vypracované otázky, zadání a řešení praktické maturity, DMP, maturitní témata). Běžnou výuku, cvičení z hodin a MOA/JavaScript/PWA jsem vyřadil.

Metoda: `gh search repos/code/commits` (termíny „SPŠ Jihlava“, „SPS Jihlava“, „spsjihlava“, „spsji“, „SSPTA“, „SŠPTA“, „ssptaji“, „Jihlava maturita“, „maturita PRM/PVA/IAP/APV“, „praktická maturita“, „DMP Jihlava“, „dlouhodobá maturitní práce“, „maturitní otázky“, „IT4A/IT4B/IT3A“, „PrumkaJihlava“), hledání uživatelů s lokací Jihlava a s „SSPTA“ v biu, procházení followerů a forků učitelského účtu `johanovsky`, GitHub repozitáře a Forgejo instance forge.voidbee.win, GitLab API a web search. Uživatelův vlastní účet a repozitář jsem vyřadil.

Pomocné identifikátory školy:
- doména `ssptaji.cz` — [rix4uni/BugBountyData – data/ssptaji.cz.txt](https://github.com/rix4uni/BugBountyData/blob/main/data/ssptaji.cz.txt)
- studentský e-mail ve tvaru `L<rok nástupu><číslo>@SSPTAJI.CZ` — [commity matejhovorka/PrumkaJihlava_3ITA_KvadrRce](https://github.com/matejhovorka/PrumkaJihlava_3ITA_KvadrRce/commits)

## 1. Které studentské repozitáře s maturitními materiály z SPŠ Jihlava existují?

### Takeaway
Veřejně jsou dostupné jen tři maturitní zdroje z této školy:
- **Ash258/SSPTAJI** (maturita 2016): kompletní vypracované ústní otázky a zadání i řešení praktické maturity. Pořád zdaleka nejcennější.
- **RohacekD/DMP** (DMP 2014).
- Malá složka **„Maturita - EPO“** ve studentských zápiscích z roku 2026 na Forgejo.

Novější repozitář s vypracovanými maturitními otázkami, zadáními praktické maturity nebo DMP (2017–2026) z této školy jsem nenašel.

### Cited Findings
- **Ash258/SSPTAJI**, „Backup of files for "maturity" 2016“, třída 4ITA, 820 souborů:
  - ústní otázky APV 01–13, PVA 14–26, PRM (26 položek), HW 01–08, OPS 09–17, POS 18–25 (docx a pdf), testy `OPS_test.pdf` a `POS_testy.pdf`
  - `PVA/Prezentace od Karla` (DDL, DML, SQL Select, PHP form/cookies/sessions/předávání, Sorty)
  - složka `FINAL_PDF/PRAKTICKÁ` (335 souborů) se zadáními a řešeními praktické maturity PVA, PRM a APV
  - `OSTATNÍ/APV` (Excel_25b_prepare, Word_25b_Prepare), `OSTATNÍ/Rozpis_4ITA.pdf`, `OSTATNÍ/Terminy_2015_2016.xlsx`
  
  Kvalita: kompletní sada, pečlivě pojmenovaná, ale 10 let stará. Užitečnost pro 2027: **vysoká** (struktura praktické zkoušky i okruhy se do velké míry kryjí). — [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI)
- **RohacekD/DMP**, „Dlouhodobá maturitní práce pro SPS Jihlava“ (2014). Jediný veřejný DMP repozitář s výslovným odkazem na školu. Užitečnost: **nízká** (zastaralé, ukazuje jen formu DMP). — [RohacekD/DMP](https://github.com/RohacekD/DMP)
- **Anton (GitHub: Banderascz) – Zapisy_psane**: Obsidian vault „Univerzální zápisy pro SSPTAJI“, aktualizovaný 2026-12-09 na Forgejo. Maturitní je z něj jen složka **`Maturita - EPO`** se 4 krátkými poznámkami: „Archutektury procesorů.md“, „Citace-Casovace.md“, „Programování MCU.md“, „Přerušení-ukázky.md“. Zbytek jsou běžné zápisy z hodin. Užitečnost: **nízká** (velmi stručné, předmět EPO). — [forge.voidbee.win/Anton/Zapisy_psane](https://forge.voidbee.win/Anton/Zapisy_psane), [Banderascz/Zapisy_psane (odkaz na migraci)](https://github.com/Banderascz/Zapisy_psane)
- Organizace **1ITA-ssptaji** („2ITA SPŠ Jihlava“, založena 2026-06-02) má veřejný jen profilový README s návodem na GitHub. Repozitáře jsou neveřejné, maturitní obsah tam zatím není. — [github.com/1ITA-ssptaji](https://github.com/1ITA-ssptaji)
- **Falešně pozitivní**: `MrazekJakub/Maturita` (2024) obsahuje přípravu na praktickou maturitu:
  - JavaFX Morseovka s návodem „Jak na morzeovku“, čistá mzda, JavaFX + MySQL
  - postup praktické zkoušky Linux a Windows Server (AD, DHCP, DNS, GPO, IIS, bind9, Apache)
  
  Autor ale na svém webu uvádí „I am a student at SČMSD Humpolec school“. Nejde tedy o SPŠ Jihlava, i když se JavaFX/Morse tématy blíží. — [MrazekJakub/Maturita](https://github.com/MrazekJakub/Maturita), [MrazekWeb – aboutme.html](https://github.com/MrazekJakub/MrazekWeb.github.io/blob/main/aboutme.html)
- Další repozitáře nalezené pod hesly „maturita PVA“, „praktická maturita“ a „maturitní otázky“ patří jiným školám (Ječná, Prosek, SPŠE Pardubice, SPŠSE Liberec, SPŠ Písek, SPŠ Purkyňova…), například `jVsetecka/maturita_pva_4k` (Praha), `mihaliksps/MaturitaPVACSharp` (C# ASP.NET MVC 2023, škola neuvedena) a `PepikEdvik/maturita-PVA`. Vazbu na Jihlavu nemají. — [GitHub search „maturita PVA“](https://github.com/search?q=maturita+PVA&type=repositories), [GitHub search „maturitni otazky“](https://github.com/search?q=maturitni+otazky&type=repositories)

### Inferences
- Studenti této školy maturitní materiály prakticky nezveřejňují. Aktivní studenti (followeři učitelského účtu `johanovsky`) mají veřejně jen běžnou výuku, žádné maturitní otázky ani praktické zkoušky.
- Složka „Maturita - EPO“ naznačuje, že část studentů IT maturuje z EPO (mikrokontroléry). Je dobré si ověřit, jaký profilový předmět se týká konkrétního studenta.

### Gaps
- Bitbucket a SourceForge jsem kvůli času neprohledal. Codeberg API odmítlo neprohlížečový přístup. GitLab API pro „ssptaji“, „sspta“, „spsjihlava“, „spsji“ a „maturita jihlava“ nevrátilo nic.
- GitHub search byl opakovaně rate-limitovaný. Neproběhly dotazy na commity „IAP javafx“ a „prakticka maturita java“.
- Soukromé repozitáře (např. organizace 1ITA-ssptaji) nejsou vidět.
- DMP z let 2015–2026 s výslovnou vazbou na školu jsem nenašel.
- **K ověření u vyučujícího:** učitelův kurzový repozitář pro třídu IT4B 2026/27 (maturanti 2027) vyučuje PVA v **ASP.NET Web Forms (C#)**, ne v PHP. Oficiální popis praktické zkoušky přitom uvádí „PHP – webová aplikace s DB (PVA 25 b)“. Je potřeba vyjasnit, v jakém jazyce se bude praktická PVA psát. — [johanovsky/2026_PVA4](https://github.com/johanovsky/2026_PVA4)

## 2. Jaká zadání nebo řešení praktické maturity se v repozitářích objevují?

### Takeaway
Skutečná zadání a řešení praktické maturity z SPŠ Jihlava jsou veřejně jen v Ash258/SSPTAJI (2016):
- PVA 15b: formulář bez DB (komplexní čísla, odpory, dokonalá čísla)
- PVA 25b: PHP+MySQL aplikace (e-shop, fórum, rezervace učeben, přihlašování na zkoušky, telefonní seznam, rezervace pokojů, rezervace sedadel v kině, aukční portál, rezervace stanů)
- PVA 10b: SQL dotazy
- řešení PRM v Javě (Horner, Morse, Caesar, permutace, zásobník/fronta, Josephus, řazení, soubory) a APV v Accessu/VBA

Zadání jsou jen jako screenshoty, textovou podobu jsem nenašel.

### Cited Findings
- `FINAL_PDF/PRAKTICKÁ/PVA/Zadání/` obsahuje složky se screenshoty zadání nebo vzorového výstupu:
  - 15 bodů: `PVA 01_15B KomplexniCislo`, `PVA 02_15B Odpory` (včetně řešení Resistance.html, Choice.php, Result.php), `PVA 03_15B Perfect`
  - 25 bodů: `PVA 04_25B DB_ESHOP`, `PVA 05_25B DB_FORUM`, `PVA 06_25B DB_REZERVACE UCEBEN`, `PVA 07_25B DB_PRIHLASOVANY_NA_ZKOUSKY`, `PVA 08_25B TELEFONNI SEZNAM`, `PVA 09_25B REZERVACE POKOJU`, `PVA 10_25B Rezervace Sedadel`, `PVA_11_25B Aukcni Portal`, `PVA_12_25B Rezervace Stanu` (s `stany.sql`)
  - `ZADANI/`: 15_01_complex (Algebraicky.jpg, Goniometricky.jpg), 15_02_odpory (odpory_15b.php), 15_03_perfect, 25_01_eshop, 25_02_forum, 25_03_ucebna, 25_04_zkousky, 25_05_telefony, 25_06_hotel, 25_07_kino, 25_08_aukce, 25_09_stany
  
  — [Ash258/SSPTAJI – FINAL_PDF/PRAKTICKÁ/PVA](https://github.com/Ash258/SSPTAJI/tree/master/FINAL_PDF/PRAKTICK%C3%81/PVA)
- Řešení 15b v PHP (`PRAKTICKÁ/PVA/15b/`): Automat_VraceniPenez, Cif_soucet, Collatz, EratosthenovoSito, Euklides, Factorial, Faktorizace, Fibonacci, Generovani_tabulky, Kladne delitele, KvadratickaRovnice, Mocniny, Palindrom, PI, PrevodBinDes, Prumer, Prvociselna_faktorizace, Signum, Text_Large_Color, VazenyPrumer, Sablona.php a „Co_se_muze_objevit_v_15.php“.
- Řešení 25b (`25b/`): Aukce, Forum, Knihovna, Prezident, ESHOP, TELEFONNI SEZNAM, REZERVACE POKOJU, Rezervace Sedadel.
- SQL za 10 b (`10b/`): Q_1–Q_5.sql a SQL_dotazy.txt (18,8 kB).

  — [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI)
- Řešení PRM v Javě (`PRAKTICKÁ/PRM/`):
  - HornerMoje.java, Josephus.java, PermutationGenerator.java, Sorty.java
  - Morseovka (MorseToText.java, TextToMorse.java), Ceasar/Caesarova_sifra.java
  - Zasobnik_fronta (ArrayStack, DlQueue, Stack, Queue)
  - Cetnost/Cetnostznakudoxls.java (výstup do souboru), BinarySum
  - Chess (FileManager.java + chessPositions.txt, tedy čtení a zápis TXT)
  - Matrix, Numbers, FourDigits, Mobil, LoremIpsum, VraceniPenezOdladeno
  - `VykradenoZjaru` se Swing GUI aplikacemi z předchozího ročníku: Calculator, ColorMixer, Counter, Horner, KamenNuzkyPapir/KNPTS, PolskyRevCalc se Stack, Prime/MersenePrime, Perfect, Factorial, CifSum, Adresar, Automat, Roulette, Vzorecky a „GeneratorZkouseniPRM.java“
  
  — [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI)
- Řešení APV (`PRAKTICKÁ/APV/`): Access databáze s VBA (4 cykly, ColorMixer, Kalkulačka, Komplexní, Kužel, Kvadratická, Kvádr/krychle/koule, Matice, Maximum 10 čísel, Převod měn, razeni_Bubble, VBA_matice). Příprava v `OSTATNÍ/APV` (Excel_25b_prepare.xlsx/.docx, Word_25b_Prepare). Soubory .accdb a Office jsem nestahoval, protože obsahují makra. — [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI)

### Inferences
- Struktura praktické PVA z roku 2016 (15 b formulář bez DB + 25 b aplikace s DB + SQL) odpovídá oficiálnímu popisu pro 2027 („PHP formulářová aplikace bez DB (PVA 15 b)“, „PHP – webová aplikace s DB (PVA 25 b)“, „MySQL (PVA)“). Typy 25b úloh (rezervační a evidenční systémy) jsou proto nejlepší dostupná cvičná zadání.
- Řešení PRM pokrývají Horner, Morse, Caesar, permutace, ADT a TXT soubory. Chybí kód pro bisekci, Newtonovu metodu a BFS/DFS, které jsou v okruzích pro 2027 (Grafové algoritmy, Numerická matematika).
- Řešení JavaFX (IAP 15 b) ze SPŠ Jihlava veřejně neexistuje. V roce 2016 se GUI dělalo ve Swingu.

### Gaps
- Zadání jsou PNG/BMP screenshoty. Jejich text jsem neviděl, takže ho nemohu citovat. Jsou stažené k ručnímu otevření.
- Textová zadání praktické maturity z let 2017–2026 jsem nikde nenašel.

## 3. Existují vypracované ústní maturitní otázky z Programovacích technologií / Stavby a provozu PC z této školy?

### Takeaway
Ano, ale jen z roku 2016 (Ash258/SSPTAJI): PRM, PVA a APV jako předchůdce „Programovacích technologií“, HW, OPS a POS jako předchůdce „Stavby a provozu PC“. Novější vypracované otázky z této školy veřejně nejsou.

### Cited Findings
- PRM otázky č. 13–26 (ověřené z názvů souborů):
  - 13 řetězec v Javě (toString)
  - 14 výčtový typ
  - 15 ADT zásobník
  - 16 ADT fronta
  - 17 textové soubory v Javě
  - 18 chyby a výjimky
  - 19 složitost algoritmu, konečný automat vs. Turingův stroj
  - 20 Morseova abeceda
  - 21 jednoduché šifry (Caesar, VIC)
  - 22 generování permutací a řetězců
  - 23 back-track (DFS, BFS)
  - 24 numerické metody (Hornerovo schéma, půlení intervalu, sečny)
  - 25 SW inženýrství
  - 26 GUI v Javě (Swing)
  
  Otázky 1–12 jsou ve stejné složce (názvy jsem neověřoval). — [Ash258/SSPTAJI – PRM](https://github.com/Ash258/SSPTAJI/tree/master/PRM)
- PVA 14–26: HTML, CSS, práce se soubory, pole, vyhledávání, řadicí algoritmy I (Bubble, Select, Insert) a II (Quick sort), MySQL DDL/DML/SQL, PHP formuláře, cookies a sessions, propojení s DB. APV 01–13: datové formáty, rastrová a vektorová grafika, video, zvuk, textový procesor, tabulkový kalkulátor (vzorce, funkce, filtry, souhrny, kontingenční tabulky), prezentace, databázový procesor (teorie, dotazy/formuláře/sestavy, VBA), internet. — [Ash258/SSPTAJI – PVA](https://github.com/Ash258/SSPTAJI/tree/master/PVA), [Ash258/SSPTAJI – APV](https://github.com/Ash258/SSPTAJI/tree/master/APV)
- HW_OPS_POS (PDF):
  - HW 01–08: základní deska, CPU, RAM, BIOS; rozhraní; úložiště; karty; vstupní a výstupní zařízení; napájení a diagnostika
  - OPS 09–17: OS, zavedení OS a boot manažer, oprávnění a registry, příkazový řádek, zálohování, Linux terminál, virtualizace, Windows Server 2008/2012 + DNS + AD, bezpečnost, souborové systémy
  - POS 18–25: síť, přístupové metody, ISO/OSI a TCP/IP, síťové prvky, adresace, VLAN, směrování, bezpečnost
  - testy `OPS_test.pdf` a `POS_testy.pdf`
  
  — [Ash258/SSPTAJI – FINAL_PDF/HW_OPS_POS](https://github.com/Ash258/SSPTAJI/tree/master/FINAL_PDF/HW_OPS_POS)

### Inferences
- Sada z roku 2016 se s okruhy pro 2027 do velké míry kryje (Java OOP, ADT, soubory, výjimky, řazení, vyhledávání, Morse/Caesar/VIC, BFS/DFS, Horner, bisekce, SQL, HTML/CSS, Access/Excel/VBA, HW, OS, sítě). Je potřeba ji doplnit o Newtonovu metodu, prvočísla, kódování dat a aktuální Linux/Windows Server.

### Gaps
- Vypracované otázky pod novými názvy („Programovací technologie“, „Stavba a provoz PC“) z let 2020–2026 jsem v žádném veřejném repozitáři nenašel.

---

### Stažené soubory (neověřená data, nic nespouštět)
- `stazene/PVA/Ash258-SSPTAJI/`: prakticka_zadani_2016 (screenshoty zadání PVA 15b a 25b), php_15b_reseni, sql_10b.
- `stazene/PRM/Ash258-SSPTAJI/prakticka_java/`: řešení praktické PRM v Javě.
- Celkem 143 souborů, zdroj [Ash258/SSPTAJI](https://github.com/Ash258/SSPTAJI). Stáhl je dřív jiný agent, já jsem je jen ověřil.
- Dřív stažené soubory z běžné výuky (SvobyTom/PVA, Antonovy zápisy z hodin) jsem podle nového zadání smazal.
