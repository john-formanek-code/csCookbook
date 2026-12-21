# APV 25b – Excel (přípravné zadání „Excel_25b_prepare“)

| | |
|---|---|
| **Rok maturity** | 2016 (docx upraven 26. 2. 2016, tedy příprava na maturitu 2016) |
| **Předmět** | APV |
| **Body** | 25b |
| **Typ / ostrost** | Přípravné (cvičné) zadání 25b z Excelu (docx, původní autor „ucebna“ 2013, naposledy upraveno autorem repozitáře 26. 2. 2016). Žákovo vypracování je v `Excel_25b_prepare.xlsx` s listy Vhodné_Jméno, TOP5, Graf_TOP5, Firma A – USA a Graf Firma A. Chybí zdrojová data `zdroj.txt`. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

- `OSTATNÍ/APV/Excel_25b_prepare.docx`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/OSTATN%C3%8D/APV/Excel_25b_prepare.docx>  
  (commit [0305d71](https://github.com/Ash258/SSPTAJI/commit/0305d711f6f0ff86816eab2c27f48569ef42bfd0) „Add APV practival“)

## Zadání

<!--ZADANI-->
*Přepsáno z dokumentu (Excel_25b_prepare.docx)*

**Situace:** Jste manažer/ka firmy, prodeje stagnují. Připravujete podklady pro schůzku vedení o největších odběratelích. Máte tabulku prodejů vybraných firem po čtvrtletích (leden 2006 až březen 2008) plus prognózu na 2. čtvrtletí 2008. Záporné hodnoty znamenají vrácené dodávky.

**Úkoly (zkráceně):**
1. **List s daty:** nový sešit se souhrnnými informacemi, uložit jako `username_EXCIII_2.xlsx`. Data vložit ze souboru `zdroj.txt` (v repozitáři chybí). Hlavičky čtvrtletí I-06 … IV-08 vytvořit řadou. Řádek s průměrem za čtvrtletí, sloupec s průměrem za firmu a sloupec „celkem“. Řádek „horních 10%“ (desetina součtu). Sloučený nadpis „pohledávky za jednotlivé čtvrtletí (v tis. €)“ (14 b, tučně, šedé stínování). Hvězdička u IV-08 s vysvětlivkou (prognóza). Příčné ohraničení buňky „období/firma“.
2. **Formáty:** vlastní číselné formáty (tisíce s mezerami, záporné červeně s mínusem; „Celkem“ v mil. se 2 des. místy a „mil. €“). Podmíněné formátování hodnot nad hranicí horních 10 % (modře, tučně, bílé stínování). Svislý text čtvrtletí (MS Sans Serif 12, tučná kurzíva). Stínování, zalomení textu, čtvercová buňka A1. Skrytí firem, které hranici nikdy nepřekročily. Ohraničení. Vlastní styl buňky pojmenovaný xname. Vypnutá mřížka a záhlaví. Pozadí listu z obrázku 1×2 px (pruhy). Přejmenování listu, červené ouško, smazání přebytečných listů.
3. **List TOP5** (zelené ouško): propojená kopie tabulky pro firmy A, H, J, U, V. Řádek součtů všech firem „celkem za čtvrtletí“. Kurz € podle ČNB a přepočtená tabulka v Kč. Tabulka podílů v % (2 des. místa). Ověřit, že se změny propisují.
4. **Graf_TOP5** (list grafu): 3D plošný graf s tabulkou dat a klíči legendy, prostorové nastavení X=50°, Y=30°, perspektiva 15°, výška 40 % základny. Bez mřížky, pojmenované osy, jen kladné hodnoty. Modré písmo, značky osy uvnitř, bez pozadí, nápis „Prodeje TOP5“ vlevo, vlastní barvy řad.
5. **List „Firma A – USA“:** tabulka prodejů firmy A v Evropě přepočtených na USD a tabulka prodejů v USA (121; 555; 95; 820; 4023; 4896; 3659; 9506; 12055; 9455).
6. **Graf_Firma A** (list grafu): skupinový sloupcový graf za poslední 4 čtvrtletí, osa v mil. USD, popisky hodnot s 1 des. místem. Výplň sloupců obrázkem mince $ (1 mince = 2 mil. USD, modrý okraj) a € (červený okraj). Pozadí obrázek peněz. Spojnicová řada celkových prodejů v Evropě na vedlejší ose 20–80 mil. EUR se značkou vlajky EU a hladkou tlustou modrou čárou. Popisky os, ohraničení listu.

Dokument obsahuje i vzorové obrázky výsledku („Takto by například mohl vypadat váš výsledek“), které jsou vložené v docx.

Žákovo vypracování: `reseni/Excel_25b_prepare.xlsx` (listy Vhodné_Jméno, TOP5, Graf_TOP5, Firma A – USA, Graf Firma A). Je to .xlsx, tedy bez maker. Neotevíráno v Excelu.
<!--/ZADANI-->

## Řešení

- `OSTATNÍ/APV/Excel_25b_prepare.xlsx` (žákovo vypracování; zkopírováno do `reseni/`)
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/OSTATN%C3%8D/APV/Excel_25b_prepare.xlsx>  
  (commit [0305d71](https://github.com/Ash258/SSPTAJI/commit/0305d711f6f0ff86816eab2c27f48569ef42bfd0) „Add APV practival“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
