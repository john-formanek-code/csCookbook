# PRM (Java) – ZasobnikFronta (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Implementujte abstraktní datové typy zásobník a fronta pro celá čísla.

- **Zásobník** `Stack` (spojový seznam, prvky `Element`): `push`, `pop`, `top`, `isEmpty`, `search`.
- **Fronta** `Queue` (spojový seznam): `add` na konec, `remove` ze začátku, `first`, `last`, `isEmpty` a `priorityAdd`, který vloží prvek na začátek.
- **Obousměrná fronta** `DlQueue` (prvky `DlElement` s odkazy `prev` a `next`): `add`, `remove`, `first`, `last`, `search`.
- **Zásobník v poli** `ArrayStack`: při zaplnění na 70 % se pole zdvojnásobí, při poklesu pod 30 % se zmenší na polovinu.
- **Ošetření chyb:** operace nad prázdnou strukturou vyhodí `NullPointerException` nebo `ArrayIndexOutOfBoundsException` s českou hláškou („Zasobnik je prazdny“, „Fronta je prazdna“).

**Poznámky k řešení:** Testovací `main` chybí, malý test má jen `DlElement`. Chyba: `Queue.priorityAdd` do prázdné fronty nenastaví `last`, takže následné `add` skončí `NullPointerException`. V `ArrayStack` se `isFull` prakticky nikdy nesplní, protože pole se zvětší dřív. V komentáři je datum 05.04.2016.

**Typ (odhad):** procvičovací cvičení na datové struktury (spíš teorie), ne 25b úloha se zpracováním souboru.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Zasobnik_fronta/ArrayStack.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Zasobnik_fronta/ArrayStack.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Zasobnik_fronta/DlElement.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Zasobnik_fronta/DlElement.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Zasobnik_fronta/DlQueue.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Zasobnik_fronta/DlQueue.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Zasobnik_fronta/Element.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Zasobnik_fronta/Element.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Zasobnik_fronta/Queue.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Zasobnik_fronta/Queue.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/Zasobnik_fronta/Stack.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Zasobnik_fronta/Stack.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
