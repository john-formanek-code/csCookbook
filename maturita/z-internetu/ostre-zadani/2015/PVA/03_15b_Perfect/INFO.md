# PVA 15b – Dokonalá čísla (PVA_15_03_Perfect)

| | |
|---|---|
| **Rok maturity** | 2015 (cesta `maturita2015/` v adresním řádku screenshotů) |
| **Předmět** | PVA |
| **Body** | 15b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2015/…`); screenshoty pořídil zřejmě starší ročník (Windows XP + Firefox 3), uloženy ve složce `PVA/Zadání/ZADANI/`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | `http://192.168.221.4/maturita2015/PVA_15_03_Perfect/perfect.php` |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/ZADANI/15_03_perfect/perfect.jpg`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/ZADANI/15_03_perfect/perfect.jpg>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** nadpis „Vypocet abundantnich, perfeknich a deficientnich cisel“ (sic, „perfeknich“), titulek okna/záložky „Vypocet dokonalych cisel“. Skript `perfect.php`.

**Formulář** (`perfect.jpg`, jediná zachycená obrazovka)
- fieldset „Zadani parametru“
- popisek „Horni mez:“ a textové pole
- zaškrtávací políčka (checkbox) „Abundantni cisla“, „Perfekni cisla“, „Deficientni cisla“; žádné není předem zaškrtnuté
- tlačítko „Vypocitej“

**Výsledek:** v roce 2015 není zachycen. Podle screenshotů z roku 2016 se pro každý zaškrtnutý typ vypíše řádek se seznamem čísel, např. „Perfekni cisla: 6,“ (pro 2015 nejisté).

**Validace / chybové hlášky:** na screenshotu nejsou vidět. Červené poznámky nejsou.

**Pojmy** (doplněno, ne ze screenshotu): s(n) je součet vlastních dělitelů čísla n (bez n samotného). Číslo je abundantní, když s(n) > n, perfektní (dokonalé), když s(n) = n, a deficientní, když s(n) < n.

**Požadavky (shrnutí):**
- formulář s horní mezí a třemi checkboxy pro typ čísel
- pro čísla až do horní meze spočítat součet vlastních dělitelů a zařadit je
- vypsat seznamy jen pro zaškrtnuté typy
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/15b/PVA 03_15B Perfect/Perfect.html`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2003_15B%20Perfect/Perfect.html>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/PVA 03_15B Perfect/Vyhodnot.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2003_15B%20Perfect/Vyhodnot.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/prakticka_zadani_2016/` (obsah ověřen jako shodný s gitovými bloby).
