# PRM (Java) – BinarySum (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Navrhněte a naprogramujte konečný automat, který sečte dvě binární čísla stejné délky. Automat čte dvojice bitů (vždy jeden bit z každého čísla) od nejnižšího řádu a má stavy *bez přenosu*, *s přenosem*, *konec* a *chyba* (výčtový typ `Stavy`).

- **Vstup:** dva řetězce přímo v kódu (testovací data), např. `_010101111110101010` a `_011001100101011010`. Znak `_` na začátku slouží jako koncová značka: dvojice `__` znamená konec vstupu.
- **Zpracování:** pro dvojice `00`, `01`, `10` a `11` vypíše bit součtu a přejde do odpovídajícího stavu. Na dvojici `__` vypíše případný poslední přenos a přejde do stavu *konec*.
- **Výstup:** binární součet na konzoli.
- **Ošetření chyb:** neplatná dvojice znaků přepne automat do stavu *chyba*. Pokud automat na konci není ve stavu *konec*, vypíše „Chyba na vstupu“.

**Poznámky k řešení:** Sčítání s přenosem přes stavy funguje správně, výsledek se ale vypisuje od nejnižšího řádu, tedy pozpátku. Autor to sám uvádí v komentáři („Vypisuje pozpátku. Je potřeba upravit…“): bity se mají skládat do řetězce a ten se na konci obrátí. Řešení tedy není dokončené.

**Typ (odhad):** menší procvičovací úloha (konečný automat), ne 25b úloha se zpracováním souboru.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/BinarySum/BinScit.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/BinarySum/BinScit.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)
- `PRAKTICKÁ/PRM/BinarySum/Stavy.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/BinarySum/Stavy.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
