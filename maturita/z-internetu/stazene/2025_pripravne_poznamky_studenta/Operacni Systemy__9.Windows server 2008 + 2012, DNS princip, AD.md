- ! Kontrola funkčnosti
# Síťový OS
![[1. Operační systém#Definice OS]]

## Síťový OS
- @ Je to operační systém, který je přizpůsoben tom, aby poskytoval síťové služby ostatním počítačům.
### Služby síťového OS
- Souborové služby
	- NAS
- Tiskové služby
	- Print over LAN
- Auth
	- AD, Pgina
### Dělení
- Vyhrazené :LiCross: Nevyhrazené
	- Vyhrazené podporují <font color="#ffff00">jen síťové služby a nedá se na nich pracovat.</font> 
	- Nevyhrazené <font color="#ffff00">fungují jako server, ale i jako workstation</font>
- Peer to peer :LiCross: Client Server
- Výrobce
#### Peer to Peer
- @ Je to decentralizovaný síťový model, ve kterým počítače fungují jako client i server zároveň
- Všechny zařízení mají <font color="#ffff00">stejné pravomoce</font>.
- Zařízení společně sdílejí data napřímo
- $ Použítí je Torrent, Distributed Computing, CDN 

| Výhody                         | Nevýhody                                                                  |
| ------------------------------ | ------------------------------------------------------------------------- |
| Decentralizace                 | Bezpečnost                                                                |
| Cena a komplexita implementace | Konzistence dat - Když jsou data na více počítačích. Je složité zajištit  |

#### Client Server
- @ Je to model, ve kterém je je nadřazený server, který poskytuje data Clientům, kteří si o ně žádají.
- Server :LiArrowBigRight: Někdo, kdo <font color="#ffff00">poskytuje službu</font>.
- Client :LiArrowBigRight: Někdo, kdo<font color="#ffff00"> využívá službu serveru</font>
- $ Email, WWW

| Výhody                           | Nevýhody                          |
| -------------------------------- | --------------------------------- |
| Všechna data jsou na jedno místě | Rozšířitelnost, záleží na serveru |
| Zabezpečení                      | Komplexita                        |

----
#### Výrobce
- Microsoft Windows Server
- Novell
- Red hat
- Cisco Internetwork OS - Cisco IOS

---
### HW požadavky
- Velmi <font color="#ffff00">záleží, co bude server dělat a jaké služby bude nabízet</font>.
#### Virtualizace
- Dostatek procesorů pro, každou VM.
- SSD disky a [[3.Úložná zařízení#RAID|RAID]]
- 4GB * Virtuál. :LiArrowBigRight: Záleží co VM dělá
#### Active Directory, DHCP
- Není potřeba moc paměti
- Počet síťových karet, podle zatížení
#### IIS
- Počet síťovek, podle zatížení
- Procesor, RAM, disky :LiArrowBigRight: Záleží pro co se server používá

----
# Instalace WS
- Windows Server se dá nainstalovat jak fyzicky tak virtuálně na zařízení.
- ! Většinou se nainstaluje kombinace fyzické a virtuální instalace
	- :LiArrowBigRight: Nainstaluje se WS fyzicky a dovnitř se nainstaluje WS virtuálně
	- Používáme <font color="#ffff00">Virtuální OS pro síťové služby.</font>
	- Tímto získáme <font color="#ffff00">HW nezávislost</font> a další více v [[6. Virtualizace a virtuální PC|Virtualizace]]
## Výhody virtuální instalace
- Je hardwarově nezávislá
- Dají se <font color="#ffff00">upravovat parametry</font> VM
## Edice windows serveru
- Windows server je ve 2 verzích <font color="#ffff00">Standard a Datacenter</font>
	- Datacenter <font color="#ffff00">podporuje více VM a má sofistikovanější virtualizační engine</font>
- S GUI nebo TUI

---
# Windows Server
## Funkce
### Hyper-V
- @ Virtualizační program pro Windows Server.
- Umožňuje jak [[6. Virtualizace a virtuální PC#Para-virtualizace|Paravirtualizaci]] tak [[6. Virtualizace a virtuální PC#Plná Virtualizace|Plnou virtualizaci]] 
### Active Directory
+ @ AD je systém, který pracuje, jako authentikační a autorizační server. 
+ <font color="#ffff00">Umožňuje přístup ke zdrojům</font>
+ User management
+ <font color="#ffff00">Správa domény</font>
- Ulehčuje správu ve velkých organizacích
- ! Přidat PC do AD může doménový správce, nebo uživatel s těmito oprávněními.
- ! Odebrat PC z AD může lokální správce, doménový správce nebo uživatel s těmito oprávněními 
### Group Policy Management Tool
- @ Úprava přístupu, přes celou organizace, všechny počítače a uživatele.
- Správa přes <font color="#ffff00">Group Policy Objects</font>
### DHCP
- @ Přiřazování IP adres počítačům
### IIS
- @ Web server pro Windows Server
## Kontrola Funkčnosti
### DNS - Forward Zone
- @ Forward Lookup Zone :LiArrowBigRight: Překlad IP adresy na hostname
- 200.205.106.100 -> www.helioninteractive.com
- kontrola pomocí NSlookup
```
nslookup 200.205.106.100
```
### DNS - Reverse Zone
- @ Reverse Zone :LiArrowBigRight: Překlad hostname na IP
- www.helioninteractive.com :LiArrowBigRight: 200.2005.106.100
- kontrola pomocí NsLookup
```
nslookup www.helioninteractive.com
```
### Nastavení IP
- Přes control panel

# Include
- Kontrola funkčnosti GPO
- Kontrol funkčnosti AD