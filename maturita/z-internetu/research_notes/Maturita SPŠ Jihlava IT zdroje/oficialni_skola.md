# Maturita na SPŠ Jihlava (dříve SŠPTA Jihlava), obor 18-20-M/01 Informační technologie, zaměření PRM (Programovací metody, Java)

Stav ke dni 9. 12. 2026. Stažené oficiální dokumenty jsou v
`/home/formijan/Documents/csCookbook/maturita/z-internetu/stazene/obecne/oficialni/` (podsložky `2025/`, `2026/`, `2026/verze-2025-12/`, `2027/`, `obor-IT/`). Jde o nedůvěryhodná data (PDF), nic se nespouštělo. Text byl vytažen pomocí `pdftotext` a ročníky porovnány pomocí `diff`.

Další zaměření oboru jen v jedné větě: **EPO** má stejné ústní zkoušky a praktickou zkoušku 25/15/10 b, ale s Arduinem/PLC a ASP.NET. **MaW** místo praktické zkoušky skládá „Programování a multimédia“ a maturitní práci s obhajobou.

## 1. Oficiální web, maturitní sekce a dokumenty PRM podle let

### Takeaway
Současný web je **https://www.prumyslovkajihlava.cz/** (ssptaji.cz přesměrovává 301 sem). Maturitní sekce je na **https://www.prumyslovkajihlava.cz/pro-studenty/maturity/**. Oficiální PDF pro PRM existují pro maturity **2025, 2026 a 2027**. Ústní témata mají od roku 2025 stejných 25 názvů. Rok 2026 přidal podbody, v prosinci 2025 se v Teorii DB nahradily „relační algebra a relační kalkul“ „normalizací“ a verze 2027 je až na rok shodná s verzí z prosince 2025.

