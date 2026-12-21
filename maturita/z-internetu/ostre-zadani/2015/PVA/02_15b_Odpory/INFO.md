# PVA 15b – Výpočet odporů (PVA_15_02_Odpory)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 15b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_15_02_Odpory/odpory.php` (stejná adresa na obou screenshotech) |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/15_02_odpory/odpory_15b.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/15_02_odpory/odpory_15b.php>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/ZADANI/15_02_odpory/odpory.bmp` → uloženo jako `odpory.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/15_02_odpory/odpory.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/ZADANI/15_02_odpory/odpory2.bmp` → uloženo jako `odpory2.png` (bezeztrátový převod BMP 1280×1024 na PNG, originál má 3,9 MB)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/15_02_odpory/odpory2.bmp>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

> `odpory_15b.php` leží přímo ve složce se zadáním, je psaný v PSPadu s kódováním windows-1250 ve stylu učitelových skriptů. Nejspíš jde o referenční řešení (učitelovo nebo staršího ročníku), nikoli o žákovo řešení. Uloženo jako data, nespouštěno.

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** nadpis i titulek okna „Vypocet odporu“. Obě obrazovky běží na jednom skriptu `odpory.php` (adresa se nemění).

**1. Počet odporů** (`odpory.png`)
- fieldset „Vyber pocet odporu“, popisek „Pocet odporu:“, textové pole, tlačítko „Odeslat“

**2. Hodnoty a zapojení** (`odpory2.png`, zde pro 2 odpory)
- fieldset „Zadani hodnot odporu a vyber razeni“
- pro každý odpor řádek s trojmístným pořadím a textovým polem: „Odpor: 001“, „Odpor: 002“, …
- nadpis „Zapojeni odporu“ a radio „Seriove“ (výchozí, zaškrtnutý) a „Paralelni“
- tlačítko „Pocitej“

**Výsledek:** v roce 2015 není výsledná stránka zachycena. Podle screenshotů z roku 2016 se vypíše „Vysledny odpor je: 40“ (pro 2015 nejisté).

**Validace / chybové hlášky:** na screenshotech nejsou vidět. Červené poznámky nejsou.

**Soubor `odpory_15b.php`** (windows-1250, PSPad) řeší stejnou úlohu jednodušeji a vypadá jinak než screenshoty: vše v jednom formuláři, pole se jmenují „R1“, „R2“, …, zapojení se vybírá přes `<select>` „Sériově“/„Paralelně“ místo radia. Výsledek vypíše jen při vyplnění všech polí: „Výsledný odpor sériového zapojení je: X Ω“, resp. „Výsledný odpor paralelního zapojení je: X Ω“. Není to tedy kód aplikace ze screenshotů, spíš starší vzor (nejisté).

**Požadavky (shrnutí):**
- formulář pro zadání počtu odporů
- vygenerovat daný počet vstupních polí („Odpor: 001“ …) a volbu sériové / paralelní zapojení
- sériově: R = R1 + R2 + … + Rn
- paralelně: 1/R = 1/R1 + 1/R2 + … + 1/Rn
- vypsat výsledný odpor
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/15b/PVA 02_15B Odpory/Choice.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2002_15B%20Odpory/Choice.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/PVA 02_15B Odpory/Resistance.html`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2002_15B%20Odpory/Resistance.html>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/PVA 02_15B Odpory/Result.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2002_15B%20Odpory/Result.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/prakticka_zadani_2016/` (obsah ověřen jako shodný s gitovými bloby).
