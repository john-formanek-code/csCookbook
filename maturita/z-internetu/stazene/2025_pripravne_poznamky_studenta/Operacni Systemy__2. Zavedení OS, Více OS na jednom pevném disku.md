- ! Příprav OS pro instalaci
# Zavedení OS
- @ Proces při, kterém se dostane operační systém do operační paměti.
- <font color="#ffff00">Boot sequence</font>
	- Power on :LiArrowBigRight: [[#POST]] :LiArrowBigRight: [[#BIOS]] :LiArrowBigRight: [[#Boot sekvence]] :LiArrowBigRight: [[#Zavedení OS nebo bootmanager]] :LiArrowBigRight: Akce po zavedení
### POST
- Power on Self Test
- @ Testuje nezbytné komponenty počítače.
- ! Testuje <font color="#ffff00">Řadič procesoru, GPU, RAM</font>, Direct Memory access, interrupt controller
- Při chybě se může spustit např. [[#Beep Code]]
#### Beep Code
- @ Říká jak dopadl POST pomocí pípnutí
- Každý výrobce ho <font color="#ffff00">může být jiný</font>
### BIOS
- Více info o [[1.Základní deska PC, CPU, RAM, BIOS, Setup#BIOS|BIOS]]
- V tomto kroku se načte do paměti <font color="#ffff00">MBR nebo GPT</font>
### Boot sekvence
- @ Pořadí, ve kterém se prohledávají média pro zavaděč operačního systému nebo bootmanager.
- Toto pořadí se určuje v Setupu a je uloženo ve volatilní paměti
### Zavedení OS nebo boot manager
- $ Boot sekvence řekne boot manageru nebo bootloaderu, že mohou přebrat kontrolu a zavést OS 
- OS, které jsou zavedené mohou být živé instalace nebo nainstalované na pevném mediu
#### Boot manager
- @ Je to program, který je zodpovědný za zavádění OS. 
- Většinou dovoluje <font color="#ffff00">výběr bootovaného OS</font> v multi-boot systémech.
- <font color="#ffff00">Windows boot manager, GRUB</font>, LILO, XOSL
- Bootmanager řekne vybranému zavaděči ať zavede OS
#### Bootloader
- $ Bootloader doopravdy zavádí operační systém
- Zacaděš :LiArrowRightCircle: zavede Kernel, který dokončí boot
## Akce po zavedení
- U jednouživatelských OS se hned načte Operační systém
- U více uživatelských OS, ještě přihlášení 
---
# Více OS na PC
- Více OS je možno udělat pomocí <font color="#ffff00">Virtuálizace nebo fyzických instalací</font>
## Virtualizace
- @ Technologie, která umožňuje více běžích OS na hostitelském zařízení ve stejný moment.
- Více o [[6. Virtualizace a virtuální PC|Virtualizaci]]
- $ Výhody Virtualizace
  Lehkost zálohování
  Nezávislá na HW
- Nevýhody :LiArrowBigRight: <font color="#ffff00">Je pomalejší</font>
## Fyzická instalace
- $ Fyzická instalace je když je zavaděč nemá hostitele a je nainstalovný na opravdovém disku ne na virtuálním.
### GPT :LiCross: MBR
- @ Master Boot Record je sektor na disku , který říká jak je disk rozdělený na partitions
	- MBR má limitaci na maximální velikost media 2Tib 
	- MBR umožňuje <font color="#ffff00">3 primary a 1 extended partition, nebo 4 primary</font>
	- MBR je uložen na první adrese na disku
![[Pasted image 20250120083202.png]]
- @ GPT nebo GUID Partition Table je modernější verze MBR
	- Podporuje téměř <font color="#ffff00">neomezený počet partitionů</font> není potřeba dělat extended partitions
	- <font color="#ffff00">Není omezen velikostí diků</font> na dnešní poměry
	- Má kontrolu jestli jsou data corrupted
![[Pasted image 20250120083341.png]]
### Více OS
- ! Bez bootmanagera bootuje ten s flagem active nebo boot
- S bootmanagerem se o toto stará boot manager
### Dělení disků
- Čím se dělí 
	- Gparted
	- Instalačním médiem

# Incl
- Příprava PC, pro 1 OS
- Příprava PC, pro 2 OS