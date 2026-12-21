- ! I2C a SPI příklad kódu
# Sériová komunikace
- @ Sériová komunikace je způsob posílání dat sériovým kanálem mezi zařízeními. 
- Arduino používá protokol UART
	- <font color="#ffff00">Universal Asynchronous Reciver-Transmitter</font>
	- Umožňuje asynchronní komunikaci mezi zařízeními
- Arudino umí používat i synchronní protokoly jako <font color="#ffff00">SPI, I2C</font>
# UART
- Universtal Asynchronouse Reciver Transmiter
- @ UART posílá sérii bitů po kabelu.
- Potřebuje jen <font color="#ffff00">1 kabel na posílání a 1 na přijímání</font>
- Zařízení <font color="#ffff00">nemusí mít synchronizovaný clock signal</font>, protože operuje pomocí <font color="#ffff00">baud rate</font>
	- Baud Rate - Rychlost přenostu - Bits per second
		- 9600
		- 57600
		- 115200
## Flow Control
- @ Je mechanizmus, který zajistí, že obě zařízení budou schopna přečíst všechny data.
- Pokud pomalejší zařízení dostává velký obnost dat, může se stát, že to <font color="#ffff00">nebude stíhat</font>. V tomto případě zařízení jsou schopna komunikovat <font color="#ffff00">dalším kabelem</font>, který slouží na posílání informací jako <font color="#ffff00">pauza v posílání, resume posílání</font>
- ~ Pokud budu někomu podávat jablka a on je nebude stíhat pokládat, tak mu začnou padat a ztratí je. Nebo mi řekne, ať na chvilku počkám, aby je stihl položit a pak mi řekne, že můžu mu podávat další.
## Formát komunikace
- Každá rámec UART protokolu má
	- Start bit
		- Jeden bit, který říká, že <font color="#ffff00">započala komunikace</font>
		- Je to vždy <font color="#ffff00">0 LOW</font>
	- Data Bits 
		- Datová část má 8, 7 nebo 6 bitů
		- Nejčastěji 8
	- Parita
		- <font color="#ffff00">Není povinná</font>
		- @ Je to kontrolní mechanizmus, který je schopen zjistit chyby v posílání.
		- Říká, jestli je celkový počet <font color="#ffff00">logických 1 sudý nebo lichá</font>.
	- Stop bit
		- Oznamuje konec sériové komunikace
# SPI - Serial Peripheral Interface
- @ Protokol, který umožňuje rychlou komunikaci mezi více zařízeními na krátkou vzádlenost.
- Funguje na principu <font color="#ffff00">Controller/Peripheral</font> (Master/Slave)
- SPI má vždy <font color="#ffff00">1 kontroler</font> a jeden nebo více připojených zařízení
- Komunikují pomocí speciálních pinů
	- CIPO - Controller In Peripheral Out
		- Data Zařízení :LiArrowBigRight: Controller
	- COPI - Controller Out Peripheral In
		- Data Controller :LiArrowBigRight: Zařízení 
	- SCK - Serial Clock
		- Hodinový signál na <font color="#ffff00">synchronizování přenostu dat</font>
	- CS - Chip Select
		- Pro každou periferii jeden
		- <font color="#ffff00">Výběr zařízení</font>, se kterým chce master komunikovat
		- Low - Komunikace
		- High - Idle
# I2C - Inter-Integrated Circuit
- @ Způsob komunikace mezi arduinem a senzory nebo jinými zařízenímy pomocí 2 kabelů.
	- Potřebuju <font color="#ffff00">adresu</font>
- ! Lze připojit více zařízení na <font color="#ffff00">tyto 2 kabely</font>. Jednotlivá zařízení se odlišují pomocí adres
- Používá 2 kabely
	- SCL -<font color="#ffff00"> Serial Clock</font>
	- SDA - <font color="#ffff00">Serial Data</font>
![[Pasted image 20250306123716.png]]
# Code
```
Komunikace po USB
Serial.begin(9600);

Komunikace po RX/TX portech
Serial1.begin(9600);


Komunikace po kabelu

Serial.println("Hello world!");
incomingByte = Serial.read();

```