# PRM (Java) – CaesarovaSifra (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte metody pro zašifrování a dešifrování textu Caesarovou šifrou se zadaným posunem.

- **Vstup:** znak (jako `int`) a posun. V řešení jsou to jen parametry metod `sifruj(znak, posun)` a `desifruj(znak, posun)`.
- **Zpracování:** velká písmena `A–Z` a malá `a–z` se cyklicky posunou o daný počet míst v anglické abecedě (modulo 26), ostatní znaky zůstanou beze změny. Dešifrování posouvá o `26 − posun`.
- **Výstup:** zašifrovaný nebo dešifrovaný znak (návratová hodnota).
- **Ošetření chyb:** žádné, rozsah posunu se nekontroluje.

**Poznámky k řešení:** Obsahuje jen dvě statické metody, bez `main`, bez načítání vstupu a bez výpisu. Šifrování znaku funguje správně. `desifruj` ale pro posun větší než 26 nebo záporný vrací nesmyslné znaky, protože zbytek po dělení vyjde záporný. K úplné úloze chybí zpracování celého textu nebo souboru.

**Typ (odhad):** menší procvičovací úloha nebo pomocná část. Jako 25b úloha by nejspíš šifrovala vstupní soubor do výstupního.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Ceasar/Caesarova_sifra.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Ceasar/Caesarova_sifra.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
