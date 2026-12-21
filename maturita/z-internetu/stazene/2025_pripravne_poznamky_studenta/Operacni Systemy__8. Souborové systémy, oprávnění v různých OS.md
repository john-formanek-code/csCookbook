# Co to je?
- @ File system je <font color="#ffff00">notace</font>, forma zápisu na fyzické medium ve formě souborů.
- Slouží pro <font color="#ffff00">organizaci, management a ukládání</font> souborů.
- ! File System není stomová struktura, ale notace podle které se vytváří.
## Jednotky File Systému
- Základními jednotkami v Souborových systémech jsou
	- File
	- Cluster
	- Byte 
	- Bit
### File
- @ Soubor je kolekce jedniček a nul, které jsou uspořádané podle jejich formátu. 
- Dohromady<font color="#ffff00"> ukládají nějakou informaci</font>.
- Soubory mají takzvaná metadata
	- Metadata jsou <font color="#ffff00">data o datech</font>
	- Říkají třeba kdy byl soubor vytvořen, kdo ho vytvořil atd
### Cluster
- @ Je to<font color="#ffff00"> nejmenší adresovatelná jednotka</font> na datovém mediu.
- ! V jednom cluteru nemůže být uloženo více než 1 soubor.
	- Proto soubor o 1 byte zabírá na disku 1kB
### Byte
- Je to 8 bitů
### Bit
 - @ Nejmenší jednotka v počítačích
 - 1 nebo 0

# Vlastnosti a technologie
- @ Každý souborový systém má nějaké vlastosti a omezení.
	- Všechny jsou omezeny <font color="#ffff00">Maximální velikostí oddílu, souboru atd.</font>
## Vlastnosti
- Maximální velikost oddílu 
- Maximální velikost souboru
- Maximální délka cesty souboru
## Technologie
- @ Základní technologie FS je žurnálování, oprávnění a šifrování
### Žurnálování
- @ Žurnálování je systém proti korupci souborů při neočekávané chybě nebo výpadku elektřiny.
- FS před začátkem jakékoliv operace <font color="#ffff00">vytvoří log</font>, do kterého <font color="#ffff00">zapíše co bude dělat.</font>
Kroky žurnálování
1. Vytvoření logu
2. Log začátek operace
3. Provést operaci
4. Log konec operace
5. Smazat log
- $ Žurnálování se používá v NTFS, ext4 atd.
---
### Oprávnění v FS
- @ Oprávnění říkají, kdo a jak může se souborem manipulovat
#### NTFS
- RASH :LiArrowBigRight: Read, Archive, System, Hidden
- Read :LiArrowBigRight: Read Only
- Archive :LiArrowBigRight: Soubor potřebuje zálohu
- System :LiArrowBigRight: Systémový soubor
- Hidden :LiArrowBigRight: Skrytý
#### Linux
- Příkazem chmod se mění oprávnění
- Rozděluje se na 3 skupiny
	- Vlastníka souboru
	- Skupinu kde je vlastník
	- Všichni ostatní
- Je <font color="#ffff00">zapasaná pomocí 7 notace</font>
- 4 - Read
- 2 - Write
- 1 - Execute

><font color="#ffff00"> Celé oprávnění vypadá </font>
 - 777 - Všichni můžou všechno
 - 700 - Jen vlastník
 - 764 - Vlastník vše, skupina vše kromě execute, zbytek jen read
# Dělení FS
## Podle použití
- Windows
	- <font color="#ffff00">NTFS - New Technology File System</font>
- Linux
	- <font color="#ffff00">ext4 - Extended File System</font>
- MacOS
	- APFS - Apple File System
- Pro Flash diky
	- <font color="#ffff00">Fat32 - File Allocation Table</font>
	- exFat
## Jestli podporují žutnálování
- NTFS
- ext4
- APFS