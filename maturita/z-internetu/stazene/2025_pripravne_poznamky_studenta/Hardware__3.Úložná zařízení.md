# !
- ! Nedal jsem sem Dělení disků, ale možná je to součást kapitoly
# Overview
- @ Úložná zařízení jsou média, na která ukládáme data
- [[#Floppy Disk Drive]]
- [[#Hard Disk Drive]]
- [[#Solid State Disk]]
- [[#Flash Disk]]
- [[#RAID]]
- [[#Optická media]]
## Floppy Disk Drive
- Magnetické medium
- 8", 5.25", 3.5"
- Už se nepoužívají
![[Pasted image 20240822084104.png]]
## Hard Disk Drive
- Dobrý poměr cena ku úložné kapacitě
- Velká životnost
- Adresace na disku se dělá pomocí ==CHS (Cylinder, Head, Sector)==
	- Z těchto ==3 údajů se skládá adresa sektoru==
### NCQ
- Native Command Queuing
- Optimalizace čtení dat z disku
	- Pokud data nejsou za sebou disk udělá pořadí ve kterém bude data číst tak aby se disk ==nemusel tolikrát otáčet==. Dělání pořadí trvá taky nějaký čas, takže ==ne vždy je to zrychlení==.
	- Disk bez NCQ přečte data v počadí jak o ně procesor požádal
- ![[Pasted image 20240822085152.png]]
### Záznam dat na HDD
- Data se úkládají na ==magnetické pole==
- 1 a 0 se rozlišuje ==orientací vektoru magnetické indukce==
- Způsoby zápisu LMR, PMR, SMR
#### Longitudinal Magnetic Recording
- Bity jsou ==opačně orientovaná magnetická pole vodorovně s plotnou disku==
- Hustota pouze 150 Gb/inch^2
	- Při vyšší hustotě nejsou jednotlivá pole izolovaná
#### Perpendicular Magnetic Recording
- vektory jsou orientovány ==kolmo na plotnu disku==
- hustota 1TB/inch^2
- ==Disky PMR nahradily LMR==
#### Šindelový zápis
- Zvýšení hustoty zápisu(15%)
- stopy se částečně překrývají
	- před zápisem se musí přečíst data a znovu napsat
	- toto se opakuje až k dosažení dělící stopy
- Nevýhody
	- přeskládání trvá dlouho
### Parametry
- Přenosová rychlost
- Otáčky ploten
	- 7200/min
- Přístupová doba
- Cache
- Doba před poruchou
- S.M.A.R.T
### Rozhraní
- Nepoužívají se
	- ESDI
	- PATA
		- Přinesla DMA - Direct Memory Access
	- SCSI
- Používají se
	- SATA
	- mSata
	- M.2
## Solid State Disk
- Flash paměť
- Nemá pohyblivé součástky
- Výhody
	- Nižší spotřba
	- Kratší přístupové časy
	- Vyšší přenosová rychlost
- Nevýhody
	- Cena
	- Životnost buněk
### M.2
- Vyšší rychlosti
- Připojeno do SATA nebo PCIe
- NVMe - rozhraní pro komunikaci mezi flash pamětí a řadičem
## Flash Disk
- USB bus
- EEPROM
- Pomocí unipolárních tranizistorů
## RAID
- Redundant Array of Inexpensive Disks
- Metoda zabezpečení dat při selhání disku
- Type
	- RAID 0
	- RAID 1
	- RAID 5
	- RAID 6
### RAID 0
- ==Žádna ochrana dat==
- ==Při selhání dat data se stratí==
- Způsoby
	- Linear - Data se zapisují na jeden disk a až je plný tak na druhý
	- Stripping - Data se ukládají na oba disky zároveň
		- Vyšší rychlost
### RAID 1
- Zrcadlení
- Při poruše se data překopírují z kopie
### RAID 5
- Min 3 disky
- Data se zapisují na disky a na poslední se zapíše parita
- Data přežijou vypadnutí 1 disku
![[Pasted image 20240822093811.png]]
### RAID 6
- Stejné jak [[#RAID 5]]
- Používá 2 paritní disky
- Přežije selhání 2 disků
### Oprava disků
- Vymění se disk
- Pole se začne rekonstruovat
- Po rekonstrukci to funguje jako před selháním disku
## Optická media
- Data se čtou pomocí laseru a podle odraz to je 1 nebo 0
### Dělení dle zápisu
- Lisované - ROM
- Zapisovatelné - DVD-R lze zapsat jen jednou
- Přepisovatelné - RW
	- Asi 1000 zápisu před zničením
	- Zápis je pomocí vyšší intenzity laseru. Tím se vrstva zahřeje a roztaví
		- Stálé záření vytvoří krystalickou strukturu
		- Modulace vytvoří amorfní strukturu
### Technologie
- CD - Compact Disk
	- Disk se neotáčí pořád stejně rychle, ale tak aby pod hlavou rychlost byla stejná
	- 780 nm, aperture 0,45
- DVD - Digital Versatile Disk
	- 650nm, aperture 0,6
	- DVD5 - 4,7GB
	- DVD9 - 8,5GB
	- Dvouvrstvé DVD
		- Na jednotlivé vrstvy se zapisuje pomocí jiného zaostření laseru
- HD-DVD
	-  405nm Aperture 0.65
- Blu-Ray Disc
	- 405nm Aperture 0,85
	- Jednovrstvý 25GB
	- Dvouvrstvý 50GB