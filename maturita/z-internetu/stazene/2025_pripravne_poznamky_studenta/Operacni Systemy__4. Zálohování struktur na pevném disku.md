# Zálohování
- Zálohování je metoda, díky které jsme schopni zamezit ztrátě dat, při korupci, systémovému selhání.
- Jsou 3 druhy zálohování, tyto zálohy patří buďto do skupiny částečných záloh nebo plná
  > Plná
  > Rozdílová
  > Přírůstková
## Plná
- @ Zazálohuje všechny data na médiu, bez ohledu na předchozí zálohy
- Zálohuje složky, soubory, aplikace atd
- Plná záloha se dá použít i<font color="#ffff00"> pokud neznáme file system </font>nebo na disku je bitlocker. 
	- Poté se zálohuje bit po bitu, jinak se zálohují jen složky a soubory.

- $ Kompresní poměr těchto záloh je okolo 1:2
	- Je možnost nekomprimované verze <font color="#ffff00">bit po bitu</font>.

> Výhody <font color="#ffff00">rychlá obnova</font> při ztrátě dat, protože všechny data jsou už ve struktuře
## Přírůstková
- @ Přírůstková záloha dělá rozdíl mezi nově zálohovaným segmentem a předchozí zálohout. Je to typ částečné zálohy.
- Tento rozdíl je pak uložen jako záloha. 
- Výhoda je malá velikost konsekutivních záloh.
- Kompresní poměr je polovina přírustku :LiArrowRight: 1:2
- ! Při ztrátě jedné zálohy už není možné obnovit plnohodnotnou poslední zálohu. Zálohy jsou na sebe navázané.
## Rozdílová
- @ Rozdílový typ zálohy zálohuje jen rozdíl mezi základním blokem a zálohovaným oddílem. Je to typ částečné zálohy.
- Základní blok je první plná záloha, od které se odvíjí ostatní.
- Při ztrátě zálohy, která není ta základní<font color="#ffff00"> je možné obnovit oddíl plně</font>, protože zálohy na sebe nejsou navázané
- Kompresní poměr je polovina rozdílu :LiArrowRight: 1:2

---
# Datové struktury na disku
- @ Datová struktura na disku popisuje, jak jsou data uložena.
## Disk
- Je medium na které se ukládají data. Flash disk, SSD, HDD, floppy disk
## Partition
- Je to oddíl disku, který je <font color="#ffff00">nezávislý na zbytku disku</font>
## Proč dělit disky na více oddílů
- $ Na jeden oddíl nelze nainstalovat fyzicky 2 operační systémy nebo více File Systémů
- Rychlejší zálohy.
<br/>
## Typy rozkouskování na partitions
- Master Boot Record VS Guid Partition Table![[2. Zavedení OS, Více OS na jednom pevném disku#GPT LiCross MBR| Master Boot Record]]
## Software pro práci s disky
- Gparted
	- Live OS pro dělení a výtváření struktur na disku
- Clone zilla
	- Live Os pro zálohování
	- Umí jen plnou zálohu
- True Image
	- Také Live OS pro zálohování


---
- Co jsou struktury datových uložišť
