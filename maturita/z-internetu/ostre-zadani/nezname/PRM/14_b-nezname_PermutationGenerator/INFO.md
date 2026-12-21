# PRM (Java) – PermutationGenerator (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok neuveden; archiv maturity 2016) |
| **Předmět** | PRM |
| **Body** | neuvedeno |
| **Typ / ostrost** | Ve složce `PRAKTICKÁ/PRM` je jen řešení (žáka nebo spolužáků), zadání se odvozuje z kódu. Ostrost nepotvrzena: může jít o přípravu na praktickou maturitu. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

_Žádný soubor se zadáním v repozitáři není, existuje jen řešení (viz níže)._

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

**Zadání (rekonstrukce):** Vytvořte generátor náhodné permutace čísel `1…n` a porovnejte tři postupy. Navíc vytvořte rekurzivní „chrlič“, který rozvine řetězec podle vzoru.

- **Permutace:**
  1. hrubá síla: generuje náhodné číslo tak dlouho, dokud se už vyskytuje ve vygenerované části,
  2. pole výskytů: použitá čísla si značí v poli `boolean`,
  3. dva průchody: pole naplní `1…n`, pak každý prvek prohodí s prvkem na náhodné pozici.
- **„Chrlič“ `generate(String)`:** rozvine vzor, ve kterém číslice `k` … `;` znamená „uzavřený úsek zopakuj k-krát“. Vzory se dají vnořovat, např. `"32ab;c;"`.
- **Výstup:** `main` vytvoří permutaci 255 prvků a vypíše ji před a po `twoPasses()` ve tvaru `[a, b, …, ]`. Testy chrliče jsou zakomentované.
- **Ošetření chyb:** žádné.

**Poznámky k řešení:** Metody fungují. „Dva průchody“ prohazují s libovolnou pozicí v poli, takže permutace nejsou rovnoměrně rozdělené jako u Fisherova–Yatesova algoritmu. Chrlič zvládne jen jednociferný počet opakování a na konci každé úrovně rekurze přidá mezeru navíc. Pole `permutation` je statické, takže ho sdílejí všechny instance. V komentáři je datum 03.04.2016.

**Typ (odhad):** menší procvičovací úloha na algoritmy, ne 25b úloha se zpracováním souboru.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/PermutationGenerator.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/PermutationGenerator.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
