# PVA 15b – Dokonalá čísla (PVA_15_03_…)

| | |
|---|---|
| **Rok maturity** | 2016 (cesta `maturita2016/` v adresním řádku screenshotů (ověřeno např. u `PVA_25_01_Eshop/eshop_index.php`)) |
| **Předmět** | PVA |
| **Body** | 15b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2016/…`); screenshoty pořídil autor repozitáře (maturita 2016), některé s jeho červenými poznámkami. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | není vidět (oříznutý screenshot); rok 2016 jen nepřímo: screenshoty jsou ze sbírky autora (maturita 2016), číslováním (Screenshot_8 až 10) navazují na sérii Screenshot_1 až 7 úlohy Odpory a mají stejný vzhled prohlížeče jako Screenshot_1 úlohy Komplexní čísla s adresou `…/maturita2016/PVA_15_01_Complex/complex.php`. Podle analogie s rokem 2015 nejspíš `http://192.168.221.4/maturita2016/PVA_15_03_Perfect/perfect.php` (nejisté). |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/PVA 03_15B Perfect/Zadání/Screenshot_8.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2003_15B%20Perfect/Zad%C3%A1n%C3%AD/Screenshot_8.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 03_15B Perfect/Zadání/Screenshot_9.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2003_15B%20Perfect/Zad%C3%A1n%C3%AD/Screenshot_9.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 03_15B Perfect/Zadání/Screenshot_10.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2003_15B%20Perfect/Zad%C3%A1n%C3%AD/Screenshot_10.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

Identické kopie (stejný git blob) jsou také v:
- <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2003_15B%20Perfect/Zad%C3%A1n%C3%AD/Screenshot_8.png>
- <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2003_15B%20Perfect/Zad%C3%A1n%C3%AD/Screenshot_9.png>
- <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2003_15B%20Perfect/Zad%C3%A1n%C3%AD/Screenshot_10.png>

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** nadpis „Vypocet abundantnich, perfeknich a deficientnich cisel“ (sic). Název skriptu není vidět.

**Formulář** (Screenshot_8 prázdný, Screenshot_9 vyplněný)
- fieldset „Zadani parametru“, popisek „Horni mez:“ a textové pole
- checkboxy „Abundantni cisla“, „Perfekni cisla“, „Deficientni cisla“, tlačítko „Vypocitej“
- příklad: horní mez 25, zaškrtnuto „Perfekni cisla“ a „Deficientni cisla“

**Výsledek** (Screenshot_10): nadpis a pro každý zaškrtnutý typ jeden řádek:
- „Perfekni cisla: 6,“
- „Deficientni cisla: 2, 3, 4, 5, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 19, 21, 22, 23, 25,“

Z výpisu plyne: horní mez se počítá včetně (25 je ve výpisu), číslo 1 se nevypisuje, čísla se oddělují čárkou i za posledním členem a nezaškrtnutý typ (abundantní) se nevypisuje vůbec.

**Validace / chybové hlášky:** na screenshotech nejsou vidět. Červené poznámky nejsou.

**Požadavky (shrnutí):**
- formulář s horní mezí a třemi checkboxy
- pro čísla od 2 do horní meze (včetně) spočítat součet vlastních dělitelů s(n)
- abundantní s(n) > n, perfektní s(n) = n, deficientní s(n) < n
- vypsat řádek „<Typ> cisla: …“ jen pro zaškrtnuté typy

**Rozdíl oproti 2015:** formulář i texty jsou stejné jako v roce 2015; screenshoty 2016 navíc ukazují vyplněný formulář a výsledkovou stránku.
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
