
# Sběrnice
- @ Zprostředkovává přenos dat mezi zařízeními
- Komunikuje pomocí definovaných <font color="#ffff00">protokolů</font>
- Dělení sběrnice
	- Seriové :LiCross: Paralelní
- Dělení vodičů sběrnice
	- Adresové
	- Datové 
	- Řídící
- Parametr sběrnice
	- Frekvence
	- Šířka přenosu
## ISA - Industry Standard Architecture
- @ Historická paralelní sběrnice
- Adresovatelná část 24 bitů
- Datová část 16 bitů
![[Pasted image 20250307093721.png]]
## EISA - Extended Industry Standard Architecture
- @ Zlepšená ISA o vyšší frekvence a rozšířené datové toky. 
- Do do <font color="#ffff00">EISA jde dát i ISA karta</font>
- 32 datových bitů
- 32 adresových bitů
- Základní frekvence 33 MHz
## VESA - Video Electronic Standard Association Bus
- @ Sběrnice, která byla pro grafické karty
- Vyšel z ní VL-Bus, který přinesl Direct Memory Access
## PCI - Peripheral Component Interconnected
- @ Paralelní sběrnice od intelu.
- 32 nebo 64 bitů
- PCI je <font color="#ffff00">oddělena od zbytku systému mostem</font>.
	- Most zajišťuje komunikaci s připojenými kartami
- Měla několik verzí
	- 2.2 - Umožněny 3.3V
	- 2.3 - 3.3V dovoluje klíčování univerzální a 3.3V ne jen 5v
	- 3.0 - Jen 3.3V
- $ Pro připojení periferii

### Klíčování
- @ Klíčování jsou zářezy v GPU. Těmito zářezy se označuje, jaké napětí se používá
- 3.3V - má zářez směrem <font color="#ffff00">ven z počítače</font>
- 5V - má zářez<font color="#ffff00"> směrem do počítače</font>
- Univerzál <font color="#ffff00">má oba</font>
![[Pasted image 20250307095940.png]]
## PCI-X - PCI Extended
- @ Následník PCI, který je zpětně kompatibilní PCI 2.3. 
- ! Tato karta nebyla moc rozšířená
## AGP - Accelerated Graphics Port
- @ Rychlejší sběrnice pro GPU, než PCI
- Navržena pro co<font color="#ffff00"> nejrychlejší přenos dat</font>
- Je to <font color="#ffff00">point-to-point </font>sběrnice
	- Jen jedno zařízení lze připojit
	- ! Odstranění arbitrážního obvodu, který toto omezení udělal
- Je inspirována sběrnicí [[#PCI - Peripheral Component Interconnected|PCI]] 
- AGP
	- 1x
	- 2x
	- 4x
	- 8x
## PCIe - PCI Express
- @ Seriová sběrnice, která nahradila PCI, PCIX a AGP
- Komunikuje pomocí<font color="#ffff00"> paketů</font>
- & Paralelní komunikace se přestala používat, protože má problémy se synchronizací na vyšších frekvencích.
- <font color="#ffff00">Point-to-Point</font> 
- PCI
	- 1x
	- 4x
	- 8x
	- 16x
# Kontektory na MB
## PS/2
- @ Seriový port, který má 6 kolíků pomocí, který se připojuje do PC
- Už se těměř<font color="#ffff00"> nepoužívá</font>
- $ Klávesnice a myš
## eSATA
- @ Seriový port pro připojení externích disků
- Základní verze <font color="#ffff00">nemá napájecí vodiče</font>.
	- Verze eSATAp je už má
- $ Externí disky
## S/PDIF - Sony / Philips Digital Interface
- @ Konektor pro přenos nekomprimovaného digitalizovaného zvuku pomocí optických vláken.
- Je to zároveň <font color="#ffff00">soubor protokolů</font>
## HDMI - High Definition Multimedia Interface
- @ Konektor pro přenost nezkomprimovaného obrazu na monitor a zvuku
- Při kompatibilitě zařízení <font color="#ffff00">lze přenášet i ethernet</font>
- Má několik typů
	- HDMI A
	- HDMI mini
	- HDMI micro
- $ Monitory
## RS232
Je implementován ve verzi s 25 a 9 piny
- ![[7.Sériová komunikace RS232 a komunikace s využitím sběrnic#UART]]
## Paralelní port - LPT
- 3 Režimy činnost
	- Standard Parallel Port
		- $ Tiskárny
	- Enhanced Parallel Port
		- $ HDD, CD-ROM
	- Extended Capability Port
		- $ Skennery a výkonné tiskárny
- Původně <font color="#ffff00">jednosměrný, ale postupem času i obousměrný</font>
- Bez DMA
## USB - Universal Serial Bus
- @ Dnes nejrozšířeněší způsob, jak připojovat periferie.
- Je to <font color="#ffff00">seriová sběrnice</font>
- <font color="#ffff00">Plug & Play</font>
- Je typu <font color="#ffff00">Master - Slave.</font>
	- Master je počítač, který může žádat o data
	- ! Zařízení nemohou vysílat data do PC sama od sebe
	- Až <font color="#ffff00">127 </font>zařízení
![[Pasted image 20250309092217.png]]
- Má několik verzí a typů
- Typy
	- USB A
	- USB C
	- USB mikro B
- Verze - Každá verze <font color="#ffff00">zvyšuje propustnost</font>
	- Usb 1
		-  1.5Mb/s
	- USB 2
	- USB 3.1.1 - 3.1.2
		- 10Gb/s
	- USB 4 - USB C 
		- 100 W
		- 40 Gb/s
## FireWire
 - @ Seriová sběrnice od Apple.
 - Zařízení lze připojovat do <font color="#ffff00">stromové strukury</font>
 - Až 63 zařízení
 - 3 Varianty kontekrl
	 - 4 pin
	 - 6 pin 
	 - 9 pin
- $ Lze připojit téměř vše

## Wireless
- @ Přenos dat bez kabelu
- IrDA
	- Infračervené zařízení
- BlueTooth
	- Radiové spojení
	- 2.4Ghz
- Wifi
	- 2.4Ghz, 5Ghz