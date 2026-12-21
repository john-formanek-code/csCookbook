# PRM (Java) – FourDigits (odvozeno z řešení)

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

**Zadání (rekonstrukce):** Vytvořte okenní hru se čtyřmístným číslem. Hráč nastaví posuvníky čtyřmístné číslo a program vylosuje 23 různých náhodných čísel 0–9999. Hráč vyhraje, pokud je jeho číslo mezi nimi.

- **Vstup (GUI):** čtyři svislé `JSlider` 0–9, jeden pro každou cifru (hodnota se ukazuje v popisku pod posuvníkem), a tlačítko „ROLLUJ“.
- **Zpracování:** složí číslo z cifer a vygeneruje 23 navzájem různých náhodných čísel 0–9999; opakující se čísla generuje znovu. Pak zjistí, zda je mezi nimi číslo hráče.
- **Výstup:** popisek „Vygenerovana cisla:“ se seznamem čísel a výsledek „Vyhral jsi!“ nebo „Prohral jsi!“.
- **Ošetření chyb:** kontroluje rozsah 0–9999 s hláškou „Spatne zadano“. Posuvníky ale jinou hodnotu nastavit nedovolí, takže se hláška nikdy nezobrazí.

**Poznámky k řešení:** Řešení vypadá úplné. Třída se jmenuje `_FourDigits`, soubor ale `FourDigits.java`, takže by ji bylo nutné přejmenovat. Seznam čísel končí čárkou navíc.

**Typ (odhad):** menší GUI úloha (Swing, NetBeans).
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/FourDigits.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/FourDigits.java>  
  (commit [3941ebc](https://github.com/Ash258/SSPTAJI/commit/3941ebc5533a4ee2187cb8ddba1fd2614442c2ea) „Add PRM source files“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
