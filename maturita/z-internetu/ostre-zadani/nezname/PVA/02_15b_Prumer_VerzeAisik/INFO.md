# PVA 15b – Průměr, verze spolužáka „Aisik“ (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok nelze určit (jen řešení bez screenshotu zadání)) |
| **Předmět** | PVA |
| **Body** | 15b (podle složky `PVA/15b/`) |
| **Typ / ostrost** | Jen řešení spolužáka (přezdívka Aisik), uložené ve složce úlohy Odpory, zadání odvozeno z kódu. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

_Žádný soubor se zadáním v repozitáři není, existuje jen řešení (viz níže)._

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Název aplikace:** jediný skript `Prumer.php`, titulek „Prumer“, bez nadpisu. Úloha je vážený průměr známek (stejná jako `01_15b_VazenyPrumer`), řešená na jedné stránce se session.

**1. Počet známek**
- popisek „Zadejte pocet znamek:“, textové pole a tlačítko pro odeslání (bez vlastního popisku, takže s výchozím textem prohlížeče)

**2. Známky a váhy** (zobrazí se pod prvním formulářem na téže stránce)
- počet se uloží do session
- pro každou známku řádek „Zadej 1. znamku [pole]   Zadej 1. vahu [pole]“, …
- tlačítko „pocitej“

**3. Výsledek**
- „Průměr je: X“, kde X = Σ(známka · váha) / Σ váha (nezaokrouhleno)

**Validace / chybové hlášky:**
- počet známek musí být kladné celé číslo, jinak se vypíše „Zadali jste chybny pocet znamek!“
- známky a váhy se jen převádějí na celá čísla, rozsah se nekontroluje

Soubor ležel v repozitáři ve složce úlohy Odpory (`PVA 02_15B Odpory/VerzeAisik/`), s výpočtem odporů ale nesouvisí. Téměř shodná kopie je v `04_15b_CvicneUlohyPHP/reseni/Prumer.php` (liší se jen komentářem o autorovi).

**Požadavky (shrnutí):**
- zadat počet známek a ověřit, že je kladný
- vygenerovat pole pro známky a jejich váhy, počet udržet v session
- spočítat a vypsat vážený průměr
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/15b/PVA 02_15B Odpory/VerzeAisik/Prumer.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/PVA%2002_15B%20Odpory/VerzeAisik/Prumer.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
