# PVA 10b – sada cvičných SQL dotazů (SQL_dotazy.txt)

| | |
|---|---|
| **Rok maturity** | nezname (rok nelze určit (jen řešení bez screenshotu zadání)) |
| **Předmět** | PVA |
| **Body** | 10b (podle složky `PVA/10b/`) |
| **Typ / ostrost** | Textový seznam SQL úloh (10 kategorií) s žákovými odpověďmi; originál cp1250, přiložena i UTF-8 kopie. Nejspíš učitelova sada cvičných dotazů pro 10b SQL úlohu. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/10b/SQL_dotazy.txt`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/SQL_dotazy.txt>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)

## Zadání

<!--ZADANI-->
*Přepsáno z textového souboru (seznam úloh s žákovými odpověďmi)*

`SQL_dotazy.txt` (cp1250; UTF-8 kopie `SQL_dotazy.utf8.txt`) je sada **asi 100 SQL úloh v 10 kategoriích**. Pod každou úlohou je žákův SQL dotaz. Pracuje se s „cvičnou“ DB o tabulkách `Osoba`, `Auto`, `Film`, `kniha` a vazbách `ma_vypujcenu`, `videl`, `je_ridicem`, což je jiná DB než Telefonní seznam z ostrého 10b zadání.

| Kat. | Název | Počet úloh | Příklad |
|---|---|---|---|
| 01 | Jednoduché dotazy s klauzulí WHERE | 13 | Zobraz jmeno, prijmeni a login všech osob, které žijí ve městě: Hradek |
| 02 | Složitější dotazy s klauzulí WHERE | 11 | Zobrazte jméno, příjmení a datum narození všech žen, které jsou narozeny mezi 01.01.2000 a 24.3.2014 |
| 03 | Dotazy s negací | 17 | Zobrazte název, režiséra a rok vydání u všech filmů, které nerežíroval Karel Zeman |
| 04 | Dotazy s klauzulí BETWEEN … AND | 6 | Zobrazte SPZ, značku a rok výroby všech aut v DB, která byla vyrobena mezi roky 2006 a 2008 |
| 05 | Dotazy s klauzulí LIKE | 8 | Zobrazte jméno a přijmení všech osob, jejichž přijmení začíná na písmeno C |
| 06 | Dotazy s agregačními funkcemi | 14 | Zobrazte kolik knih v DB je od autora: "Shakespeare William" |
| 07 | Spojování tabulek | 5 | Zobrazte jméno a přijmení všech osob, které řídí auto značky Skoda |
| 08 | Vkládání dat | 8 | Do tabulky Auto vložte nový záznam: … |
| 09 | Mazání dat | 6 | Z tabulky Auto smažte záznam jehož SPZ je: 0B1 32-25 |
| 10 | Úprava dat | 12 | Všem osobam ktere se jmenuji: Abel změňte pohlavi na 'Zena' |

Počty jsou přibližné, spočítané strojově. Úplné znění je v souboru.

Odhad: cvičná sada od vyučujícího (systém „kategorie → úloha“ vypadá jako školní cvičebnice nebo Moodle). Ostrá 10b úloha 2016 (viz `2016/PVA/10_10b_SQL_TelefonniSeznam`) měla stejné typy dotazů, ale nad DB Telefonní seznam.
<!--/ZADANI-->

## Řešení

_V repozitáři žádné řešení k této úloze není._
