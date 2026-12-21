# PRM (Java Swing) – „VykradenoZjaru“: dekompilované cvičné GUI úlohy z MersPrime.jar (odvozeno z řešení)

| | |
|---|---|
| **Rok maturity** | nezname (rok neuveden) |
| **Předmět** | PRM |
| **Body** | neuvedeno |
| **Typ / ostrost** | Všech 44 tříd bylo dekompilováno (JD-Core) z jednoho JARu `G:\DOWN\MersPrime.jar` (commit „Add java classes decompiled from JAR“). Jde o cvičné Swing aplikace, nejspíš staršího žáka. Patří sem i `Generator/GeneratorZkouseniPRM.java`, náhodný „losovač“ žáka a čísla ústní otázky 1–26, a `PrevodyGIFTGeneratorGUI.java`, generátor Moodle GIFT testů na převody soustav. Žádný seznam praktických úloh neobsahují. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |


## Soubory zadání v této složce

_Žádný soubor se zadáním v repozitáři není, existuje jen řešení (viz níže)._

## Zadání

<!--ZADANI-->
*Odvozeno z řešení (neověřené zadání)*

Sada drobných cvičných okenních aplikací (Swing, NetBeans GUI builder). Každá podsložka odpovídá jednomu cvičení se zadáním typu „Vytvořte okenní aplikaci, která…“. Pokud není uvedeno jinak, nečíselný vstup obarví textové pole červeně nebo vypíše „Chyba“.

