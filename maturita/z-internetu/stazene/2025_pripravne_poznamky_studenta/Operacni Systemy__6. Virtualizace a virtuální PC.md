# Virtualizace

> Softwareová emulace
> Jde emulovat Operační systém, Síťová karta, Tiskárna atd

- $ Jsou Základní typy emulace :LiArrowRight: Emulace, Para-virtualizace, Plná virtualizace
---
### Virtualizace Hardwaru
- Virtualizujeme Hardware, abychom byli hardwarově nezávislý
- Nejčastěji se <font color="#ffff00">virtualizuje optická disketa</font>
### Virtualizace OS
>Více virtuálních počítačů na jednom hardwaru
>Virtualizovaný OS bude asi o 5% pomalejší než nevirtualizovaný PC


| Hardwarová virtualizace            | Softwarová virtualizace  |
| ---------------------------------- | ------------------------ |
| Umožňuje VM přímo komunikovat s HW | Komunikuje přes rozhraní |
| Nelze spustit na všech zařízeních  | Pomalejší                |
| Rychlejší                          |                          |

## Hypervizor
- @ Software řídící virtualizaci
- <font color="#ffff00">Stará se o rozdělování system resources</font>, izolaci VM a abstrakci OS
- Má 2 různé typy [[#Hypervizor Type 1]] a [[#Hypervizor Type 2]] 
### Hypervizor Type 1
- Běží <font color="#ffff00">přímo na hostitelovi</font> :LiArrowRight: Nemá žádný OS podsebou
- Říká se mu Bare Metal Hypervisor
- $ Komunikuje přímo s HW
- Příklady VMware ESIX
### Hypervizor Type 2
- <font color="#ffff00">Má pod sebou OS</font>
- Běží jako aplikace v OS

---
## Emulace
- @ Emulace simuluje chování jiného počítačového systému. 

> 	Hostitelský počítač umožňuje hostu spouštět programy pro jinou platformu(Třeba Architekturu) 

#### Typy Emulátorů
- CPU Emulator :LiArrowRight: <font color="#ffff00">Emuluje CPU jiné architektury</font>
- OS Emulator :LiArrowRight: Emuluje software OS, pro stejný hardware
- Network Emulator :LiArrowRight: Emuluje síťové zatížení atd.
- Application Emulator :LiArrowRight: <font color="#ffff00">Komatibilita aplikace pro jinou platformu</font>

| Výhody                                                  | Nevýhody                  |
| ------------------------------------------------------- | ------------------------- |
| Umožňuje cross compatibility aplikací, mezi platformami | Výkon                     |
| Vývojáři můžou testovat aplikace na jiných platformách  | Kompatibilita a stabilita |
| Přístup k platformám, které nejsou tak dostupné         | Těžce nastavitelné        |

---
## Para-virtualizace
- $ Paravirtualizace je typ hardwarové virtualizace, která umožňuj přímý přístup k [[#Hypervizor|Hypervizoru]] a ne přes abstrakci jako u [[#Plná Virtualizace|Plné virtualizace]]

- VM <font color="#ffff00">přistupuje napřímo k systémovým resources</font>, díky tomu je rychlejší než [[#Plná Virtualizace]]
- Host OS musí být modifikován, jinak nelze udělat Paravirtualizaci.
- ! Para virtualizace není kompletně izolovaný, ale je částečně izolovaná 

### Co se dá virtualizovat
- OS :LiArrowBigRight: Použití v serverech
- Desktop :LiArrowBigRight: Virtualizuje se jen OS
- Uložiště :LiArrowBigRight: Možnost oddělovat místo na discích
- Network :LiArrowBigRight: Třeba VPN

### Výhody a nevýhody

| Výhody                     | Nevýhody                                       |
| -------------------------- | ---------------------------------------------- |
| Výkon                      | Není kompletně izolovaná od OS                 |
| Nižší hardwarové požadavky | Flexibilita :LiArrowRight: OS musí být upraven |

## Plná Virtualizace
- $ Plná virtualizace kompletně odizoluje host OS pod ostatních VM a hosta. 
- První Generace Virtuálních machines
- <font color="#ffff00">Simuluje všechny komponenty a jejich činost HW</font>
	- Generování optické mechaniky
![[#Co se dá virtualizovat]]

| Výhody                        | Nevýhody                        |
| ----------------------------- | ------------------------------- |
| Není potřebaa modifikovat ISO | Pomalejší než Paraavirtualizace |
| Nejlepší izolace              |                                 |

---

## SW pro Virtualizace
- Emulace
	- Wine - Emulace v Linux
	- Dos box - emulace ve windows
	- Blue Stack
- Para virtualizace
	- Xen
	- VM Ware
	- Hyper V
	- Virtual Box
- Plná virtualizace
	- VM Ware ESIX
	- Hyper V
	- Virtual Box
	- Prox Mox
--- 
## Checkpointy a zálohy
- $ Jedna z největších výhod virtualizace
- Checkpoint je bod, do kterého se můžete vrátit.
- <font color="#ffff00">Zálohy se dělají velmi lehce</font> na VM

## Přístup k VM
- Přes síťové -> Prox Mox
- Přes virtualizační aplikaci


---

| Výhody                                    | Nevýhody                                          |
| ----------------------------------------- | ------------------------------------------------- |
| Více OS na jednom PC                      | Pomalejší než bare metal                          |
| Izolace hostů od hostitelského PC nebo OS | Né všechny aplikace budou fungovat virtualizované |
| Hardwarová nezávislost                    |                                                   |
| Flexibilita záloh                         |                                                   |

