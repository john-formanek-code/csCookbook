# PRM (Java) – HornerovoSchema (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte okenní aplikaci, která Hornerovým schématem spočítá hodnotu polynomu 3. stupně `a3·x³ + a2·x² + a1·x + a0` v bodě `x0` a zobrazí celou tabulku schématu.

- **Vstup (GUI):** pět textových polí s reálnými čísly: `X0` a koeficienty u `X^3`, `X^2`, `X^1`, `X^0`. Tlačítka „Pocitej“ a „Reset“.
- **Zpracování:** postupně počítá `b3 = a3`, `x0·b3`, `b2 = a2 + x0·b3` a tak dál až k `P(x0)`.
- **Výstup:** mezivýsledky v popiscích tabulky (2. řádek součiny, 3. řádek součty). Poslední součet je hodnota polynomu.
- **Ošetření chyb:** pole s nečíselným vstupem zčervená a zobrazí se hláška („Zadej hodnotu x.“, „Zadej cislo x^3“ atd.). „Reset“ vymaže vstupy i výsledky.

**Poznámky k řešení:** Řešení funguje. Jde o vlastní přepis („Moje“) cvičení `Horner` ze složky 17 (MersPrime.jar). Zelené pozadí výsledku se nezobrazí, protože `JLabel` není neprůhledný (`opaque`). Třída se jmenuje `_HornerMoje`, soubor `HornerMoje.java`.

**Typ (odhad):** menší GUI úloha.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/HornerMoje.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/HornerMoje.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