| cvičení | odvozené zadání | GUI prvky |
|---|---|---|
| Adresar | Adresář kontaktů (jméno, příjmení) s přidáváním, odebíráním a procházením dokola. Při spuštění se seznam načte ze serializovaného souboru `DB.bin` a při zavření okna se do něj uloží; když zápis selže, zobrazí se „Zapis se nezdaril“. | 2× `JTextField` (Jmeno, Prijmeni), tlačítka Pridej, Odeber, `<<`, `>>`, `JLabel` s aktuálním kontaktem |
| Automat | Hrací automat se třemi „kostkami“ 1–6 a počátečním skóre 10. Tři stejné hodnoty skóre ztrojnásobí, dvě zdvojnásobí, jinak se skóre vydělí dvěma. Při skóre 0 hra končí a zobrazí se maximum. | tlačítko Play, 3× `JLabel` s hodnotami, `JLabel` se skóre, `JOptionPane` |
| Calculator | Kalkulačka dvou reálných čísel: součet, rozdíl, součin a podíl. | 2× `JTextField`, 4× `JButton` (Soucet, Rozdil, Soucin, Podil), `JLabel` s výsledkem |
| CifCount | Určí počet cifer celého čísla. Verze 1 vypíše „Jednociferne/Dvojciferne/Viceciferne cislo“, verze 2 přesný počet cifer. | `JTextField`, tlačítko Test, `JLabel` |
| CifSum | Spočítá ciferný součet celého čísla. | `JTextField`, Test, `JLabel` |
| CislaTesty | Otestuje číslo podle zvolené vlastnosti: kladné/záporné/nula, sudé/liché, počet cifer nebo ciferný součet. Vlastnost se ve verzi 1 vybírá z rozbalovacího seznamu, ve verzi 2 přepínači. | `JTextField`, `JComboBox`, nebo 4× `JRadioButton` v `ButtonGroup`, Test, `JLabel` |
| ColorMixer | Míchá barvu RGB třemi posuvníky 0–255 a zobrazuje náhled v panelu. | 3× `JSlider`, popisky Red/Green/Blue, `JPanel` |
| ColorMixer2 | Míchání RGB jedním posuvníkem: přepínač vybere složku a posuvník se nastaví na její uloženou hodnotu. | 3× `JRadioButton`, `JSlider`, `JLabel` s hodnotou, `JPanel` |
| ColorMixer3 | Stejné jako ColorMixer2, ale složka se vybírá zaškrtávacími poli, která se navzájem odškrtávají. | 3× `JCheckBox`, `JSlider`, `JLabel`, `JPanel` |
| ColorMixer_GreyScale | Odstín šedi: posuvník 0–255 nastavuje R = G = B, tlačítko Reset vrátí hodnotu 0. | `JSlider`, `JButton` Reset, `JLabel`, `JPanel` |
| Counter | Počítadlo s tlačítky Pridat, Ubrat a Vynulovat, které zobrazuje text „Kliknuto N krat“. | 3× `JButton`, `JLabel` |
| Counter_Color | Počítadlo v rozsahu −10…10. Panel je azurový pro hodnoty ≤ −4, žlutý pro −3…3 a purpurový pro ≥ 4. | 2× `JButton` (Pridat, Ubrat), `JLabel`, `JPanel` |
| Counter_SliderButton | Počítadlo −10…10 s pojistkou: svislý posuvník 0/1 slouží jako přepínač. „+“ přičítá jen v poloze 1, „−“ odečítá jen v poloze 0. | `JSlider` (0–1), 2× `JButton` (+, −), `JLabel` |
| Equaliser | Dva svislé posuvníky (levý a pravý kanál) se zobrazenými hodnotami. Je-li zaškrtnuto „All“, posouvají se společně o stejný rozdíl a nesmí přesáhnout rozsah. | 2× `JSlider`, 2× `JLabel`, `JCheckBox` All |
| FactorInteger | Rozloží číslo na prvočinitele (`2 * 2 * 5`), pro n < 1 vypíše „nelze“. Číslo se zadává posuvníkem 0–5000 nebo do textového pole. | `JSlider` nebo `JTextField`, Test, `JLabel` |
| Factorial | Spočítá faktoriál zadaného čísla. | `JTextField`, Test, `JLabel` |
| Generator | Nejsou to cvičení, ale pomůcky k výuce. **GeneratorZkouseniPRM** po stisku „Generuj“ náhodně vybere příjmení žáka ze seznamu 14 jmen a číslo ústní otázky 1–26 a vypíše „příjmení : otázka“. Obsahuje skrytý „Cheat mode“: zaškrtávací pole a heslo v textovém poli vynutí konkrétního žáka. **PrevodyGIFTGeneratorGUI** vytvoří soubor s testem pro Moodle ve formátu GIFT. Otázky znějí „Převeďte z … do … soustavy“, čísla jsou náhodná z rozsahu min–max a neopakují se, soustavy jsou 2–16, zápis je v LaTeXu a obsahuje správnou odpověď. Vstupy kontroluje hláškami „NELZE (…)“ a odmítne přepsat existující soubor. | Losovač: `JButton`, `JCheckBox`, `JTextField`, `JLabel`. GIFT: 5× `JSpinner` (Minimum, Maximum, Pocet, Ze soustavy, Do soustavy), `JTextField` Soubor, `JButton` Generovat, `JLabel` se stavem |
| Horner | Hornerovo schéma pro polynom 3. stupně: zadávají se koeficienty a x0, mezivýsledky se zobrazují v needitovatelných polích. Předloha ke složce 08. | 5× vstupní `JTextField`, 7× výstupní `JTextField`, Pocitej |
| KamenNuzkyPapir | Hra kámen–nůžky–papír proti počítači s výsledkem VÝHRA/REMÍZA/PROHRA. Varianta `KNPTS` rozšiřuje hru na „kámen, nůžky, papír, tapír, Spock“, počítá skóre a má tlačítko Reset. | `JComboBox`, `JButton` Hraj (Reset), `JLabel` s tahem PC, výsledkem a skóre |
| KladneZaporne | Určí, zda je číslo kladné, záporné, nebo nula. | `JTextField`, Test, `JLabel` |
| Mobil | Psaní na klávesnici mobilu opakovaným mačkáním: další stisk stejné klávesy mění znak, 0 vloží mezeru, `*` potvrdí znak a `#` přepíná mezi písmeny a číslicemi. Předloha ke složce 12. | 12× `JButton`, `JLabel` jako displej |
| Perfect | Zjistí, zda je číslo dokonalé (součet vlastních dělitelů se rovná číslu). Číslo se zadává posuvníkem 0–5000 nebo do textového pole. | `JSlider` nebo `JTextField`, Test, `JLabel` |
| PolskyRevCalc | Kalkulačka v obrácené polské notaci postavená na vlastním zásobníku (spojový seznam). Umí Push, Pop, + − * /, Pow (druhou mocninu) a Sqrt a průběžně zobrazuje obsah zásobníku. | `JTextField`, 8× `JButton`, `JLabel` se zásobníkem |
| Prime | Zjistí, zda je číslo prvočíslo; číslo se zadává posuvníkem 0–5000 nebo do textového pole. `MersenePrime_Slider` navíc testuje Mersennovo prvočíslo (tvar 2^k − 1 a zároveň prvočíslo). | `JSlider` nebo `JTextField`, Test, `JLabel` |
| Roulette | Ruleta s počátečním bankem 1000. Sází se na číslo, sudé/liché, malá/velká, červená/černá, tucet a sloupec a padá náhodné číslo 0–36. Výplata je 35:1 za číslo, 1:1 za sudé/liché, malá/velká a červená/černá a 2:1 za tucet a sloupec; při nule prohrávají sázky mimo číslo. Sázka vyšší než bank vyvolá hlášku „Nemuzes tolik vsadit“, při banku 0 hra končí. | 5× `JComboBox`, `JTextField` s číslem, 6× `JSlider` (sázky 0–1000), `JButton` Play, `JLabel` s výsledky a bankem |
| Slider_Color | Posuvník 0–10 s tlačítky Min a Max. Panel je modrý pro hodnoty ≤ 5 a červený pro > 5. | `JSlider`, 2× `JButton`, `JLabel`, `JPanel` |
| SudeLiche | Určí, zda je číslo sudé, liché, nebo nula. | `JTextField`, Test, `JLabel` |
| Sum_Button | „Kalkulacka 1“: tlačítka Op1 a Op2 dokola zvyšují operandy 0–9, tlačítko Secti zobrazí součet. | 3× `JButton`, 3× `JLabel` |
| Sum_Slider | Sčítá hodnoty dvou svislých posuvníků. `Sum_Slider` (0–1000) počítá průběžně a panel je modrý pro součet do 1000 a červený nad 1000. `Sum_Slider2` („Kalkulacka 2“, 0–10) sečte až po stisku Secti. | 2× `JSlider`, `JLabel`, `JPanel` nebo `JButton` Secti |
| Vzorecky | Když jsou vyplněna dvě ze tří polí, dopočítá třetí veličinu ze vzorce. `vrm`: ρ = m/V (hustota, hmotnost, objem). `vst`: v = s/t (rychlost, vzdálenost, čas). Výsledek se zvýrazní zeleně, chybný vstup červeně (jen `vrm`), Reset vše vymaže. | 3× `JTextField`, Pocitej, Reset, popisky s jednotkami |

