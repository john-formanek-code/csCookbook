# PVA 15b – „Klasickej Ping Pong“ (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok nelze určit (jen řešení bez screenshotu zadání)) |
| **Předmět** | PVA |
| **Body** | 15b (podle složky `PVA/15b/`) |
| **Typ / ostrost** | Jen řešení, zadání odvozeno z kódu. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

_Žádný soubor se zadáním v repozitáři není, existuje jen řešení (viz níže)._

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Název aplikace:** dvě téměř totožné stránky `Ping.php` a `Pong.php` (titulky „Ping - sessions“ a „Pong - sessions“). Úloha procvičuje sessions.

**Obsah každé stránky**
- nadpis „Ping“, resp. „Pong“
- text „Vase udaje jsou:“
- „ID: N“: náhodné číslo 0–1000, vygenerované při první návštěvě a uložené v session
- „Pocet navstev: N“: počítadlo uložené v session, společné pro obě stránky; každé načtení Ping i Pong ho zvýší o 1
- odkaz na druhou stránku („Pong“, resp. „Ping“)
- tlačítko „Reset“ (formulář GET na druhou stránku)

**Chování tlačítka Reset:** smaže ID i počítadlo ze session a přejde na druhou stránku. Tam se vygeneruje nové ID a počítadlo začne znovu od 1.

**Validace / chybové hlášky:** žádné (nejsou tu vstupní pole).

**Požadavky (shrnutí):**
- dvě stránky, které se navzájem prolinkují
- při první návštěvě vygenerovat náhodné ID a uložit ho do session
- počítat návštěvy obou stránek dohromady a zobrazit ID i počet
- tlačítko Reset, které session vynuluje
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/15b/Klasickej_Ping_Pong/Ping.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Klasickej_Ping_Pong/Ping.php>  
  (commit [7698349](https://github.com/Ash258/SSPTAJI/commit/7698349e8d1019a865dfae0fa8a0d300638d7b9e) „Refactor and Add some PVA 15 points“)
- `PRAKTICKÁ/PVA/15b/Klasickej_Ping_Pong/Pong.php`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/15b/Klasickej_Ping_Pong/Pong.php>  
  (commit [7698349](https://github.com/Ash258/SSPTAJI/commit/7698349e8d1019a865dfae0fa8a0d300638d7b9e) „Refactor and Add some PVA 15 points“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
