# Overview
- [[#Grafická karta]]
- [[#Zvuková karta]]
- [[#Síťová karta]]
- [[#Analogový modem]]
- [[#Televizní karta]]
- [[#SSD disky]]
- [[#Porty]]
## Grafická karta
- ==Externí== Grafická karta je rozšiřující karta
### Sběrnice pro GPU
- ISA, AGP, PCI
- Dnes se používá PCI Express x16
### Parametry
- Obnovovací frekvence
	- Kolikrát za sekundu GPU aktualizuje obraz
- Barevná hloubka
	- Kolik barev je GPU schopno rozlišit
	- 24 - RGB
	- 32 - RGBA
- Velikost paměti
	- Využívají ji pro ukládání mezivýpočtů
### Co je v Grafické kartě?
- GPU - Procesor pro grafické operace
- Paměť - Paměť pro mezivýpočty
	- GDDR
- RAMDAC - Převodník digitálního signálu na digitální nebo analogový které může použít monitor
### Výstupy
- VGA - Video Graphics Array
	- Analogový port
- DVI - Digital Visual Interface
	- Digitální port
	- Má ale i analogové podporty
- HDIM - High Definition Multimedia Interface
	- Digitální
- DP - Display port
### Funkce GPU
#### Texel
- Texture Element 
- Je to pixel pro textury
#### Shader
- Jsou tu od DirectX 8
- Je to programovatelné součásti GPU
##### Neunifikované shadery
- Umí zpracovávat jen jeden typ shaderu
- Vertex shader
	- Upravuje pozici vertexů na 3d meshi
- Pixel shader
	- Nasazuje textury na mesh a barví pixely
- Geometry shader
	- Stejné jako Vertex shader
	- Umožňuje přidávat a odebírat vertexy
- tessellation shader 
	- Umí měnit celou geomterii objektu
	- Dělá to pomocí trojůhelníků které si vygeneruje
- Compute shader
	- Zrachluje obecné algoritmy GPU
##### Unifikované shadery
- Umí zpracovávat všechny shadery
- Vyřešení celé operace je rychlejší, protože se může optimálně využít všechny shadery
- Neunifikovaný shader zvládne jednotlivé operace rychleji než unifikovaný
#### Zpracování obrazu
 Geometry Shader -> Vertex Shader -> Pixel shadery
## Zvuková karta
- Dnes jsou integrované na MB
- Jen speciální pro profesionální využití má dnes cenu integrovat
### Co dělá?
- Zajišťuje vstup a výstup zvukového signálu
- Má 2 čipy
	- Jeden je DA převodník (Digital->Analog). Převádí digitální zvuk do analogové podoby pro výstup
	- Druhý je AD převodník (Analog -> Digital) umožňuje záznam analogového signálu pro uložení v digitální podobě
### Digitalizace zvuku
- Vyorkovací frekvence - Sample rate
	- Říká kolikrát za sekundu se uloží stav signálu
	- Pokud je Sample Rate dvakrát větší než frekvenci signálu dojde k přesné rekonstrukci signálu - Shannonuv Nyquistuv Teorem
	- Vzorkovací frekvence příklady
		- 11025Hz (telefon)
		- 22050Hz (rádio)
		- 44100Hz (CD)
		- 48000Hz (DVD)
		- 96000Hz (studiová kvalita)
- Bitová hloubka - Bit Depth
	- Říká kolik je maximální hodnot stavu signálu(počet úrovní každého vzorku)
![[Pasted image 20240821100200.png]]

## Síťová karta
- Dnes velmi často integrovaná na MB
- Slouží k připojení do sítě
- Dnes se používají Gigabitové síťovky (10/100/1000 Mbit/s)
### Rozdělení
#### 1. Do Serverů
- Vyšší nároky
- Více portové
- Větší propustnost a spolehlivost
- Snížená zátěž na procesoru
#### 2. Do PC
### Připojení do sítě
- Dříve měla síťovka koaxiální kabely
- Dnes kroucená dvojlinka
- Také je možnost připojení přes Optické vlákno, které dostahuje obrovských rychlostí
## Analogový modem
- Převádí analogový signál na digitální a naopak.
- Používají se pro přenos digitálních dat pomocí analogového přenosu
- Využívá je telefonní linka, koaxiální kabel, rádiový přenos
## Televizní karta
- Umožňuje počítači přijímat televizní signál. (dříve analogový dnes digitální)
- Formáty přenosu digitální TV - DVB-T, DVB-T2, DVB-S
## SSD disky
- Karta která nám umožní zapojit M.2 disky do základní desky
## Porty
- Pokud na základní desce chybí rozhraní které uživatel potřebuje, dá se nainstalovat interface card s různými porty.
- Porty
	- USB
	- SATA
	- SCSI
	- FireWire
	- RS232