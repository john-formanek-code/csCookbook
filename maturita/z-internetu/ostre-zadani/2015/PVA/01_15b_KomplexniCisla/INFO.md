# PVA 15b – Převody komplexních čísel (PVA_15_01_Complex)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 15b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_15_01_Complex/complex.php` (stejná adresa na všech třech screenshotech) |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/15_01_complex/complex.jpg`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/15_01_complex/complex.jpg>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/ZADANI/15_01_complex/Algebraicky.jpg`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/15_01_complex/Algebraicky.jpg>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/ZADANI/15_01_complex/Goniometricky.jpg`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/15_01_complex/Goniometricky.jpg>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** nadpis „Prevody komplexnich cisel“, titulek okna/záložky „Komplexni cisla“. Všechny obrazovky běží na jednom skriptu `complex.php` (adresa se nemění).

**1. Výběr převodu** (`complex.jpg`)
- fieldset „Vyber typ prevodu“
- přepínače (radio): „Algebraicky -> Goniometricky“ (výchozí, zaškrtnutý) a „Goniometricky -> Algebraicky“
- tlačítko „Pokracovat“

**2a. Algebraický tvar → goniometrický** (soubor `Goniometricky.jpg`)
- fieldset „Algebraicky -> Geometricky“ (sic, „Geometricky“ místo „Goniometricky“)
- textová pole „Realna cast :“ a „Imaginarni cast :“, tlačítko „Vypocitej“

**2b. Goniometrický tvar → algebraický** (soubor `Algebraicky.jpg`)
- fieldset „Geometricky -> Algebraicky“
- textová pole „Absolutni hodnota :“ a „Uhel :“, tlačítko „Vypocitej“

Názvy obrázků označují cílový tvar: `Algebraicky.jpg` ukazuje převod *na* algebraický tvar, `Goniometricky.jpg` převod *na* goniometrický.

**Výsledek:** v roce 2015 není výsledná stránka zachycena. Podle screenshotů téže aplikace z roku 2016 se vypíše jeden řádek, např. `23 + 312 i = 312.847 * (cos(85.784) + i*sin(85.784))` (pro 2015 nejisté).

**Validace / chybové hlášky:** na screenshotech nejsou vidět. Červené poznámky na screenshotech nejsou.

**Požadavky (shrnutí):**
- úvodní formulář se dvěma radio volbami typu převodu a tlačítkem „Pokracovat“
- podle volby zobrazit formulář pro algebraický tvar (reálná a imaginární část), nebo pro goniometrický tvar (absolutní hodnota a úhel)
- algebraický → goniometrický: |z| = √(a² + b²), úhel φ (ve stupních podle výsledku z roku 2016)
- goniometrický → algebraický: a = |z|·cos φ, b = |z|·sin φ
- vypsat výsledek ve tvaru rovnosti obou zápisů
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/15b/PVA 01_15B KomplexniCislo/AlgebraicToGoniometric.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2001_15B%20KomplexniCislo/AlgebraicToGoniometric.php>  
  (commit [7698349](https://github.com/Ash258/SSPTAJI/commit/7698349e8d1019a865dfae0fa8a0d300638d7b9e) „Refactor and Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/PVA 01_15B KomplexniCislo/Complex.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2001_15B%20KomplexniCislo/Complex.php>  
  (commit [7698349](https://github.com/Ash258/SSPTAJI/commit/7698349e8d1019a865dfae0fa8a0d300638d7b9e) „Refactor and Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/PVA 01_15B KomplexniCislo/GoniometricToAlgebraic.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2001_15B%20KomplexniCislo/GoniometricToAlgebraic.php>  
  (commit [7698349](https://github.com/Ash258/SSPTAJI/commit/7698349e8d1019a865dfae0fa8a0d300638d7b9e) „Refactor and Add some PVA 15 points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/prakticka_zadani_2016/` (obsah ověřen jako shodný s gitovými bloby).