### Cited Findings
- `ssptaji.cz` → 301 → `https://www.prumyslovkajihlava.cz/`. Patička: „Střední průmyslová škola Jihlava, tř. Legionářů 3, 586 01 Jihlava“ — [Maturity](https://www.prumyslovkajihlava.cz/pro-studenty/maturity/)
- Na stránce Maturity je pro obor 18-20-M/01 odkaz na Programovací technologie (JAVA), Praktickou zkoušku (JAVA), Stavbu a provoz PC, ANJ/ČJL ústní a Kritéria hodnocení MZ pro 4ITA a 4ITB — [Maturity](https://www.prumyslovkajihlava.cz/pro-studenty/maturity/)
- Úplný seznam nahraných PDF vrací veřejné WordPress API — [WP media API](https://www.prumyslovkajihlava.cz/wp-json/wp/v2/media?search=matur&per_page=100)

**URL dokumentů pro PRM**
| Rok MZ | Profilová část (pravidla) | Programovací technologie – JAVA | Stavba a provoz PC | Praktická zkouška PRM | Kritéria / termíny |
|---|---|---|---|---|---|
| 2025 | https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/11/Profilova-cast-maturitni-zkousky-2025-pracoviste-Leionaru.pdf | https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/Programovaci_technologie_JAVA.pdf | https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/Stavba_a_provoz_PC.pdf | nenalezeno | (2025: jen kritéria ČJL/ANJ) |
| 2026 | https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/09/2026_ProfMatZk_Legionaru.pdf ; doplněná verze https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/03/2026_ProfMatZk_Legionaru-pp.pdf | v1 (9/2025) https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/09/2026_Programovaci-technologie-JAVA.pdf ; v2 (12/2025) https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/12/2026_Programovaci-technologie-JAVA.pdf | v1 https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/09/2026_Stavba-a-provoz-PC.pdf ; v2 https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/12/2026_Stavba-a-provozPC.pdf | https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/12/Prakt-mat-zk-IT-PRM.pdf | https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITA.pdf ; https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITB.pdf ; https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/03/TerminyMZ-po-tridach-2.pdf |
| 2027 | https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027_ProfMatZk_Legionaru.pdf | https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027_Programovaci-technologie-JAVA.pdf (uživatel má) | https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027_Stavba-a-provozPC.pdf (uživatel má) | https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027-prakt-IT-PRM.pdf (uživatel má) | kritéria 2027 zatím nevyšla; termíny jsou na [stránce Maturity](https://www.prumyslovkajihlava.cz/pro-studenty/maturity/) |

- Další obecné dokumenty: Přihláška k MZ https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/Prihlaska_k_Maturitni-zkousce.pdf ; Přihláška k mimořádnému termínu praktické MZ (F0654.04) https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/F0654.04_Prihlaska-k-mimoradne-prakticke-MZ.pdf ; ČJL/ANJ 2027 https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027-CJL-uc.pdf , https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/27-AJ-uc-Leg.pdf , https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/11/2027_ANJ_-nahrazeni-profilove-zkousky.pdf
- Dokumenty pro rok 2025 mají ještě hlavičku „Střední škola průmyslová, technická a automobilní Jihlava, tř. Legionářů 1572/3“ — [2025 JAVA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/Programovaci_technologie_JAVA.pdf)

**Programovací technologie – JAVA: změny 2025 → 2027**
- 2025: 25 témat, uvedeny jen názvy: 1 Kódování dat, 2 MS Excel I, 3 MS Excel II, 4 Teorie DB, 5 MS Access I, 6 Programování v MS Office – kód VBA, 7 HTML + CSS, 8 Soubory v programování, 9 Datová struktura pole a vyhledávání v poli, 10 Řadicí algoritmy, 11 SQL, 12 Dynamický web, 13 Objekty, atributy, metody, 14 Dědičnost, rozhraní, polymorfismus, 15 Datové typy, řetězce, enum, 16 ADT (zásobník, fronta, bin. strom), 17 Chyby v programování a mechanismus výjimek, 18 Teoretické výpočetní modely, 19 Algoritmy pro převod (Morseova abeceda + šifrování), 20 Teorie grafů, 21 Numerická matematika, 22 Algoritmus, přístupy k vývoji SW, testování, 23 Kolekce, 24 Náhodná čísla a permutace, 25 Prvočíselnost a její testování — [2025 JAVA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/Programovaci_technologie_JAVA.pdf)
- 2026 v1 (9/2025): stejné názvy, nově podbody. Příklady: Kódování dat (bit/byte, kódování češtiny, rastr/vektor, video, zvuk); Excel II (maticové vzorce, vyhledávací funkce, kontingenční tabulky, makra); VBA (datové typy, řídicí struktury, podprogramy, objekty); SQL (DDL, DML, SELECT a filtrace); Dynamický web (HTML formulář, bezstavový HTTP a předávání dat mezi stránkami, propojení aplikace s SQL DB); Řadicí algoritmy (Bubble, Select, Insert, Quick sort a jeho složitost); OOP (statické/instanční atributy, zapouzdření, přetěžování a přepisování, rekurze, abstraktní třídy, rozhraní); String, StringBuilder, StringBuffer, enum; výjimky v Javě; složitost, konečný automat, Turingův stroj; Morseovka, Caesarova šifra, VIC; grafy (reprezentace, BFS, DFS); Hornerovo schéma, půlení intervalu, Newtonova metoda; rozděl a panuj, hladový algoritmus, dynamické programování, hrubá síla, backtracking, JUnit; ArrayList, HashMap; seed, náhodné permutace; Eratosthenovo síto. Teorie DB tehdy obsahovala „relační algebra a relační kalkul“ — [2026 JAVA v1](https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/09/2026_Programovaci-technologie-JAVA.pdf)
- 2026 v2 (12/2025): Teorie DB „relační algebra a relační kalkul“ → **„normalizace“**, „MS Access I“ → „MS Access“, podbody přeformulované (bez „Popište…“) — [2026 JAVA v2](https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/12/2026_Programovaci-technologie-JAVA.pdf)
- 2027: obsahově shodné s 2026 v2, liší se jen rok — [2027 JAVA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027_Programovaci-technologie-JAVA.pdf)

**Stavba a provoz PC: změny 2025 → 2027**
- 2025 (jen názvy): 1 Základní deska, CPU, RAM, BIOS, Setup, 2 Rozhraní a konektory, 3 Úložná zařízení, 4 Rozšiřující karty, 5 Vstupní zařízení, 6 Zobrazovací jednotky, 7 Tiskárny, 8 Napájení, diagnostika a testování PC, 9 Operační systém, 10 Zavedení OS, více OS na disku, 11 Oprávnění a registry OS Windows, příkazový řádek, 12 Zálohování, 13 OS Linux – terminál, 14 Virtualizace, 15 Windows server 2008/2012, DNS, AD, 16 Bezpečnost v OS, 17 Souborové systémy a oprávnění, 18 Počítačová síť, 19 Přístupové metody k médiu, 20 ISO/OSI a TCP/IP, 21 Síťové prvky, 22 Adresace, 23 VLAN, 24 Směrování, 25 Bezpečnost v sítích — [2025 SPC](https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/Stavba_a_provoz_PC.pdf)
- 2026: přidány podbody a přejmenována témata 11 → „Základní práce s OS Windows – práce na PC“, 13 → „Základní práce s OS Linux – práce na PC“, 15 → „Serverové OS a Windows server“ (DNS, AD, zóny, GPO, připojení do domény), 16 → „Bezpečnost v IT – PC a OS“. Podbody obsahují mj. BIOS vs. UEFI a Secure Boot, UPS (Off-line, On-line, Line-interactive), POST, oprávnění NTFS a EXT3, žurnálovací FS, ALOHA, CSMA/CD, Token, MAC/IP/porty/URI, access a trunk porty, statické a dynamické směrování, firewall, proxy, IDS/IPS, antivir — [2026 SPC v1](https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/09/2026_Stavba-a-provoz-PC.pdf)
- Verze 2026 v2 se od v1 liší jen typograficky. Verze 2027 je shodná s 2026 v2 až na rok — [2026 SPC v2](https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/12/2026_Stavba-a-provozPC.pdf), [2027 SPC](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027_Stavba-a-provozPC.pdf)

### Inferences
- Pro maturitu 2027 jsou platným podkladem verze z prosince 2025 a 2027, které jsou obsahově stejné. Teorii DB je potřeba připravit s normalizací, ne s relační algebrou.
- Témata PrgT 1–12 pokrývají APV (Excel, Access, VBA) a PVA (HTML/CSS, SQL, dynamický web). Témata 13–25 pokrývají PRM (Java, OOP, algoritmy). To odpovídá složení předmětu „APV, PVA, EPO/PRM“.

### Gaps
- Seznam variant praktické zkoušky PRM pro rok 2025 v media knihovně webu není.

## 2. Praktická maturitní zkouška PRM: délka, části, body, minimum, software, pomůcky

### Takeaway
Praktická zkouška trvá **nejvýše 360 min (6 h)**. Žák dostane jednu z **41 variant**, každou se třemi úlohami za **25 + 15 + 10 = 50 b**. K úspěchu potřebuje **alespoň 15 b**. Klasifikace: 42–50 = 1, 33–41 = 2, 24–32 = 3, 15–23 = 4, 0–14 = 5. Úlohy pokrývají PHP (s DB i bez ní), MySQL, MS Office/VBA/vývojové diagramy, Javu se zpracováním TXT souboru, grafové algoritmy/numerickou matematiku a JavaFX GUI. Varianty 2026 a 2027 jsou identické. **Software ani povolené pomůcky oficiální dokumenty neuvádějí.**

### Cited Findings
- „Praktická zkouška max délka 360 min. Žák vypracuje úlohy, které dostane v zadání.“ Stejně v dokumentech 2025, 2026 a 2027. PMZ má obsah „PVA, APV, EPO/PRM“ — [2025](https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/11/Profilova-cast-maturitni-zkousky-2025-pracoviste-Leionaru.pdf), [2027](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027_ProfMatZk_Legionaru.pdf)
- „1. příklad max 25 bodů, 2. příklad max 15 bodů, 3. příklad max 10 bodů, celkem 50.“ Stupnice 50–42 výborný, 41–33 chvalitebný, 32–24 dobrý, 23–15 dostatečný, 14–0 nedostatečný. „Aby žák prospěl, musí dosáhnout nejméně 15 bodů.“ — [Krit-4ITA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITA.pdf)
- „Každému žákovi je vygenerován protokol praktické zkoušky s hodnocením jednotlivých příkladů, slovní komentář a počtem bodů.“ Hodnocení navrhuje učitel pověřený ředitelem a známku schvaluje maturitní komise v den ústní zkoušky žáka — [Krit-4ITA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITA.pdf)
- **Varianty PRM** (úloha (předmět body)) — [2026](https://www.prumyslovkajihlava.cz/wp-content/uploads/2025/12/Prakt-mat-zk-IT-PRM.pdf), [2027](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027-prakt-IT-PRM.pdf):
  - 1: MySQL (PVA 25) + Vývojové diagramy (APV 15) + Grafové algoritmy (PRM 10)
  - 2–3: PHP webová aplikace s DB (PVA 25) + Vývojové diagramy / VBA (APV 15) + Grafové algoritmy (PRM 10)
  - 4–5: PHP web s DB (PVA 25) + MS Excel / MS Word (APV 15) + Numerická matematika (PRM 10)
  - 6–11: Access+Excel+Word+PowerPoint / Excel / Access / VBA / VBA / Word (APV 25) + PHP formulářová aplikace bez DB (PVA 15) + Grafové algoritmy (PRM 10)
  - 12–13: Access+Excel+Word+PowerPoint / Excel (APV 25) + PHP formulář bez DB (PVA 15) + Numerická matematika (PRM 10)
  - 14–18: Office kombinace / Excel / Access / VBA / Word+PowerPoint (APV 25) + JavaFX aplikace s GUI (IAP 15) + MySQL (PVA 10)
  - 19–27: PHP web s DB (PVA 25) + JavaFX GUI (IAP 15) + Access / Excel / Word / PowerPoint / VBA / Vývojové diagramy (APV 10)
  - 28–32: Java – zpracování a výstup do TXT souboru (PRM 25) + PHP formulář bez DB (PVA 15) + Vývojové diagramy / Access / Excel / Word (APV 10)
  - 33–41: Java – zpracování a výstup do TXT (PRM 25) + Access / Excel / Word / VBA / Vývojové diagramy (APV 15) + MySQL (PVA 10)
- Dokumenty PRM 2026 a 2027 se liší jen řádkem s rokem (diff) — tytéž odkazy
- Formulář F0654.04 slouží k přihlášce na mimořádný termín praktické MZ (jaro nebo podzim) — [F0654.04](https://www.prumyslovkajihlava.cz/wp-content/uploads/2024/12/F0654.04_Prihlaska-k-mimoradne-prakticke-MZ.pdf)

### Inferences
- Nejčastěji se opakuje PHP (web s DB a formuláře bez DB), MySQL, MS Office/VBA a Java se zpracováním TXT souboru. To jsou priority přípravy. Grafové algoritmy a numerická matematika jsou jen jako 10bodová úloha a JavaFX (IAP) jako 15bodová.
- Opakované varianty (např. 9 = 10, 24 = 25, 36 = 37, 38–40) budou nejspíš různá konkrétní zadání stejného typu.
- Kritéria zmiňují předměty PVA, APV a PRM, ale varianty 14–27 obsahují úlohu z IAP (Interaktivní aplikace, JavaFX).

### Gaps
- IDE (NetBeans, IntelliJ, VS Code), XAMPP, verze MS Office, internet a vlastní materiály nebo dokumentace: **nic z toho škola veřejně neuvádí**. Je třeba ověřit u vyučujících.
- Vzorová zadání ani bodovací schéma uvnitř jednotlivých úloh nejsou zveřejněné.

## 3. Ústní profilové zkoušky PRM a obecná pravidla, kritéria a termíny

### Takeaway
Povinná profilová část pro IT (EPO/PRM) se skládá z ústní zkoušky **Programovací technologie (APV, PVA, PRM)**, ústní zkoušky **Stavba a provoz PC (HW, OPS, POS)**, **praktické zkoušky**, **ČJL (PP + ÚZ)** a **ANJ (PP + ÚZ)**, pokud si žák zvolí ANJ místo matematiky. Každá ústní zkouška trvá **15 min** a má 25 témat. Odborné ústní zkoušky se hodnotí slovními deskriptory stupňů 1–5, bez bodů.

### Cited Findings
- Tabulka IT: PrgT ÚZ (APV, PVA, EPO/PRM), SpPC ÚZ (HW, OPS, POS), PMZ PRZ (PVA, APV, EPO/PRM), ČJL ÚZ + PP, ANJ ÚZ + PP (*„pokud si žák ANJ zvolí (druhá možnost je matematika)“). Nepovinně lze skládat ANJ (PP + ÚZ). „Ústní zkouška trvá vždy 15 minut.“ — [2027 profilová část](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/09/2027_ProfMatZk_Legionaru.pdf)
- Odborné ústní zkoušky: hodnotí se stupni 1–5 podle slovních popisů (stupeň 1: „ovládá požadované učivo… uceleně a chápe vztahy… samostatně a tvořivě uplatňuje…“). Klasifikaci navrhuje zkoušející, hlasují přítomní členové komise a při rovnosti rozhoduje předseda — [Krit-4ITA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITA.pdf)
- ČJL: PP 120 min, min. 250 slov, výběr z 5 témat, 30 b (min. 12), povolena Pravidla českého pravopisu. ÚZ 15 min + 20 min příprava, 1 kniha ze seznamu 20, 45 b (min. 20). Celkem 75 b (66–75 = 1 … 0–31 = 5), poměr 60 % ÚZ a 40 % PP — [Krit-4ITA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITA.pdf)
- ANJ: PP 90 min (1. část min. 130 slov, 2. část min. 70), 30 b (min. 14), povolen slovník. ÚZ 15 min + 20 min příprava, 1 z 20 zadání, 45 b (min. 20). Celkem 75 b (65–75 = 1 … 0–33 = 5) — [Krit-4ITA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITA.pdf)
- Žák opakuje jen tu část, ve které neuspěl. Uzpůsobení podmínek (PUP, § 20 vyhl. 177/2009 Sb.) může zahrnovat navýšení času na přípravu u praktické i ústní zkoušky — [Krit-4ITA](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/04/Krit-4ITA.pdf)
- **Termíny**:
  - jaro 2024: IT4A praktická 24.–25. 4., ústní 20.–24. 5.; IT4B praktická 22.–23. 4., ústní 27.–31. 5.; podzim 2024: praktická 5. 9., ústní 9. 9. (4ITA) a 10. 9. (4ITB) — [archiv pro-maturanty](https://web.archive.org/web/20241111011058/https://www.ssptaji.cz/pro-maturanty/)
  - 2026: 4ITA praktická 15.–16. 4., ústní 18.–22. 5. 2026; 4ITB praktická 15.–16. 4., ústní 25.–29. 5. 2026 — [TerminyMZ 2026](https://www.prumyslovkajihlava.cz/wp-content/uploads/2026/03/TerminyMZ-po-tridach-2.pdf)
  - 2027: PP ANJ 16. 4., PP ČJ 19. 4., didaktické testy 3.–6. 5., ústní 17.–28. 5. 2027, praktické „od 16. 4. 2027 (zatím nestanoveno)“ — [Maturity](https://www.prumyslovkajihlava.cz/pro-studenty/maturity/)
  - Přihláška: stránka uvádí „do 1. 12. 2025 (jaro) či do 25. 6. 2026 (podzim)“. Text zřejmě nebyl aktualizován na rok 2027 — [Maturity](https://www.prumyslovkajihlava.cz/pro-studenty/maturity/)

### Inferences
- Praktická zkouška probíhá zhruba měsíc před ústními zkouškami, obvykle v polovině dubna, a známku z ní schvaluje komise až v den ústní zkoušky.

### Gaps
- Dobu přípravy u odborných ústních zkoušek (PrgT, SpPC) škola neuvádí, zveřejňuje ji jen u ČJL a ANJ (20 min). Nezveřejňuje ani to, zda se téma losuje a zda má žák k dispozici PC.
- Kritéria a termíny po třídách pro rok 2027 zatím nevyšly. Stránka Maturity odkazuje na kritéria z 04/2026.

## 4. Wayback Machine: starší maturitní stránky SŠPTA (ssptaji.cz)

### Takeaway
Stránky s tématy pro roky **2019–2025** jsou archivované. Samotná témata ale byla (kromě roku 2023) jen jako odkazy na SharePoint, které archivované nejsou a nebyly ověřeny. PDF pro rok 2023 byla přímo na webu, ale Wayback je nemá. Předměty pro IT (Programovací technologie java/EPO, Stavba a provoz PC) jsou od roku 2019 stejné.

### Cited Findings
- Stránky „Témata ústních profilových zkoušek…“: [2019](https://web.archive.org/web/20190824205420/https://www.ssptaji.cz/temata-ustnich-profilovych-zkousek-predmetu-maturitni-zkousky-pro-rok-2019/), [2020](https://web.archive.org/web/20190923091423/https://www.ssptaji.cz/temata-ustnich-profilovych-zkousek-predmetu-maturitni-zkousky-pro-rok-2020/), [2021](https://web.archive.org/web/20220615072502/https://www.ssptaji.cz/temata-ustnich-profilovych-zkousek-predmetu-maturitni-zkousky-pro-rok-2021/), [2022](https://web.archive.org/web/20220615072503/https://www.ssptaji.cz/temata-ustnich-profilovych-zkousek-predmetu-maturitni-zkousky-pro-rok-2022/), [2023](https://web.archive.org/web/20241012063708/https://www.ssptaji.cz/temata-ustnich-profilovych-zkousek-predmetu-maturitni-zkousky-pro-rok-2023/), [2024](https://web.archive.org/web/20241012071135/https://www.ssptaji.cz/temata-ustnich-profilovych-zkousek-predmetu-maturitni-zkousky-pro-rok-2024/), [2025](https://web.archive.org/web/20241012073050/https://www.ssptaji.cz/temata-ustnich-profilovych-zkousek-predmetu-maturitni-zkousky-pro-rok-2025/)
- SharePoint odkazy na témata „java“ (PRM) a Stavba a provoz PC (anonymní přístup neověřen):
  - 2019: java https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EeVFD0to7jJJipjtXuSV6L8BOaEdx5AAn_jEGUfehtvsTQ?e=eTu46e ; SPC https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/ERmeWeYoaOVPt7tYJWS6XH4BqGp5hEsTWsuLXNW1O-ZY9A?e=f1qNpU
  - 2020: java https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EfYiPkYunp1MkSljRAr73tkBzxUKIc5MrTYAIVm3geHvwQ?e=gSsIoa ; SPC https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EQJRYLL_nJpHmylGQAEnHnUBhLg0SdQfqwomOUx2sxyqQA?e=9lTR3t
  - 2021: java https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/ER83odniSLlKlyExOa98Zd4BFJkIcQxqfvYw0I1pkqIflQ?e=fbKBxZ ; SPC https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EYSmdAElOixMiQESbmPhI_ABL09Q4bIJqdwvWo5qte-dZQ?e=1h1gno
  - 2022: java https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EfSrVdu-BU5Ejq2YBnZTwe8BTrZ1cmKraKd_FZzDbZGnzA?e=2Y0BPu ; SPC https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EWI_Hbr2v6lJpLxJMwn669sBzkyxM-PWrnIIjNLz7sgr3Q?e=hQ9naL
  - 2024: java https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EXj_G3a-XHBMmcuTVaTkAZ4Bf8MAZg0G4v4iezsvCXSz9A?e=87MdvB ; SPC https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EZThn5JhQB9HjARLVZ3Un7sBm-cYKLGCJrfNwT3CnlPByg?e=4rGMng
  - 2025: java https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EU9h2e39gH5DlUHldEzAIIkBz__RckicTkYRrhanHW7DAQ?e=ShLMS9 ; SPC https://ssptaji-my.sharepoint.com/:b:/g/personal/kasparek_ssptaji_cz/EVEE1x15yyZEvn3OYzvQU7sBkioMtrh0vWCv0GcDlFGy5w?e=2OwB12
- 2023 (původní URL, ve Wayback 404): `https://www.ssptaji.cz/userfiles/file/Dokumenty/04ProZaky/Maturita/Maturitni-temata/L-IT/2023_MZ_o1820M01_prm.pdf` a `…/2023_MZ_o1820M01_PSPC.pdf`
- Archivovaná stránka „Maturitní zkouška“ (termíny 2024, rozcestník témat 2019–2025): https://web.archive.org/web/20241111011058/https://www.ssptaji.cz/pro-maturanty/ ; profilová část 2025 podle pracovišť: https://web.archive.org/web/20241012071356/https://www.ssptaji.cz/profilova-cast-mz/

### Inferences
- Současný seznam 25 témat Javy a SPC je potvrzený od roku 2025. Starší seznamy by měly jen historickou hodnotu.

### Gaps
- Funkčnost SharePoint odkazů jsem neověřil. Wayback byl během hledání částečně nedostupný, takže výčet archivovaných souborů nemusí být úplný.

## 5. Výukové materiály DUM (VY_32_INOVACE)

### Takeaway
Podle pokynu uživatele (pouze maturita) jen stručně. Škola měla projekt **„Inovace výuky prostřednictvím ICT“, CZ.1.07/1.5.00/34.1009** (2014) s 30 sadami VY_32_INOVACE. Sady relevantní pro PRM jsou Java, řadicí algoritmy, PHP + MySQL, WWW a OS/HW. **Soubory nejsou veřejně dohledatelné a nic se nestahovalo.**

### Cited Findings
- Stránka projektu uvádí číslo CZ.1.07/1.5.00/34.1009, „1 sada = 20 materiálů“, přidáno 21. 8. 2014. Sady pro PRM: 2 Operační systémy pro obor IT, 12 Tvorba WWW stránek, 13 Programování v jazyce JAVA pro začátečníky, 14 Řadicí algoritmy, 15 Programování a vývoj aplikací – PHP a MySQL, 17 Programování a vývoj aplikací, 18 Základy jazyka JAVA, 19 Algoritmy v jazyce JAVA, 28 Software, ochrana a bezpečnost, hardware — [archiv DUM](https://web.archive.org/web/20160517113522/http://www.ssptaji.cz/digitalni-ucebni-materialy-dumy-vytvarene-na-sps-jihlava/)
- Školní Moodle je https://moodle.ssptaji.cz/login/index.php (vyžaduje přihlášení, odkaz je na [homepage](https://www.prumyslovkajihlava.cz/))

### Inferences
- Pro přípravu na maturitu mají DUM z let 2012–2014 jen omezenou hodnotu. Aktuální jsou oficiální seznamy témat výše.

### Gaps
- Na stránce projektu nejsou odkazy na soubory a web hledání (dumy.cz, RVP) nic nenašlo. Na dumy.cz a rvp.cz jsem přímo nehledal, protože práce byla ukončena dřív. Přístup pro hosty na Moodle jsem neověřil (neúplný TLS řetězec).