**Poznámky k řešení:** Kód je dekompilovaný (JD-Core), takže chybí původní komentáře. Cvičení vypadají úplná a funkční, jen s drobnými chybami:
- `CifCount_TextField2` vrací pro záporná čísla 1 a `CifSum` je počítá špatně.
- `Factorial` od 21! přeteče rozsah `long`.
- Dělení nulou v `Calculator` vypíše `Infinity`.
- `PolskyRevCalc` u `-` a `/` počítá vrchol zásobníku minus (děleno) druhý prvek, tedy opačně, než je u RPN zvykem.
- V `MersenePrime_Slider` je překlep `</hmml>`.

Složky 08 (Horner) a 12 (Mobil) jsou přepisy zdejších cvičení a metoda `isMersenne` ve složce 13 je odsud zkopírovaná.

**Typ (odhad):** sbírka malých GUI cvičení z hodin PRM, žádná z nich není 25b úloha se zpracováním souboru. Generator jsou pomůcky ke zkoušení, ne cvičení.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PRM/VykradenoZjaru/Adresar/Adresar.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Adresar/Adresar.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Adresar/Kontakt.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Adresar/Kontakt.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Automat/Automat.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Automat/Automat.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Calculator/Calculator.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Calculator/Calculator.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/CifCount/CifCount_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/CifCount/CifCount_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/CifCount/CifCount_TextField2.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/CifCount/CifCount_TextField2.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/CifSum/CifSum_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/CifSum/CifSum_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/CislaTesty/CislaTesty.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/CislaTesty/CislaTesty.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/CislaTesty/CislaTesty2.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/CislaTesty/CislaTesty2.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/ColorMixer/Colormixer.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/ColorMixer/Colormixer.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/ColorMixer2/ColorMixer2.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/ColorMixer2/ColorMixer2.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/ColorMixer3/ColorMixer3.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/ColorMixer3/ColorMixer3.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/ColorMixer_GreyScale/ColorMixer_GreyScale.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/ColorMixer_GreyScale/ColorMixer_GreyScale.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Counter/Counter.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Counter/Counter.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Counter_Color/Counter_Color.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Counter_Color/Counter_Color.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Counter_SliderButton/Counter_SliderButton.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Counter_SliderButton/Counter_SliderButton.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Equaliser/Equaliser.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Equaliser/Equaliser.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/FactorInteger/FactorInteger_Slider.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/FactorInteger/FactorInteger_Slider.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/FactorInteger/FactorInteger_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/FactorInteger/FactorInteger_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Factorial/Factorial_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Factorial/Factorial_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Generator/GeneratorZkouseniPRM.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Generator/GeneratorZkouseniPRM.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Generator/PrevodyGIFTGeneratorGUI.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Generator/PrevodyGIFTGeneratorGUI.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Horner/Horner.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Horner/Horner.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/KamenNuzkyPapir/Choice.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/KamenNuzkyPapir/Choice.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/KamenNuzkyPapir/KNPTS.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/KamenNuzkyPapir/KNPTS.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/KamenNuzkyPapir/KamenNuzkyPapir.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/KamenNuzkyPapir/KamenNuzkyPapir.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/KladneZaporne/KladneZaporne_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/KladneZaporne/KladneZaporne_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Mobil/Mobil.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Mobil/Mobil.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Perfect/Perfect_Slider.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Perfect/Perfect_Slider.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Perfect/Perfect_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Perfect/Perfect_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/PolskyRevCalc/Element.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/PolskyRevCalc/Element.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/PolskyRevCalc/PolskyRevCalc.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/PolskyRevCalc/PolskyRevCalc.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/PolskyRevCalc/Stack.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/PolskyRevCalc/Stack.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Prime/MersenePrime_Slider.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Prime/MersenePrime_Slider.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Prime/Prime_Slider.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Prime/Prime_Slider.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Prime/Prime_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Prime/Prime_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Roulette/Roulette.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Roulette/Roulette.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Slider_Color/Slider_Color.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Slider_Color/Slider_Color.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/SudeLiche/SudeLiche_TextField.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/SudeLiche/SudeLiche_TextField.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Sum_Button/Sum_Button.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Sum_Button/Sum_Button.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Sum_Slider/Sum_Slider.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Sum_Slider/Sum_Slider.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Sum_Slider/Sum_Slider2.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Sum_Slider/Sum_Slider2.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Vzorecky/vrm.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Vzorecky/vrm.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)
- `PRAKTICKÁ/PRM/VykradenoZjaru/Vzorecky/vst.java`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PRM/VykradenoZjaru/Vzorecky/vst.java>  
  (commit [4d9bf6f](https://github.com/Ash258/SSPTAJI/commit/4d9bf6f88bcdd9291ae43cdfa70ebc7ae0ba8105) „Add java classes decompiled from JAR“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PRM/Ash258-SSPTAJI/prakticka_java/` (obsah ověřen jako shodný s gitovými bloby).
