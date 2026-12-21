## Operační systém
### Definice OS
- @ **Co je to OS?**
  > Operační systém je základní programové vybavení, které je zavedeno do operační paměti ihned a jako první. Zprostředkovává komunikaci mezi uživatelem a technickým vybavením PC. Pracuje v TUI nebo GUI 
### OS
- Je to základní<font color="#ffff00"> sada programů</font>
- Chová se jako <font color="#ffff00">rozhraní mezi softwarem a hardwarem</font>
- Umožňuje třeba vstup z klávesnice a výstup na monitor.
- O co se stará OS
	- Využití CPU, RAM atd
	- Soubory
	- Drivery různých zařízegeneruje ní
	- Bezpečnost
	- Virtualizace
	- Služby OS
	- atd.

---
### Zavedení OS
- @ Je to proces, při kterém se <font color="#ffff00">spustí Operační systém. </font>
- O správné zavedení se stará <font color="#ffff00">zavaděč Operačního systému</font>
- Více v [[2. Zavedení OS, Více OS na jednom pevném disku]]
---
### Uživatelská rozhraní
- % TUI - Text User Interface
	- Konzole do které se píší příkazy. Myš není existentí. 
	- Vše je ve <font color="#ffff00">formě textu</font>.
	- Dnes pro normální uživatele absolutně nepoužitelné 
- & GUI - Graphical User Interface
	- Dnes standard
	- <font color="#ffff00">Ikonky, grafika, aplikace v oknech </font>
	- Vše dobré
### Služby OS
- $ Co je to služba OS
  Jsou to programy, které čekají na svojí aktivace(Je jim řečeno, aby něco udělali).
- Aplikace, která jsou <font color="#ffff00">rozhraní mezi HW a SW</font>
- Typy služeb
	- Spuštěná 
	- Pozastavená
- Používají je<font color="#ffff00"> programátoři ve formě abstrakce nebo uživatelé ve formě uživatelského rozhraní</font>
- Služby jsou specializované na určitou činnost.
#### Typy OS Services
- User Interface
	- Přihlášení
- <font color="#ffff00">Process Execution</font>
- Služby IO
- Správa paměti
- Služby souborového systému
	- Přístupová práva k souborům
![[OS_Services.png]]
---
## Dělení OS
### Výrobce
- Windows
- Mac
- Linux
### Bitová šířka
- 32 bit - může adresovat jen 2 na 32 bajtů v paměti. Takže <font color="#ffff00">maximální velikost paměti je 4GiB</font>
- 64 bit - dnes standard
### Správa procesů
- https://code-b.dev/blog/diiference-between-multi-tasking-and-multi-threading
- Mono task - Schopny mít jen jednu úlohu spuštěnou v jeden moment
- Multi task
	- Kooperativní - Aplikace musí <font color="#ffff00">sama přenechat kontrolu</font> jinému proces. 
	- Preemitivní - Schopnost <font color="#ffff00">přepínat mezi jednotlivými procesy</font>, ale jen jeden se executuje.
	- Threadové - Program se rozdělí do více nezávislých vláken, <font color="#ffff00">které sdílí paměť.  </font>
	- Multitask - <font color="#ffff00">Více programů běží zaráz</font> a každá <font color="#ffff00">má svojí paměť</font>
### Použití
- Personal Computer
- Servery
- Průmysl
#### RTOS - Real Time Operating System
- @ Systémy, který musí systém být responzivní. 
- Air Traffic Controllers✈, <font color="#ffff00">Průmyslové linky :LiFactory:</font>, Airbagy :LiCar:
- <font color="#ffff00">Zákaz funkcí</font> jako updaty
#### Live OS
- ! Plně zavedeny do operační paměti :LiMemoryStick:
---
### Uživatelského prostředí
- TUI :LiCross: GUI - Linux (GNOME :LiCross: KDE)
- Jeden uživatel :LiCross: více uživatelů

---
## Historie Procesorů a OS
#### 8086
- První seriózní procesor
### 80286 
![[#Chráněný režim]]         
![[#Segmentování]]
### 80386
-  ![[#Stránkování]]

### Pentium
-  ![[#Superskalární architektura]]
### Pentium 4
-  ![[#Hyper Threading]]
---
- Historie OS
	- DOS ➡MSDOS
	- WIN ➡W95

## Funkce OS
### Chráněný režim
- @ Procesy jsou rozděleny do 4 ochranných krůhů
- Čím menší číslo kruhu tím větší oprávnění. Nejnižší je 0 :LiArrowBigRight: Kernel Ring 0
> Ring 0 :LiArrowBigRight: Kernel
> Ring 1 :LiArrowBigRight: Kompunikace s HW (Zapnutí kamery)
> Ring 2 :LiArrowBigRight: System storage
> Ring 3 :LiArrowBigRight: většina aplikací

- ! Windows, LInux a Mac  používají jen Ring 0 a Ring 3
#### Výhody 
- <font color="#ffff00">Chrání</font> PC, <font color="#ffff00">před crashem</font>
	- Zajišťuje vyšší bezpečnost
### Segmentování
- @ Je to způsob, kterým schová adresu v paměti, kde se uživatelská aplikace nachází
- Oprávnění OS - Omezí to, aby aplikace <font color="#ffff00">nešahali do paměti jiné aplikace</font>.
- Přepis Virtuální adresy :LiArrowBigRight: na fyzickou adresu  
	- Tento přepis se dělá pomocí<font color="#ffff00"> deskriptorové trabulky</font>
- Virtuální adresa
	- 32 bitů celkem
	- 30 bitů pro adresu

### Stránkování
* @ Rozšíření operační paměti na disk.
- Na disk se <font color="#ffff00">zapisují data ve formě bloků(stránek)</font>
- Rozšiřuje se tím operační paměť

### Superskalární architektura
- @ Schopnost procesoru zpracovat více jak 1 instrukci za 1 strojový takt
### Hyper Threading
- @ Procesor vidí jedno fyzické jádro, jako 2 logická
- Tasky jsou <font color="#ffff00">rozděleny</font> mezi tyto logická jádra