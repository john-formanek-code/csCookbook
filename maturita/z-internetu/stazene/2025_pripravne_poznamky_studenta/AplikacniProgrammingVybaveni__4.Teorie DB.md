- [[Teorie DB Vizualizace.canvas|Vizualizace]]
## Databáze
- ukládá uspořádaná data
- [[5.SQL#SŘBD]]
## E/R model
Velmi podobné k sekci [[5.SQL#Databáze]]
![[5.SQL#Databáze]]

--- 
- Všechny hodnoty sloupce musí být stejného datového typu
### Entita
- ![[5.SQL#Entita]]
### Atributy
- Jsou to sloupce v DB
---
## Relační algebra
- Teoretický základ dotazů v relačních databázích
- [[338_Relační algebra1.pdf]]
### Množinové operace
#### Sjednocení
- Full join
- získat všechno
#### Průnik
- Společné hodnoty
- Inner join
### Rozdíl
- Všechny hodnoty, které nejsou společné
- Ale jen z tabulky A
#### Kartézský součin
- Kombinace všeho ze vším z druhé tabulky
#### Projekce
- Jen některé atributy
#### Selekce
- Omezení (Where)
#### Spojení - Join
- Cross join - [[#Kartézský součin]]
- Inner join
	- Nejčastější
	- Rovnost primary key a foreign key
- Natural Join - Inner join, ale podmínka pro spojení se vygeneruje automaticky
- Outer Join - Pokud není nalezeno spojení z A do B tak se doplní NULL za množinu B
- Full Outer Join - Outer join ale doplňuje NULL za A i B
- Left/Right Join  - Outer Join
---
## Relační Kalkul
- Říká co se má zjistit z databáze, ==ne jak se to má zjistit==
- Používá formální neprocedurální znaky
- [[Relační_kalkul.pdf]]
### Predikátory
- ^ AND
- V OR
- \~ NOT
### Kvantifikátory
- Obracene E - Existuje
- Obracene A - Pro všechny
## Normalizace
### První normalizační formulář
- V každém průsečíku řádku a sloupce je právě jen jedna hodnota a ne seznam hodnot
### Druhý normalizační formulář
- Každý sloupec je závislý na celém primárním klíči a ne jenom na jeho části(když je víc jak jeden sloupec primární klíč)
- Platí jen pro sloupce, které nejsou část primárního klíče
### Třetí normalizační formulář
- Sloupce které nejsou primární klíč musí být na sobě nezávislé