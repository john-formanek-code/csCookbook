# PVA 15b – Vážený průměr (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok nelze určit (jen řešení bez screenshotu zadání)) |
| **Předmět** | PVA |
| **Body** | 15b (podle složky `PVA/15b/`) |
| **Typ / ostrost** | Jen žákovo řešení, zadání odvozeno z kódu. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

_Žádný soubor se zadáním v repozitáři není, existuje jen řešení (viz níže)._

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Název aplikace:** nadpis „Vypocet vazeneho prumeru“, titulek „Avarage“ (sic). Tři stránky: `index.html` → `avarage.php` → `result.php`.

**1. Počet známek** (`index.html`)
- fieldset „Zadejte pocet znamek“, číselné pole (min 1, max 10, placeholder „Max: 10“)
- tlačítko „Pokracovat“ (POST na `avarage.php`)

**2. Známky a váhy** (`avarage.php`)
- fieldset „Zadejte hodnoty“, tabulka s tolika řádky, kolik bylo zadáno
- v každém řádku pole pro známku (1–5, placeholder „Zadejte 1. znamku“) a pro její váhu (1–10, placeholder „Zadejte vahu 1. znamky“)
- tlačítko „Pocitej“ (POST na `result.php`)

**3. Výsledek** (`result.php`)
- nadpis „Vypocet prumeru“, text „Výsledný prumer je: X“, kde X = Σ(známka · váha) / Σ váha (nezaokrouhleno)
- odkaz „Zpet“ na `index.html`

**Validace / chybové hlášky:** jen HTML atributy min/max u polí (počet 1–10, známka 1–5, váha 1–10). Na serveru se nic nekontroluje a chybové hlášky nejsou.

Struktura (počet → vygenerovaná pole → výsledek) i autor řešení (podpis „Jonyberry“) jsou stejné jako u řešení úlohy Odpory, takže jde možná o obdobu té úlohy (nejisté).

**Požadavky (shrnutí):**
- formulář pro počet známek
- vygenerovat dvojice polí známka + váha
- spočítat vážený průměr a vypsat ho
- odkaz zpět na začátek
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/15b/VazenyPrumer/avarage.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/VazenyPrumer/avarage.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/VazenyPrumer/index.html`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/VazenyPrumer/index.html>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/VazenyPrumer/result.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/VazenyPrumer/result.php>  
  (commit [3dbeefd](https://github.com/Ash258/SSPTAJI/commit/3dbeefd898ca51af69a6e22439a365651d709004) „Add some PVA 15 points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
