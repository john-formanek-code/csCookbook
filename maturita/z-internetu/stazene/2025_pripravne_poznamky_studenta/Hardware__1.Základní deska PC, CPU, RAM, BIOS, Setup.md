---
tags:
  - HW
  - CPU
  - Motherboard
  - Ram
  - Bios
  - Setup
  - UEFI
---
 # Overview
-  [[#Základní deska||Základní deska PC]]
- [[#CPU|CPU]]
- [[#RAM]]
- [[#BIOS]]
- [[#Setup]]
## Základní deska
### Co to je a co dělá?
- Základní deska je **základ většiny počítačů**.
- **Propojuje** jednotlivé **komponenty** v počítači.
- Napájí komponenty
### Co obsahuje?
- **chipset**
	- Dnes je integrován na základní desce. V starých počítačích označuje 2 čipy ==northbridge==  a ==southbridge==
	- ![[Pasted image 20240817101911.png]]
	- North bridge - Obsluhuje rychlá zařízení --> CPU, RAM, PCI Express x16
	- South bridge - Obsluhuje pomalejší zařízení --> SATA, USB
- Wifi kartu
- Zvukovou kartu
- Rozšiřující sloty
### Typy základních desek
 - AT - už se nepoužívá
	 - Potřebuje zdroj AT
 - ATX
	 - Potřebuje ATX zdroj a ovládá ho elektronicky a né mechanicky jako AT
	 - Umožňuje technologie jako Wake on LAN
 - BTX - měla nahradit ATX, ale už se nepoužívá
 - ITX
	 - Navržená pro úsporu energie
	 - Chladí komponenty převážně pasivně
---
## CPU
- Central Processing Unit
- Čte strojové instrukce a tím vykonává programy
### Obsahuje
- Řadič
	- Říká co procesor bude dělat
	- Načtení instrukcí, dekod, načtení operandů, ukládání výsledů
- Registry
	- Paměť přímo v procesoru
	- Dělí se na obecné a řídící
- ALU - Arithmetic logic unit
	- Stará se o aritmetické a logické operace
- FPU - Floating-point unit
	- Stará se o operace s desetinnými čísly
![[Pasted image 20240818211229.png]]
### Dělení CPU
 - Bitové velikosti
 - Počtu jader
 - Architektura
	 - RISC - Reduced Instruction Set Computer
	 - CISC - Complex Instruction Set Computing
- Patice procesoru
### Historie
#### Intel 4004
- 4 bity
- první úspěšný mikroprocesor
- [[#Harvardská architektura]]
#### Intel 8008
- 8 bitů
#### Intel 8086
- 16bitů
- ==Přinesl Segmentaci==
#### 80286
- ==Chráněný režim==
	- Rozdělení paměti aby program nemohl zasahovat tam kam nemá
	- 0 - Kernel
	- 1 - OS Services
	- 2 - System Apps
	- 3 - User Apps
#### Intel 80386
- ==stránkování==
	- Možnost ukládat operační paměť na disk
	- Vyřeší nedostatek operační paměti
#### Intel 80486
- Dostatečný výkon na zpracování multimédii
#### Intel Pentium
- ==Superskalátní architektura==
	- Možnost zpracovávat více strojových instrukcí v jednom taktu
	- Jen některé jednotky v procesoru jsou duplikované
#### AMD Athlon
- První 64 bitový procesor
- Hyper Transport
	- Vysokorichlostní point to point spojení s integrovanými obvody
### Harvardská architektura
- Je oddělená paměť programu a jeho dat
- $ Používá se u mokrokontrolerů
![[Pasted image 20241110165113.png]]
### Von neuman
- Paměť programu a dat je společná
- $ Používá se u normálních počítačů
![[Pasted image 20241110165120.png]]
### ARM
- Architektura pro nižší spotřebu
- RISC
## RAM
- Je operační paměť počítače
- Je to <font color="#ffff00">místo, kde se uchovávají data</font>
- Random Access Memory
- Musí být RWM
- Je ==volatilní paměť==
#### Dělení pamětí
- podle přístupu k paměti
- ==podle možnosti změny paměti==
	- Read Only Memory - ROM
	- Read Write Memory - RWM
- podle technologie
- podle organizace paměti
#### 1. Dělení podle přístupu k buňkám
- SRAM - Statická paměť
	- Bistabilní klopný obvod
- DRAM - Dynamická paměť
	- kondenzátory
![[Pasted image 20240818205333.png]]
##### SRAM
- Je ==rychlejší== než DRAM
##### DRAM
- Je jednodušší
- Vyžaduje ==refresh==
	- Dobití kondenzátorů. Kondenzátory se vybíjejí
- Je menší než SRAM
- Je levnější
#### Dělení podle technologie
- DIPP - Dual Inline Pin Package
	- první generace DRAM pamětí
	- 256 kb
	- šířka přenostu 1 - 4 bity
- SIPP - Single Inline Pin Package
	- 256 kB,1MB,4MB
	- šířka přenostu 8 bity
- SIMM - Single Inline Memory module
- DIMM - Dual Inline Memory module
	- má oddělené elektrické kontakty na obou stranách modulu
	- 32bit, 64bit
	- používají se do dnes ve formě DDR
- SDR
- DDR
	- přenáší data na obou hranách hodinového signálu
- DDR2
	- Je 2x rychlejší než DDR
- DDR3
- DDR4
- DDR5
#### CAS latency
- počet hodinových cyklů mezi požádáním o data a výstupem dat
- číslo je bezrozměrné (počet hodinových cyklů)
## BIOS
- Basic Input Output System
- Je uložen na ==nevolatilní paměti== ROM, EEPROM, flash ROM
### Co dělá?
- umožní komunikaci mezi zařízeními za účelem zavedení OS
- detekci hardwaru
- Další jsou jen díky používání ACPI - Advance Configuration and Power Interface
	- power management
	- hot swapping 
	- thermal management
### UEFI - Unified Extensible Firmware Interafce
- Nástupce Biosu
- umožňuje Secure Boot
- startuje rychleji
- závádí jinak než BIOS
- ![[Pasted image 20240817105305.png]]
### POST
- Power On Self Test
- Je to program který zkontroluje hardwareové součástky
#### Beep Code
- Je jedna z metod jak POST hlásí uživateli chybu
- Další alternativa jsou Debug LED
## Setup
- Je program pro nastavování hardwareových komponentů a základního nastavení v počítači
- je součástí BIOSu
- Je uložen v ==nevolatilní== paměti, ale jeho data jsou uložena v ==volatilní==