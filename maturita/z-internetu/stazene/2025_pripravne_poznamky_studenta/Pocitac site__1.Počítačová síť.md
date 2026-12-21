- @ Počítačová síť je propojení PC za účelem komunikace.
# Dělení počítačových síťí
## Podle rozsahu
> Rozsah je maximální vzdálenost koncových zařízení
- PAN - Personal Area Network
- LAN - Local Area Network
- MAN - Metropolitan Area Network
- WAN - Wide Area Network
- GAN - Global Area Network
## Podle přenosového média
- Kabel
- Wireless
	- Rádio
	- Světlo
		- Viditelné červené nebo infrared
		- Moc se nepoužívá
## Dělení dle topologie
- Fyzické
	- Jak to vypadá
- Logické
	- Jak se to tváří z hlediska přenášení dat
- Stejná fyzická a logická
	- Token Ring - Kruhová
	- FDDI - Kruhová
	- Ethernet na Koaxiál - Sběrnice
- Ruzné fyzická
	- Token Bus
	- Ethernet na kroucené dvojlince
		- Fyzicky hvězda
		- Logická záleží na propoji
			- Hub - Sběrnice
			- Switch - Sběrnice
## Dle Funkce síťě
![[9.Windows server 2008 + 2012, DNS princip, AD#Peer to Peer]]

![[9.Windows server 2008 + 2012, DNS princip, AD#Client Server]]

# Topologie síťí
- @ Topologie sítě říká, jak budou propojeny síťové prvky mezi sebou.
- Říká se tomu <font color="#ffff00">fyzická topologie sítě</font>. Logická topologiePříklady jsou [[2. Přístupové metody k médiu|Přístupové metody]]
## Sběrnicová
- @ Každý počítač je připojen k jednomu kabelu. Každý konec je zakončen terminátorem.
- Nevýhoda je že při selhání jednoho prvku celá síť jde do kopru
- $ Používá se u sítě Ethernet
- Často se používá [[2. Přístupové metody k médiu#CSMA/CD|CSMA CD]]
![[POS-BusTopology.png]]
## Kruhová
- @ Každý PC je připojen ke 2 počítačům a celkově síť tvoří uzavřený kruh.
- ! Data putují jen jedním směrem a ne obousměrně.
- Nejčastější přístupová metoda je [[2. Přístupové metody k médiu#Token|Token]] :LiArrowBigRight: Token Ring
![[RingTopology.png]]

| Výhody         | Nevýhody                                               |
| -------------- | ------------------------------------------------------ |
| Minimum kolizi | Selhání jednoho PC může vést k destabilizaci celé sítě |

## Hvězdicová
- @ Všechny počítače jsou připojeny do jednoho centrálního [[4.Síťové prvky#Hub|hubu]] nebo [[4.Síťové prvky#Switch|Switche]].
- $ Používá se třeba na propojení CCTV

![[starTopology.png]]

| Výhody                                   | Nevýhody                          |
| ---------------------------------------- | --------------------------------- |
| Při selhání jednoho počítače síť funguje | Když selže centrální hub je konec |
| Bezkolizní                               |                                   |
| Lehce rozšiřitelná                       |                                   |

## Backbone
- @ Topologie, která má centrální cestu jak komunikovat s <font color="#ffff00">podsítěmi nebo v rámci jedné sítě</font>
- Umožňuje <font color="#ffff00">připojit více LAN síťí</font>
- Má 2 časté implementace
	- Bus Backbone
	- Star Backbone
	  
![[BusBackboneTopology.png]] 
![[StarBackbone.png]]
## Tree
- @ Počítače jsou hirearchicky postavené. Počítače tvoří větve stromu
- Je to <font color="#ffff00">složená topologie z Hvězdy a Sběrnice</font>
![[TreeTopology.png]]

| Výhody                           | Nevýhody                                |
| -------------------------------- | --------------------------------------- |
| Flexibilita                      | Pokud je moc switchů v řadě tak latency |
| Lehce se přidávají nová zařízení | Konfigurace                             |
# Network Operating System
- Windows Server
- Unix Server
	- Novel
	- Redhat
	- Cisco IOS
	- Router OS
# Server
- @ Počítač co běží pořád
- Lepší železo
- UPS a Diesel Generátor
- 2 Zdroje
- RAID
# Parametry sítě
- Rychlost sítě ovlivňuje několik parametrů, které se dají měřit
- <font color="#ffff00">Latency, Rozptyl paketů, Packet Loss, Propustnost, Bandwidth</font>
- Latency
	- <font color="#ffff00">Čas</font>, za který se dostanou data <font color="#ffff00">do své destinace</font>
- Rosptyl paketů
	- <font color="#ffff00">Rozdíl ve zpoždění paketů</font>
	- Každý paket nemusí mít stejné zpoždění. Tento rozdíl je Rozptyl paketů
- Packet Loss
	- Kolik paketů se odešle, ale <font color="#ffff00">ztratí po cestě</font>
- Propustnost
	- <font color="#ffff00">Reálná rychlost linky</font>
	- Je ovlivněná všemi ostatními parametry
- Bandwidth
	- <font color="#ffff00">Maximální rychlost posílání dat, kterou linka zvládne,</font>