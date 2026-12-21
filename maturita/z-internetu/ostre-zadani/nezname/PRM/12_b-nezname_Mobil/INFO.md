# PRM (Java) – Mobil (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte okenní aplikaci, která simuluje psaní textu na klávesnici starého mobilního telefonu (opakovaným mačkáním kláves).

- **Vstup (GUI):** dvanáct klikacích popisků, které slouží jako tlačítka: `1.,-`, `2ABC`, `3DEF`, `4GHI`, `5JKL`, `6MNO`, `7PQRS`, `8TUV`, `9WXYZ`, `*`, `0`, `#`.
- **Zpracování:**
  - Opakovaný stisk stejné klávesy cyklicky mění poslední znak (A → B → C → A …).
  - Stisk jiné klávesy přidá nový znak.
  - `0` vloží mezeru.
  - `*` přepíná mezi písmeny a číslicemi.
  - `#` potvrdí znak, takže další stisk stejné klávesy přidá nový znak.
- **Výstup:** text na „displeji“ (popisek).
- **Ošetření chyb:** žádné zvláštní.

**Poznámky k řešení:** Z velké části funguje. Chyba: `lastClick` začíná na 0, takže první stisk `0` v režimu písmen se pokusí nahradit poslední znak prázdného displeje a skončí `StringIndexOutOfBoundsException`. Mazání znaků chybí. Jde o přepis cvičení `Mobil` ze složky 17. Tam jsou použita skutečná tlačítka a malá písmena, `*` a `#` mají prohozené role a chyba s nulou se nevyskytuje.

**Typ (odhad):** menší GUI úloha.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/Mobil.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/Mobil.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
