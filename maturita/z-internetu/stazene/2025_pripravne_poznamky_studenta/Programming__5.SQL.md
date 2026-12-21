## Databáze
- @ Souhrn strukturovaných dat
- Obsahuje ==tabulky==, ve kterých jsou ==ukládány data==
- V ==tabulkách jsou jednotlivé záznamy==([[#Entita]])
### Entita
- Je objekt který je ukládán do tabulek
- Je to záznam v tabulce
- ?? ''Řádky v tabulce'' - Je záznam ne Entita asi
---
Atributy
#### Primární klíč
- Každá entita ho má a  je jeho unikátní identifikátor
- Může to být jeden nebo více sloupců
- A hodnoty nesmí být NULL
#### Foreign key
- Používá se k propojení tabulek
- Je to primární klíč v cizí tabulce
- Můžou být NULL
#### Unique
- Záznam musí být unikátní a nesmí se opakovat v sloupci tabulky
#### NULL/NOT NULL
- Určuje jestli data musí nebo nemusí mít nějakou hodnotu
### Kardinalita v DB
#### 1 - 1
- Každá entita z tabulky A je propojena s jedním záznamem v tabulce B
#### 1 - N
- Každá entita z A může být propojena s více než jedním záznamem z B
#### N - M
- V databázi se toto nesím objevit
	- Tato kardinalita se řeší přidání další tabulky, která z toho udělá 2x [[#1 - N]]
## SŘBD
- Systém Řízení Báze Dat
- Umožňuje manipulaci s daty, zabezpečení
- Kontroluje Integritu dat
	- Duplicitní primární klíče
	- Reference na nic([[#Foreign key]] odkazuje na [[#Primární klíč]], který neexistuje)
### Služby SŘBD
- Definice dat
	- Definování a ukládání dat
- Údržba dat
	- Vyhrazuje záznamy
- Manipulace s daty
	- Přidávání, odebírání, aktualizace dat
- Zobrazování dat
- Integrita a zabezpečení
### Architektury SŘBD
- Centralizované
- PC
- ==klient - server==
- distribuované
### Referenční integrita
- Pomáhá udržovat vztahy mezi daty
- Aktualizace polí - aktualizuje pole pokud na ně primární klíč odkazuje
- Odstranění polí - odstraní pole -||-
## SQL
* @ Jazyk, který se používá pro práci s daty v databázi a upravovat a přidávat tabulky
### Zástupné znaky
- % - zastupuje libovolnýpočet znaků
- _  - zastupuje jeden znak
### Struktura SQL příkazu
```
SELECT - Co bude zobrazovat ;
FROM - Odkud budou brát data
WHERE - Filtruje řádky
Group By - Seskupuje záznamy podle kriteria
HAVING - Podmínka pro Group BY
ORDER BY - Řadí záznamy
```
### Select
-  Je povinný příkaz v SQL dotazu
-  Parametry
	* * - jsou všechny sloupce
	* Výraz - Funkce(Agregační, spoujující)
	* Distinct - Bez duplicity
	* As - Určí jméno pro sloupec ve výsledku
```
Select Distinct(z.jmeno) as 'Jmena zamestnanců'
From Zamestnanci z
```
### From
- Je povinný příkaz
- Říká z jakých tabulek budeme data tahat
- Dají se <font color="#ffff00">propojovat tabulky</font>, pomocí joinů
### Where
- Nepovinný
- Podmínka - Filtruje všechny řádky
- Nelze použít agregační funkci
- Operátory - Logické
	- AND
	- OR
	- NOT
- Operátory - Početní
	- >/>=
	- </=
	- =
	- Between
- Operátory - Textové
	- Like
### Group by
- Nepovinný
- Sloučí sloupce
```
Select z.oddeleni, count(z.jmeno)
from Zamestnanci z
Group by z.oddeleni
Having count(z.jmeno) > 5
```
### Having
- Nepovinný, vyžaduje použítí [[#Group by]]
- Filtruje skupiny
- Operátory stejné jako v [[#Where]]
- Lze použít agregační funkci
### Order by
- Řadí data
- Ascending, Descending
### Create
	 Vytváří databzový objekt
> Create DATABASE
 Create Domain
 Create Table
 Create View
 
#### Speciální atributy create
- Primary key - Primární klíč
- Foreign key - Cizí klíč
- Unique - Musí být unikátní
- NULL/NOTNULL - Může mýt hodnotu NULL
- Check/Enum - Výčet hodnot
- Auto_Increment/Identity - automatické říslování
### Alter
- Změna struktury
> Přidat/Odstranit sloupec
> Přidat/Odstranit omezení
> Nastavit výchozí hodnotu

### Drop
- Odstraní objekt
> Drop Database
> Drop Domain
> Drop Table
> Drop View

	Drop Table Zamestnanci

### Insert
- Přidává hodnotu do tabulky
> Insert Into (jmeno tabulky)
> Values (Seznam hodnot);

	Insert Into Zamestnanec
	Values ('Z1','Ludek', 'Topinka', 'U topinky 36');
### Update
- Aktualizuje data v tabulce
> Update (Jmeno tabulky)
> Set (Nazev sloupce)=(hodnota)
> [Where (podmínnka)]

	Update Zamestnanec
	Set plat=plat*1,3
### Delete
- Odstranuje data z tabulky
> Delete from (Jmeno tabulky)
> [Where(podmínka)]

	Delete from Prohlídka

## MDL
- Zajišťuje integritu dat
### Insert
- Přidá data do tavulky

```
INSERT INTO dbo.mytable
values
(1,'Ludek', 'Topinka'),
(2,'Zdenda', 'Krejcar');
```
### Update
- Updatuje data v tabulce
```
UPDATE dbo.mytable
SET cost = cost * 1.15
WHERE id = 5;
```
### Delete
- Odstraní data z tabulky
```
DELETE FROM dbo.mytable
WHERE id = 8;
```